package com.amasp.cli;

import com.amasp.sort.SortType;

import java.nio.file.Path;

public class CommandParser {
    public CommandConfig parse(String[] args){
        Path dir = Path.of(".");
        String extension = "";
        SortType sortType = SortType.NAME;
        boolean reverse = false;

        for(String arg : args){
            if(arg.startsWith("--filter=")){
                extension = arg.substring(arg.indexOf('=')+1);
            }else if(arg.startsWith("--sort=")){
                sortType = SortType.valueOf(arg.substring(arg.indexOf('=')+1));
            }else if(arg.startsWith("--reverse=")){
                reverse = Boolean.parseBoolean(arg.substring(arg.indexOf('=')+1));
            }else if(!arg.startsWith("--")){
                dir = Path.of(arg);
            }else {
                System.err.println("Invalid command line argument: "+arg);
            }
        }

        CommandConfig commandConfig = new CommandConfig();
        commandConfig.setDirectory(dir);
        commandConfig.setExtension(extension);
        commandConfig.setReverse(reverse);
        commandConfig.setSortType(sortType);
        return commandConfig;
    }
}
