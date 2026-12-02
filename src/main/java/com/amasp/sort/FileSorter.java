package com.amasp.sort;

import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

public class FileSorter {
    public List<Path> sortByName(List<Path> files){
        // TODO: Learn lambdas and streams
        return files.stream().sorted(
                Comparator.comparing(
                        path->path.getFileName().toString()
                )
        ).toList();
    }
}
