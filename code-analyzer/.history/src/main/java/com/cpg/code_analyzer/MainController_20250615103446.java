package com.cpg.code_analyzer;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class MainController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/analyze")
    public String analyzeRepo(@RequestParam String repoUrl, Model model) {
        System.out.println("Received repo URL: " + repoUrl);

        // TODO: Call Git clone + CPG logic here
        model.addAttribute("repoUrl", repoUrl);
        return "question"; // navigate to question.html next
    }

}
