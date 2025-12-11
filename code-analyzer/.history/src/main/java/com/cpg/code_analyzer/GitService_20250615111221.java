package com.cpg.code_analyzer;

import java.io.File;

public class GitService {

    private static final String BASE_DIR = "repos";

    public File cloneRepository(String url) {
        try {
            String repoName = 
        }
    }

    private String extractRepoName(String repoUrl) {
        if (repoUrl.endsWith("/")) {
            repoUrl = repoUrl.substring(0, repoUrl.length() - 1);
        }
        return repoUrl.substring(repoUrl.lastIndexOf("/") + 1).replace(".git", "");
    }
}
