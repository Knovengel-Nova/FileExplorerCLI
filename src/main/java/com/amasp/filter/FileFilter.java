package com.amasp.filter;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileFilter {
    public List<Path> filterByExtension(List<Path> files, String extension) {
        List<Path> filteredFiles = new ArrayList<>();
        for(Path file: files){
            if(file.getFileName().toString().endsWith(extension)){
                filteredFiles.add(file);
            }
        }
        return filteredFiles;
    }
}
