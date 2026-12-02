package com.amasp;

import com.amasp.cli.CommandConfig;
import com.amasp.cli.CommandParser;
import com.amasp.filesystem.DirectoryReader;
import com.amasp.filter.FileFilter;
import com.amasp.output.OutputFormatter;
import com.amasp.sort.FileSorter;
import com.amasp.sort.SortType;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        DirectoryReader directoryReader = new DirectoryReader();
        CommandParser commandParser = new CommandParser();
        CommandConfig config = commandParser.parse(args);

        List<Path> files = directoryReader.readDirectory(config.getDirectory());
        if(!config.getExtension().isEmpty()){
            FileFilter fileFilter = new FileFilter();
            files = fileFilter.filterByExtension(files, config.getExtension());
        }

        if(!(config.getSortType() == SortType.NONE)){
            FileSorter fileSorter = new FileSorter();
            switch (config.getSortType()){
                case NAME -> files = fileSorter.sortByName(files);
            }
        }

        OutputFormatter outputFormatter = new OutputFormatter();
        String output = outputFormatter.formatAsText(files);
        System.out.println(output);
    }
}