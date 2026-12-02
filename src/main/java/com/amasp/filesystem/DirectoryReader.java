package com.amasp.filesystem;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DirectoryReader {
    public List<Path> readDirectory(Path directory) throws IOException {
        try(var stream = Files.list(directory)){
            return stream.toList();
        }
    }
}
