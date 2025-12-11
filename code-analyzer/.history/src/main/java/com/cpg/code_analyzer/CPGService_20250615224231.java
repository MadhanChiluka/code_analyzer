package com.cpg.code_analyzer;

import java.io.File;
import java.io.IOException;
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

    public void parseCode(File repoDir) {
        try {
            File javaSrc = new File(repoDir, "src/main/java");
            if (!javaSrc.exists()) {
                throw new RuntimeException("No Java source found in src/main/java");
            }

            List<Path> sourceFiles = Files.walk(javaSrc.toPath())
                    .filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".java"))
                    .filter(p -> {
                        try {
                            return !Files.readString(p).contains("record ");
                        } catch (IOException e) {
                            // TODO Auto-generated catch block
                            e.printStackTrace();
                        }
                        return false;
                    }) // 🚫 ignore records
                    .map(Path::toAbsolutePath)
                    .toList();
            TranslationConfiguration config = TranslationConfiguration.Companion.builder()
                    .sourceLocations(List.of(javaSrc))
                    .defaultPasses()
                    .registerLanguage(new JavaLanguage())
                    .build();
            System.out.println("Languages registered: " + config.getLanguages());

            TranslationManager manager = TranslationManager.Companion.builder().config(config).build();
            CompletableFuture<TranslationResult> future = manager.analyze();
            TranslationResult result = future.get();

            for (TranslationUnitDeclaration tud : result.getTranslationUnits()) {
                for (Declaration decl : tud.getDeclarations()) {
                    if (decl instanceof RecordDeclaration clazz) {
                        ClassNode classNode = new ClassNode(clazz.getName().toString());
                        for (MethodDeclaration method : clazz.getMethods()) {
                            MethodNode methodNode = new MethodNode(method.getName().toString());
                            cpgCallExtractor.processMethod(method, methodNode);
                            methodRepo.save(methodNode);
                            classNode.addMethod(methodNode);
                        }
                        classRepo.save(classNode);
                    }

                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse code with CPG: " + e.getMessage(), e);
        }

    }
}
