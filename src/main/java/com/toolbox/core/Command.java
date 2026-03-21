package com.toolbox.core;

public interface Command {
    void execute(String[] args) throws Exception;
    String getHelp();
}