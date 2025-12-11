package com.code.analyzer.service;

import de.fraunhofer.aisec.cpg.InferenceConfiguration;
import de.fraunhofer.aisec.cpg.TranslationConfiguration;
import de.fraunhofer.aisec.cpg.TranslationManager;
import de.fraunhofer.aisec.cpg.TranslationResult;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Path;
import java.util.List;

@Service
public class CpgService {

    /**
     * Generate a CPG for the given repository path.
     *
     * @param repoPath Path to the local repository
     * @return TranslationResult containing all nodes of the CPG
     * @throws Exception on analysis errors
     */
    public TranslationResult generateCpg(Path repoPath) throws Exception {
        // Create inference configuration with available options
        InferenceConfiguration inferenceConfig = InferenceConfiguration.builder()
                .inferRecords(true)
                .inferDfgForUnresolvedCalls(true)
                .build();


        // Convert Path to File and create a list
        File repoDir = repoPath.toFile();
        List<File> sourceDirs = List.of(repoDir);

        // Build translation configuration using builder pattern
        TranslationConfiguration config = TranslationConfiguration.Companion.builder()
                .inferenceConfiguration(inferenceConfig)
                .sourceLocations(sourceDirs)
                .defaultPasses()
                .registerLanguage(new de.fraunhofer.aisec.cpg.frontends.java.JavaLanguage())
                .build();

        // Create and configure translation manager
        TranslationManager manager = TranslationManager.builder()
                .config(config)
                .build();
        // Run the analysis and return the result
        return manager.analyze().get();
    }
}
