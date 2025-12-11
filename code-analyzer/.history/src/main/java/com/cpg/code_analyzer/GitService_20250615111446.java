package com.cpg.code_analyzer;

import java.io.File;

public class GitService {

    private static final String BASE_DIR = "repos";

    public File cloneRepository(String repoUrl) {
        try {
            String repoName = extractRepoName(repoUrl);
            File localPath = new File(BASE_DIR + "/" + repoName);
            if(localPath.exists()) {
                deleteFolder(localPath);
            }
        }
    }

    private void deleteFolder(File folder) {
        if (folder.isDirectory()) {
            for (File file : folder.listFiles()) {
                deleteFolder(file);
            }
        }
        folder.delete();
    }

    private String extractRepoName(String repoUrl) {
        if (repoUrl.endsWith("/")) {
            repoUrl = repoUrl.substring(0, repoUrl.length() - 1);
        }
        return repoUrl.substring(repoUrl.lastIndexOf("/") + 1).replace(".git", "");
    }
}
