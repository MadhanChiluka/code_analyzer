// package com.cpg.code_analyzer;

// import java.io.File;
// import java.nio.file.Files;
// import java.nio.file.Path;
// import java.util.List;
// import java.util.concurrent.CompletableFuture;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import de.fraunhofer.aisec.cpg.TranslationConfiguration;
// import de.fraunhofer.aisec.cpg.TranslationManager;
// import de.fraunhofer.aisec.cpg.TranslationResult;
// import de.fraunhofer.aisec.cpg.frontends.java.JavaLanguage;
// import de.fraunhofer.aisec.cpg.graph.declarations.Declaration;
// import de.fraunhofer.aisec.cpg.graph.declarations.MethodDeclaration;
// import de.fraunhofer.aisec.cpg.graph.declarations.RecordDeclaration;
// import de.fraunhofer.aisec.cpg.graph.declarations.TranslationUnitDeclaration;

// @Service
// public class CPGService {

//     @Autowired
//     private ClassNodeRepository classRepo;

//     @Autowired
//     private MethodNodeRepository methodRepo;

//     @Autowired
//     private CPGCallExtractor cpgCallExtractor;

//     // public void parseCode(File repoDir) {
//     // try {
//     // File javaSrc = new File(repoDir, "src/main/java");
//     // if (!javaSrc.exists()) {
//     // throw new RuntimeException("No Java source found in src/main/java");
//     // }

//     // List<Path> sourceFiles = Files.walk(javaSrc.toPath())
//     // .filter(Files::isRegularFile)
//     // .filter(p -> p.toString().endsWith(".java"))
//     // .map(Path::toAbsolutePath)
//     // .toList();

//     // TranslationConfiguration config =
//     // TranslationConfiguration.Companion.builder()
//     // .sourceLocations(sourceFiles.stream().map(Path::toFile).toList())
//     // .defaultPasses()
//     // .registerLanguage(new JavaLanguage())
//     // .build();A
//     // System.out.println("Languages registered: " + config.getLanguages());

//     // TranslationManager manager =
//     // TranslationManager.Companion.builder().config(config).build();
//     // CompletableFuture<TranslationResult> future = manager.analyze();
//     // TranslationResult result = future.get();

//     // for (TranslationUnitDeclaration tud : result.getTranslationUnits()) {
//     // String filePath = tud.getName().toString();
//     // if (!filePath.startsWith(javaSrc.getAbsolutePath())) {
//     // System.out.println("Skipping non-source file: " + filePath);
//     // continue;
//     // }
//     // for (Declaration decl : tud.getDeclarations()) {
//     // if (decl instanceof RecordDeclaration clazz) {
//     // String code = clazz.getCode();
//     // if (code != null && clazz.getCode().startsWith("record ")) {
//     // System.out.println("Skipping record type: " + clazz.getName());
//     // continue;
//     // }
//     // ClassNode classNode = new ClassNode(clazz.getName().toString());
//     // for (MethodDeclaration method : clazz.getMethods()) {
//     // MethodNode methodNode = new MethodNode(method.getName().toString());
//     // cpgCallExtractor.processMethod(method, methodNode);
//     // methodRepo.save(methodNode);
//     // classNode.addMethod(methodNode);
//     // }
//     // classRepo.save(classNode);
//     // }

//     // }
//     // }
//     // } catch (Exception e) {
//     // throw new RuntimeException("Failed to parse code with CPG: " +
//     // e.getMessage(), e);
//     // }

//     // }

//     public void parseCode(File repoDir) {
//         try {
//             File javaSrc = new File(repoDir, "src/main/java");
//             if (!javaSrc.exists()) {
//                 throw new RuntimeException("No Java source found in src/main/java");
//             }

//             List<Path> sourceFiles = Files.walk(javaSrc.toPath())
//                     .filter(Files::isRegularFile)
//                     .filter(p -> p.toString().endsWith(".java"))
//                     .map(Path::toAbsolutePath)
//                     .toList();

//             System.out.println("Source files:");
//             sourceFiles.forEach(System.out::println);

//             List<String> sourcePaths = sourceFiles.stream()
//                     .map(Path::toString)
//                     .toList();

//             // TranslationConfiguration config =
//             // TranslationConfiguration.Companion.builder()
//             // .sourceLocations(sourceFiles.stream().map(Path::toFile).toList())
//             // .defaultPasses()
//             // .registerLanguage(new JavaLanguage())
//             // .build();

//             TranslationConfiguration config = TranslationConfiguration.Companion.builder()
//                     .sourceLocations(sourceFiles.stream().map(Path::toFile).toList())
//                     .defaultPasses()
//                     .registerLanguage(new JavaLanguage())
//                     .loadIncludes(true)
//                     .failOnError(false)
//                     .build();

//             TranslationManager manager = TranslationManager.Companion.builder().config(config).build();
//             CompletableFuture<TranslationResult> future = manager.analyze();
//             TranslationResult result = future.get();

//             // for (TranslationUnitDeclaration tud : result.getTranslationUnits()) {
//             // // Best-effort match using name, but this might be null or unresolvable in
//             // some
//             // // cases
//             // String unitName = tud.getName().toString();
//             // System.out.println("UnitName : " + unitName);
//             // System.out.println(tud.get)
//             // if (unitName == null || sourcePaths.stream().noneMatch(unitName::endsWith)) {
//             // System.out.println("Skipping non-source unit: " + unitName);
//             // continue;
//             // }

//             // for (Declaration decl : tud.getDeclarations()) {
//             // decl.getName()
//             // System.out.println("Declaration " + decl.getName().toString());
//             // if (decl instanceof RecordDeclaration clazz) {
//             // String code = clazz.getCode();
//             // if (code != null && code.startsWith("record ")) {
//             // System.out.println("Skipping record type: " + clazz.getName());
//             // continue;
//             // }

//             // ClassNode classNode = new ClassNode(clazz.getName().toString());
//             // for (MethodDeclaration method : clazz.getMethods()) {
//             // MethodNode methodNode = new MethodNode(method.getName().toString());
//             // cpgCallExtractor.processMethod(method, methodNode);
//             // methodRepo.save(methodNode);
//             // classNode.addMethod(methodNode);
//             // }

//             // classRepo.save(classNode);
//             // }
//             // }
//             // }

//             for (TranslationUnitDeclaration tu : result.getTranslationUnits()) {
//                 String tuFilePath = tu.getName().toString(); // Absolute path of the .java file

//                 for (Declaration decl : tu.getDeclarations()) {
//                     if (decl instanceof RecordDeclaration clazz) {
//                         System.out.println("Found RecordDeclaration: " + clazz.getName() + " in file: " + tu.getName());
//                         // ... rest of your code
//                     } else {
//                         System.out.println("Found other Declaration: " + decl.getName() + " of type "
//                                 + decl.getClass().getSimpleName());
//                     }
//                     // if (!(decl instanceof RecordDeclaration clazz)) {
//                     // continue; // Skip anything that isn't a class/record
//                     // }

//                     // // ✅ Filter: Only accept classes defined in this actual file
//                     // if (!tuFilePath.endsWith(clazz.getName() + ".java")) {
//                     // System.out.println("Skipping imported or external class: " +
//                     // clazz.getName());
//                     // continue;
//                     // }

//                     // // ✅ Passed filter
//                     // System.out.println("Processing class: " + clazz.getName());
//                     // ClassNode classNode = new ClassNode(clazz.getName().toString());

//                     // for (MethodDeclaration method : clazz.getMethods()) {
//                     // if (method.getName() == null || method.getName().toString().isBlank())
//                     // continue;

//                     // MethodNode methodNode = new MethodNode(method.getName().toString());
//                     // cpgCallExtractor.processMethod(method, methodNode);
//                     // methodRepo.save(methodNode);
//                     // classNode.addMethod(methodNode);
//                     // }

//                     // classRepo.save(classNode);
//                 }
//             }

//         } catch (Exception e) {
//             throw new RuntimeException("Failed to parse code with CPG: " + e.getMessage(), e);
//         }
//     }

// }
package com.cpg.code_analyzer;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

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
import de.fraunhofer.aisec.cpg.sarif.PhysicalLocation; // Import for location handling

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
                throw new RuntimeException("No Java source found in " + javaSrc.getAbsolutePath());
            }

            // Collect absolute paths of our source files
            List<Path> sourceFilesPaths = Files.walk(javaSrc.toPath())
                    .filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".java"))
                    .map(Path::toAbsolutePath)
                    .toList();

            System.out.println("Source files to be analyzed:");
            sourceFilesPaths.forEach(System.out::println);

            if (sourceFilesPaths.isEmpty()) {
                System.out.println(
                        "No Java source files found in " + javaSrc.getAbsolutePath() + ". CPG analysis skipped.");
                return; // Nothing to analyze
            }

            // Convert Path to File for TranslationConfiguration
            List<File> sourceFilesAsFiles = sourceFilesPaths.stream()
                    .map(Path::toFile)
                    .toList();

            TranslationConfiguration config = TranslationConfiguration.Companion.builder()
                    .sourceLocations(sourceFilesAsFiles)
                    .defaultPasses()
                    .registerLanguage(new JavaLanguage())
                    .loadIncludes(true) // Keep this true to allow CPG to resolve types from included files
                    .failOnError(false) // Keep this false for robustness during parsing
                    // Add classpath if needed for better type resolution of external libraries
                    // .javaClasspath(List.of("/path/to/my/dependency.jar")) // Adjust if necessary
                    .build();

            TranslationManager manager = TranslationManager.Companion.builder().config(config).build();
            CompletableFuture<TranslationResult> future = manager.analyze();
            TranslationResult result = future.get(); // Blocks until analysis is complete

            System.out.println("\n--- CPG Analysis Results ---");

            // No need to loop through TranslationUnitDeclarations explicitly for filtering.
            // We can directly query for RecordDeclarations that are not implicit
            // and then filter by their file location.

            // Get all RecordDeclarations from the result (both explicit and implicit)
            // You might need to cast to Collection<RecordDeclaration> or
            // List<RecordDeclaration> based on CPG version
            // Or use result.getScopeManager().getRecordDeclarations() or similar if
            // available for your CPG version.
            // Let's use getTranslationUnits() as you did before, but with a more robust
            // internal filter.

            for (TranslationUnitDeclaration tu : result.getTranslationUnits()) {
                // The tu.getName() gives the absolute path of the *source file* CPG parsed.
                String tuAbsolutePath = tu.getName().toString();

                // It's crucial to only process TranslationUnits that are *our* source files.
                // The CPG might create TUs for included files if `loadIncludes(true)` is set
                // and it synthesizes a file for them.
                boolean isOurSourceTranslationUnit = sourceFilesPaths.stream()
                        .anyMatch(p -> p.toString().equals(tuAbsolutePath));

                if (!isOurSourceTranslationUnit) {
                    System.out.println(
                            "Skipping Translation Unit not originating from our source directory: " + tuAbsolutePath);
                    continue; // Skip TUs that are not from our specified source locations
                }

                System.out.println("Processing Translation Unit for source file: " + tuAbsolutePath);

                for (Declaration decl : tu.getDeclarations()) {
                    // We are only interested in RecordDeclaration (classes, interfaces, enums,
                    // records)
                    if (!(decl instanceof RecordDeclaration clazz)) {
                        System.out.println("  Skipping non-RecordDeclaration: " + decl.getName() + " of type "
                                + decl.getClass().getSimpleName());
                        continue;
                    }

                    // PRIMARY FILTER: Check if the RecordDeclaration is implicit.
                    // This is the most direct way to filter out CPG-synthesized nodes for external
                    // types.
                    if (clazz.isImplicit()) {
                        System.out.println("  Skipping implicit RecordDeclaration (likely external/library class): "
                                + clazz.getName().toString());
                        continue;
                    }

                    // SECONDARY FILTER (Robustness check if isImplicit() isn't enough):
                    // Verify that the class's source file location is within our 'javaSrc'
                    // directory.
                    // The 'file' property of a CPG node should give the path to its source file.
                    // This is especially useful if CPG does *not* mark an external class as
                    // implicit for some reason.
                    PhysicalLocation location = clazz.getLocation();
                    if (location != null && location.getArtifactLocation() != null) {
                        String classFilePath = location.getArtifactLocation().getUri().getPath(); // Get file path from
                                                                                                  // URI
                        // On Windows, paths might come with a leading slash from URI. Remove it if
                        // necessary for comparison.
                        if (System.getProperty("os.name").toLowerCase().contains("win")
                                && classFilePath.startsWith("/")) {
                            classFilePath = classFilePath.substring(1);
                        }

                        // Check if the class's file path starts with our javaSrc directory path
                        if (!classFilePath.startsWith(javaSrc.getAbsolutePath().replace('\\', '/'))) { // Normalize path
                                                                                                       // separators for
                                                                                                       // comparison
                            System.out.println("  Skipping RecordDeclaration from outside source directory: "
                                    + clazz.getName().toString() + " (File: " + classFilePath + ")");
                            continue;
                        }
                    } else {
                        System.out.println("  Warning: RecordDeclaration " + clazz.getName().toString()
                                + " has no location information. Skipping for safety.");
                        continue; // Skip if location information is missing
                    }

                    // If we reach here, it's an explicit RecordDeclaration from one of our source
                    // files.
                    System.out.println("  Processing actual project class: " + clazz.getName().toString());
                    ClassNode classNode = new ClassNode(clazz.getName().toString());

                    for (MethodDeclaration method : clazz.getMethods()) {
                        // Ensure method name is not null or blank (e.g., for constructors or generated
                        // methods)
                        if (method.getName() == null || method.getName().toString().isBlank()) {
                            System.out.println("    Skipping method with no name/blank name.");
                            continue;
                        }
                        System.out.println("    Processing method: " + method.getName().toString());

                        MethodNode methodNode = new MethodNode(method.getName().toString());
                        // Assuming cpgCallExtractor correctly processes and populates methodNode
                        cpgCallExtractor.processMethod(method, methodNode);
                        methodRepo.save(methodNode);
                        classNode.addMethod(methodNode);
                    }

                    classRepo.save(classNode);
                }
            }

        } catch (Exception e) {
            // Log the full stack trace for better debugging
            System.err.println("Failed to parse code with CPG: " + e.getMessage());
            e.printStackTrace(); // Print the full stack trace to console
            throw new RuntimeException("Failed to parse code with CPG: " + e.getMessage(), e);
        }
    }
}