package com.cpg.code_analyzer.service;

import java.io.File;
import java.util.List;

import de.fraunhofer.aisec.cpg.TranslationConfiguration;
import de.fraunhofer.aisec.cpg.TranslationManager;
import de.fraunhofer.aisec.cpg.graph.declarations.TranslationUnitDeclaration;

public class CpgService {

    public List<TranslationUnitDeclaration> generateCPG(File projectDir) {
        TranslationConfiguration config = TranslationConfiguration.Companion.builder()
                .sourceLocations(List.of(projectDir)).defaultPasses().build();
        TranslationManager tm = TranslationManager.builder().config(config).build();
    }
}
