package com.cpg.code_analyzer;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

    @Autowired
    private CPGService cpgService;

    @Autowired
    private GitService gitService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/analyze")
    public String analyzeRepo(@RequestParam String repoUrl, Model model) {
        System.out.println("Received repo URL: " + repoUrl);
        File clonedRepo = gitService.cloneRepository(repoUrl);
        cpgService.parseCodebase(clonedRepo);
        model.addAttribute("repoUrl", clonedRepo.getAbsolutePath());
        return "question"; // navigate to question.html next
    }

    @PostMapping("/ask")
    public String postMethodName(@RequestParam String question, Model model) {
        // TODO: Call Neo4j + Vector Search + RAG logic here
        String mockAnswer = "This is a placeholder answer from LLM.";
        model.addAttribute("answer", mockAnswer);
        return "result"; // result.html
    }

}
