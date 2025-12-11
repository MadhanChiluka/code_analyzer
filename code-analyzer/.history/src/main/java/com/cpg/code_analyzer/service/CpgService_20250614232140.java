package com.cpg.code_analyzer.service;

import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

import de.fraunhofer.aisec.cpg.ConfigurationException;
import de.fraunhofer.aisec.cpg.TranslationConfiguration;
import de.fraunhofer.aisec.cpg.TranslationManager;
import de.fraunhofer.aisec.cpg.graph.declarations.TranslationUnitDeclaration;

public class CpgService {

    public List<TranslationUnitDeclaration> generateCPG(File projectDir) throws ConfigurationException {
        TranslationConfiguration config = TranslationConfiguration.Companion.builder()
                .sourceLocations(List.of(projectDir)).defaultPasses().build();
        TranslationManager tm = TranslationManager.builder().config(config).build();

        try {
            return tm.analyze().get().getTranslationUnits();
        } catch (InterruptedException | ExecutionException e) {
            return Collections.emptyList();
        }
    }
}
