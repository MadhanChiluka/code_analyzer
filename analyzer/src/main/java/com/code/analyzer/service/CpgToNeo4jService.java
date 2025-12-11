package com.code.analyzer.service;

import com.code.analyzer.model.CodeNode;
import com.code.analyzer.repository.CodeNodeRepository;
import com.code.analyzer.utils.CpgUtils;
import de.fraunhofer.aisec.cpg.TranslationResult;
import de.fraunhofer.aisec.cpg.graph.Node;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CpgToNeo4jService {

    private final CodeNodeRepository repo;

    public void saveToNeo4j(TranslationResult result) {
        List<Node> allNodes = CpgUtils.getAllNodes(result);
        for (Node node : allNodes) {
            CodeNode cn = new CodeNode();
            cn.setType(node.getClass().getSimpleName());
            cn.setName(node.getName().toString());
            cn.setCode(node.getCode());
            cn.setLocation(node.getLocation() != null ? node.getLocation().toString() : "");
            repo.save(cn);
        }
    }
}
