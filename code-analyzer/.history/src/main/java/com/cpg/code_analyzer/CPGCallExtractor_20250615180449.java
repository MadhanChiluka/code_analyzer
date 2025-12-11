package com.cpg.code_analyzer;

import de.fraunhofer.aisec.cpg.graph.Node;
import de.fraunhofer.aisec.cpg.graph.declarations.MethodDeclaration;
import de.fraunhofer.aisec.cpg.graph.statements.Statement;
import de.fraunhofer.aisec.cpg.graph.statements.expressions.CallExpression;

import java.util.ArrayList;
import java.util.List;

public class CPGCallExtractor {

    public static List<CallExpression> extractCalls(Node node) {
        List<CallExpression> result = new ArrayList<>();
        walkAST(node, result);
        return result;
    }

    private static void walkAST(Node node, List<CallExpression> result) {
        if (node instanceof CallExpression call) {
            result.add(call);
        }
        for (Node child : node.getChildren()) {
            walkAST(child, result);
        }
    }

    // Usage:
    public static void processMethod(MethodDeclaration method) {
        Statement body = method.getBody();
        if (body != null) {
            List<CallExpression> calls = extractCalls(body);
            for (CallExpression call : calls) {
                System.out.println("  Call: " + call.getName());
            }
        }
    }
}
