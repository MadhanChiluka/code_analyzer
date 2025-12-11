package com.cpg.code_analyzer;

import de.fraunhofer.aisec.cpg.graph.Node;
import de.fraunhofer.aisec.cpg.graph.declarations.MethodDeclaration;
import de.fraunhofer.aisec.cpg.graph.statements.Statement;
import de.fraunhofer.aisec.cpg.graph.statements.expressions.CallExpression;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CPGCallExtractor {

    @Autowired
    private MethodNodeRepository methodNodeRepository;

    public List<CallExpression> extractCalls(Node node) {
        List<CallExpression> result = new ArrayList<>();
        walkAST(node, result);
        return result;
    }

    private void walkAST(Node node, List<CallExpression> result) {
        if (node instanceof CallExpression call) {
            result.add(call);
        }
        for (Node child : node.getNextEOG()) {
            walkAST(child, result);
        }
    }

    // Usage:
    public void processMethod(MethodDeclaration method, MethodNode methodNode) {
        Statement body = method.getBody();
        if (body != null) {

            List<CallExpression> calls = extractCalls(body);
            for (CallExpression call : calls) {
                String calleeName = call.getName().toString();
                if (!calleeName.isBlank()) {
                    MethodNode callee = methodNodeRepository.findByName(calleeName);
                    if (callee == null) {
                        callee = new MethodNode(calleeName);
                        methodNodeRepository.save(callee);
                    }
                    methodNode.addCall(callee);
                }
                System.out.println("  Call: " + call.getName());
            }
        }
    }
}
