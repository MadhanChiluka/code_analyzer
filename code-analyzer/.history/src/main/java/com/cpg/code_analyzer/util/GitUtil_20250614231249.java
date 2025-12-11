package com.cpg.code_analyzer.util;

import java.io.File;
import java.io.IOException;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.util.FileUtils;

public class GitUtil {
    public static File cloneRepo(String url, String targetDir)
            throws IOException, GitAPIException, GitAPIException, Exception {
        File dir = new File(targetDir);
        if (dir.exists()) {
            FileUtils.delete(dir);
        }
        Git.cloneRepository().setURI(url).setDirectory(dir).call();
        return dir;
    }
}
