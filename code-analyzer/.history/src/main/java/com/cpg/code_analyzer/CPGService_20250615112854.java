package com.cpg.code_analyzer;

import java.io.File;
import java.util.List;

import org.springframework.stereotype.Service;

import de.fraunhofer.aisec.cpg.TranslationConfiguration;
import de.fraunhofer.aisec.cpg.TranslationManager;

@Service
public class CPGService {

    public void parseCode(File repoDir) {
        try {

            TranslationConfiguration config = TranslationConfiguration.Companion.builder().sourceLocations(List.of(repoDir)).defaultPasses().build();
            TranslationManager manager = TranslationManager.Companion.builder().config(null)
        }
    }
}
