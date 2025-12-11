package com.cpg.code_analyzer;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Service;

import de.fraunhofer.aisec.cpg.TranslationConfiguration;
import de.fraunhofer.aisec.cpg.TranslationManager;
import de.fraunhofer.aisec.cpg.TranslationResult;
import de.fraunhofer.aisec.cpg.graph.declarations.Declaration;
import de.fraunhofer.aisec.cpg.graph.declarations.MethodDeclaration;
import de.fraunhofer.aisec.cpg.graph.declarations.RecordDeclaration;
import de.fraunhofer.aisec.cpg.graph.declarations.TranslationUnitDeclaration;
import de.fraunhofer.aisec.cpg.graph.statements.Statement;
import de.fraunhofer.aisec.cpg.graph.statements.expressions.CallExpression;

@Service
public class CPGService {

    public void parseCode(File repoDir) {
        try {

            TranslationConfiguration config = TranslationConfiguration.Companion.builder().sourceLocations(List.of(repoDir)).defaultPasses().build();
            TranslationManager manager = TranslationManager.Companion.builder().config(config).build();
            CompletableFuture<TranslationResult> future = manager.analyze();
            TranslationResult result = future.get();
            for(TranslationUnitDeclaration tud : result.getTranslationUnits()) {
            for (Declaration decl : tud.getDeclarations()) {
                    if(decl instanceof RecordDeclaration clazz) {
                        System.out.println("Class: " + clazz.getName());
                        for(MethodDeclaration method : clazz.getMethods()) {
                            System.out.println("Method: " + method.getName());
                            Statement body = method.getBody();
                            if(body != null) {
                                List<CallExpression> calls = new ArrayList<>();
                                body.accept(new CPGVisitorAdapter() {
        @Override
        public void visit(CallExpression call) {
            calls.add(call);
            super.visit(call);
        }
    });
                            
                            }
                             method.getBody().ifPresent(body -> {
                            // Collect all call expressions in the body (not just top-level statements)
                            for (CallExpression call : calls) {
                                System.out.println("    Calls: " + call.getName());
                            }
                        });
                            
                        }
                    }
                }
            }
        }
    }
}
