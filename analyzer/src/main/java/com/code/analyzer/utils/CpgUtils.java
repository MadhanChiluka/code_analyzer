package com.code.analyzer.utils;

import de.fraunhofer.aisec.cpg.graph.Node;
import de.fraunhofer.aisec.cpg.TranslationResult;

import java.util.ArrayList;
import java.util.List;

public class CpgUtils {

    public static List<Node> getAllNodes(TranslationResult result) {
        List<Node> allNodes = new ArrayList<>();
        result.getComponents().forEach(component -> {
            component.getTranslationUnits().forEach(tu -> {
                traverseNode(tu, allNodes);
            });
        });
        return allNodes;
    }

    private static void traverseNode(Node node, List<Node> collector) {
        collector.add(node); // Add current node
        node.getAstChildren().forEach(child -> traverseNode(child, collector)); // Recursively traverse children
    }
}

