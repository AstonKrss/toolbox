package com.toolbox.system;

import com.toolbox.core.Command;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ExecCommand implements Command {
    @Override
    public void execute(String[] args) throws Exception {
        if (args.length == 0 || "help".equals(args[0])) {
            System.out.println(getHelp());
            return;
        }
        
        StringBuilder command = new StringBuilder();
        for (int i = 0; i < args.length; i++) {
            if (i > 0) command.append(" ");
            command.append(args[i]);
        }
        
        System.out.println("执行命令: " + command);
        System.out.println("--------------------------------------------------");
        
        ProcessBuilder pb;
        if (System.getProperty("os.name").contains("Windows")) {
            pb = new ProcessBuilder("cmd.exe", "/c", command.toString());
        } else {
            pb = new ProcessBuilder("bash", "-c", command.toString());
        }
        
        pb.redirectErrorStream(true);
        Process process = pb.start();
        
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();
        
        int exitCode = process.waitFor();
        System.out.println("--------------------------------------------------");
        System.out.println("命令执行完成，退出码: " + exitCode);
    }
    
    @Override
    public String getHelp() {
        return "执行系统命令:\n" +
                "  exec <命令> - 执行系统命令并输出结果\n" +
                "  示例: exec dir (Windows) 或 exec ls (Linux/macOS)";
    }
}