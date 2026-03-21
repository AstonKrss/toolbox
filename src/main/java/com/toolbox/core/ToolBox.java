package com.toolbox.core;

import java.util.Scanner;

public class ToolBox {
    public static void main(String[] args) {
        System.out.println("=== JavaSE 多功能命令行工具箱 ===");
        System.out.println("输入 'help' 查看命令列表，输入 'exit' 退出");
        
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                continue;
            }
            
            String[] parsedArgs = CommandParser.parse(input);
            String commandName = CommandParser.getCommandName(parsedArgs);
            String[] commandArgs = CommandParser.getCommandArgs(parsedArgs);
            
            Command command = CommandFactory.getCommand(commandName);
            if (command == null) {
                System.out.println("未知命令: " + commandName);
                System.out.println("输入 'help' 查看可用命令");
                continue;
            }
            
            try {
                command.execute(commandArgs);
            } catch (Exception e) {
                System.out.println("命令执行错误: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}