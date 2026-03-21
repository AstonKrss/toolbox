package com.toolbox.core;

import java.util.HashMap;
import java.util.Map;

public class CommandFactory {
    private static final Map<String, Class<? extends Command>> commandMap = new HashMap<>();
    
    static {
        // 基础命令
        commandMap.put("help", HelpCommand.class);
        commandMap.put("exit", ExitCommand.class);
        commandMap.put("clear", ClearCommand.class);
        
        // 文件命令
        commandMap.put("file", com.toolbox.file.FileCommand.class);
        commandMap.put("zip", com.toolbox.file.ZipCommand.class);
        commandMap.put("encrypt", com.toolbox.file.EncryptCommand.class);
        commandMap.put("search", com.toolbox.file.SearchCommand.class);
        
        // 网络命令
        commandMap.put("socket", com.toolbox.net.SocketCommand.class);
        commandMap.put("http", com.toolbox.net.HttpCommand.class);
        commandMap.put("portscan", com.toolbox.net.PortScanCommand.class);
        
        // 系统命令
        commandMap.put("sys", com.toolbox.system.SystemCommand.class);
        commandMap.put("exec", com.toolbox.system.ExecCommand.class);
    }
    
    public static Command getCommand(String commandName) {
        Class<? extends Command> clazz = commandMap.get(commandName.toLowerCase());
        if (clazz == null) {
            return null;
        }
        try {
            return clazz.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Map<String, Class<? extends Command>> getAllCommands() {
        return new HashMap<>(commandMap);
    }
    
    // 基础命令内部类
    public static class HelpCommand implements Command {
        @Override
        public void execute(String[] args) {
            System.out.println("=== 命令行工具箱帮助 ===");
            System.out.println("基础命令:");
            System.out.println("  help    - 显示帮助信息");
            System.out.println("  exit    - 退出程序");
            System.out.println("  clear   - 清空控制台");
            System.out.println("\n文件工具:");
            System.out.println("  file    - 文件操作 (ls/cp/mv/rm/info)");
            System.out.println("  zip     - 压缩解压 (pack/unpack)");
            System.out.println("  encrypt - 文件加密解密 (aes/des)");
            System.out.println("  search  - 文件搜索 (content/name)");
            System.out.println("\n网络工具:");
            System.out.println("  socket  - Socket通信 (server/client)");
            System.out.println("  http    - HTTP请求 (get/post)");
            System.out.println("  portscan- 端口扫描");
            System.out.println("\n系统工具:");
            System.out.println("  sys     - 系统信息 (info/process)");
            System.out.println("  exec    - 执行系统命令");
            System.out.println("\n使用 '命令名 help' 查看具体命令用法");
        }
        
        @Override
        public String getHelp() {
            return "显示帮助信息";
        }
    }
    
    public static class ExitCommand implements Command {
        @Override
        public void execute(String[] args) {
            System.out.println("再见!");
            System.exit(0);
        }
        
        @Override
        public String getHelp() {
            return "退出程序";
        }
    }
    
    public static class ClearCommand implements Command {
        @Override
        public void execute(String[] args) {
            try {
                if (System.getProperty("os.name").contains("Windows")) {
                    new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
                } else {
                    System.out.print("\033[H\033[2J");
                    System.out.flush();
                }
            } catch (Exception e) {
                for (int i = 0; i < 50; i++) System.out.println();
            }
        }
        
        @Override
        public String getHelp() {
            return "清空控制台";
        }
    }
}