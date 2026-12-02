package com.amasp.output;

import java.nio.file.Path;
import java.util.List;

public class OutputFormatter {
    public String formatAsText(List<Path> files){
        StringBuilder sb = new StringBuilder();
        for (Path path : files){
            sb.append(path.getFileName()).append("\n");
        }
        return sb.toString();
    }
}
