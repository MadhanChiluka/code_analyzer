package com.code.analyzer.controller;

import com.code.analyzer.model.CodeNode;
import com.code.analyzer.repository.CodeNodeRepository;
import com.code.analyzer.service.CpgService;
import com.code.analyzer.service.CpgToNeo4jService;
import de.fraunhofer.aisec.cpg.TranslationResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/cpg")
@RequiredArgsConstructor
public class CpgController {

    private final CpgService cpgService;
    private final CpgToNeo4jService neo4jService;
    private final CodeNodeRepository codeNodeRepository;

    @PostMapping("/parse")
    public ResponseEntity<String> parseRepository() {
        try {
            String repoPath = "D:/Tech/Code Property Graph/ftgo-application";
            TranslationResult result = cpgService.generateCpg(Path.of(repoPath));
            neo4jService.saveToNeo4j(result);
            return ResponseEntity.ok("CPG generated and saved to Neo4j.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed: " + e.getMessage());
        }
    }

    @GetMapping("/search/keyword")
    public List<CodeNode> searchKeyword(@RequestParam String q,
                                        @RequestParam(defaultValue = "50") int limit) {
        return codeNodeRepository.searchByKeyword(q, limit);
    }
}
