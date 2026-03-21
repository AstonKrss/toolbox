package com.toolbox.core;

import java.util.Arrays;

public class CommandParser {
    public static String[] parse(String input) {
        input = input.trim();
        if (input.isEmpty()) {
            return new String[0];
        }
        return input.split("\\s+");
    }
    
    public static String getCommandName(String[] args) {
        if (args.length == 0) {
            return "";
        }
        return args[0];
    }
    
    public static String[] getCommandArgs(String[] args) {
        if (args.length <= 1) {
            return new String[0];
        }
        return Arrays.copyOfRange(args, 1, args.length);
    }
}