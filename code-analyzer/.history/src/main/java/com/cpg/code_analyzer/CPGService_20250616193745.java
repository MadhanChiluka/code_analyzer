package com.cpg.code_analyzer;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.fraunhofer.aisec.cpg.TranslationConfiguration;
import de.fraunhofer.aisec.cpg.TranslationManager;
import de.fraunhofer.aisec.cpg.TranslationResult;
import de.fraunhofer.aisec.cpg.frontends.java.JavaLanguage;
import de.fraunhofer.aisec.cpg.graph.declarations.Declaration;
import de.fraunhofer.aisec.cpg.graph.declarations.MethodDeclaration;
import de.fraunhofer.aisec.cpg.graph.declarations.RecordDeclaration;
import de.fraunhofer.aisec.cpg.graph.declarations.TranslationUnitDeclaration;

@Service
public class CPGService {

    @Autowired
    private ClassNodeRepository classRepo;

    @Autowired
    private MethodNodeRepository methodRepo;

    @Autowired
    private CPGCallExtractor cpgCallExtractor;

    // public void parseCode(File repoDir) {
    // try {
    // File javaSrc = new File(repoDir, "src/main/java");
    // if (!javaSrc.exists()) {
    // throw new RuntimeException("No Java source found in src/main/java");
    // }

    // List<Path> sourceFiles = Files.walk(javaSrc.toPath())
    // .filter(Files::isRegularFile)
    // .filter(p -> p.toString().endsWith(".java"))
    // .map(Path::toAbsolutePath)
    // .toList();

    // TranslationConfiguration config =
    // TranslationConfiguration.Companion.builder()
    // .sourceLocations(sourceFiles.stream().map(Path::toFile).toList())
    // .defaultPasses()
    // .registerLanguage(new JavaLanguage())
    // .build();
    // System.out.println("Languages registered: " + config.getLanguages());

    // TranslationManager manager =
    // TranslationManager.Companion.builder().config(config).build();
    // CompletableFuture<TranslationResult> future = manager.analyze();
    // TranslationResult result = future.get();

    // for (TranslationUnitDeclaration tud : result.getTranslationUnits()) {
    // String filePath = tud.getName().toString();
    // if (!filePath.startsWith(javaSrc.getAbsolutePath())) {
    // System.out.println("Skipping non-source file: " + filePath);
    // continue;
    // }
    // for (Declaration decl : tud.getDeclarations()) {
    // if (decl instanceof RecordDeclaration clazz) {
    // String code = clazz.getCode();
    // if (code != null && clazz.getCode().startsWith("record ")) {
    // System.out.println("Skipping record type: " + clazz.getName());
    // continue;
    // }
    // ClassNode classNode = new ClassNode(clazz.getName().toString());
    // for (MethodDeclaration method : clazz.getMethods()) {
    // MethodNode methodNode = new MethodNode(method.getName().toString());
    // cpgCallExtractor.processMethod(method, methodNode);
    // methodRepo.save(methodNode);
    // classNode.addMethod(methodNode);
    // }
    // classRepo.save(classNode);
    // }

    // }
    // }
    // } catch (Exception e) {
    // throw new RuntimeException("Failed to parse code with CPG: " +
    // e.getMessage(), e);
    // }

    // }

    public void parseCode(File repoDir) {
        try {
            File javaSrc = new File(repoDir, "src/main/java");
            if (!javaSrc.exists()) {
                throw new RuntimeException("No Java source found in src/main/java");
            }

            List<Path> sourceFiles = Files.walk(javaSrc.toPath())
                    .filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".java"))
                    .map(Path::toAbsolutePath)
                    .toList();

            System.out.println("Source files:");
            sourceFiles.forEach(System.out::println);

            List<String> sourcePaths = sourceFiles.stream()
                    .map(Path::toString)
                    .toList();

            // TranslationConfiguration config =
            // TranslationConfiguration.Companion.builder()
            // .sourceLocations(sourceFiles.stream().map(Path::toFile).toList())
            // .defaultPasses()
            // .registerLanguage(new JavaLanguage())
            // .build();

            TranslationConfiguration config = TranslationConfiguration.Companion.builder()
                    .sourceLocations(sourceFiles.stream().map(Path::toFile).toList())
                    .defaultPasses()
                    .registerLanguage(new JavaLanguage())
                    .loadIncludes(true)
                    .failOnError(false)
                    .build();

            TranslationManager manager = TranslationManager.Companion.builder().config(config).build();
            CompletableFuture<TranslationResult> future = manager.analyze();
            TranslationResult result = future.get();

            // for (TranslationUnitDeclaration tud : result.getTranslationUnits()) {
            // // Best-effort match using name, but this might be null or unresolvable in
            // some
            // // cases
            // String unitName = tud.getName().toString();
            // System.out.println("UnitName : " + unitName);
            // System.out.println(tud.get)
            // if (unitName == null || sourcePaths.stream().noneMatch(unitName::endsWith)) {
            // System.out.println("Skipping non-source unit: " + unitName);
            // continue;
            // }

            // for (Declaration decl : tud.getDeclarations()) {
            // decl.getName()
            // System.out.println("Declaration " + decl.getName().toString());
            // if (decl instanceof RecordDeclaration clazz) {
            // String code = clazz.getCode();
            // if (code != null && code.startsWith("record ")) {
            // System.out.println("Skipping record type: " + clazz.getName());
            // continue;
            // }

            // ClassNode classNode = new ClassNode(clazz.getName().toString());
            // for (MethodDeclaration method : clazz.getMethods()) {
            // MethodNode methodNode = new MethodNode(method.getName().toString());
            // cpgCallExtractor.processMethod(method, methodNode);
            // methodRepo.save(methodNode);
            // classNode.addMethod(methodNode);
            // }

            // classRepo.save(classNode);
            // }
            // }
            // }

            for (TranslationUnitDeclaration tu : result.getTranslationUnits()) {
                String filePath = tu.getName().toString(); // Full file path of this translation unit
                if (!filePath.startsWith(repoDir.getAbsolutePath())) {
                    System.out.println("Skipping external file: " + filePath);
                    continue;
                }

                for (Declaration decl : tu.getDeclarations()) {
                    if (!(decl instanceof RecordDeclaration clazz)) {
                        continue;
                    }

                    // 🛡️ Filter: Only process classes that have actual source code
                    String code = clazz.getCode();
                    // ✅ Instead of getCode(), check if the TUD file ends with the class name
                    if (!filePath.contains(clazz.getName().toString())) {
                        System.out.println("Skipping imported class: " + clazz.getName());
                        continue;
                    }

                    // Optional: Skip Java records
                    if (code.startsWith("record ")) {
                        System.out.println("Skipping Java record: " + clazz.getName());
                        continue;
                    }

                    // ✅ Class is from a real source file and not an import
                    System.out.println("Processing class: " + clazz.getName());
                    ClassNode classNode = new ClassNode(clazz.getName().toString());

                    for (MethodDeclaration method : clazz.getMethods()) {
                        if (method.getName() == null || method.getName().toString().isBlank())
                            continue;

                        MethodNode methodNode = new MethodNode(method.getName().toString());
                        cpgCallExtractor.processMethod(method, methodNode);
                        methodRepo.save(methodNode);
                        classNode.addMethod(methodNode);
                    }

                    classRepo.save(classNode);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse code with CPG: " + e.getMessage(), e);
        }
    }

}
