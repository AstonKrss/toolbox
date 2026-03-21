package com.toolbox.system;

import com.toolbox.core.Command;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.util.ArrayList;
import java.util.List;

public class SystemCommand implements Command {
    @Override
    public void execute(String[] args) throws Exception {
        if (args.length == 0 || "help".equals(args[0])) {
            System.out.println(getHelp());
            return;
        }
        
        String operation = args[0];
        if ("info".equals(operation)) {
            showSystemInfo();
        } else if ("process".equals(operation)) {
            if (args.length < 2) {
                System.out.println("用法: sys process list | kill <pid>");
                return;
            }
            String procOp = args[1];
            if ("list".equals(procOp)) {
                listProcesses();
            } else if ("kill".equals(procOp)) {
                if (args.length < 3) {
                    System.out.println("用法: sys process kill <pid>");
                    return;
                }
                killProcess(args[2]);
            } else {
                System.out.println("未知操作: " + procOp);
                System.out.println("支持的操作: list, kill");
            }
        } else {
            System.out.println("未知操作: " + operation);
            System.out.println("支持的操作: info, process");
        }
    }
    
    private void showSystemInfo() {
        OperatingSystemMXBean osBean = ManagementFactory.getOperatingSystemMXBean();
        Runtime runtime = Runtime.getRuntime();
        
        System.out.println("=== 系统信息 ===");
        System.out.println("操作系统: " + osBean.getName() + " " + osBean.getVersion());
        System.out.println("系统架构: " + osBean.getArch());
        System.out.println("CPU核心数: " + osBean.getAvailableProcessors());
        System.out.println("系统负载: " + osBean.getSystemLoadAverage());
        System.out.println("\n=== Java虚拟机信息 ===");
        System.out.println("Java版本: " + System.getProperty("java.version"));
        System.out.println("JVM供应商: " + System.getProperty("java.vendor"));
        System.out.println("JVM名称: " + System.getProperty("java.vm.name"));
        System.out.println("\n=== 内存信息 ===");
        long maxMemory = runtime.maxMemory() / 1024 / 1024;
        long totalMemory = runtime.totalMemory() / 1024 / 1024;
        long freeMemory = runtime.freeMemory() / 1024 / 1024;
        long usedMemory = totalMemory - freeMemory;
        System.out.println("最大内存: " + maxMemory + " MB");
        System.out.println("已分配内存: " + totalMemory + " MB");
        System.out.println("已使用内存: " + usedMemory + " MB");
        System.out.println("空闲内存: " + freeMemory + " MB");
        System.out.println("\n=== 用户信息 ===");
        System.out.println("用户名: " + System.getProperty("user.name"));
        System.out.println("用户主目录: " + System.getProperty("user.home"));
        System.out.println("当前工作目录: " + System.getProperty("user.dir"));
    }
    
    private void listProcesses() throws Exception {
        List<String> command = new ArrayList<>();
        boolean isWindows = System.getProperty("os.name").contains("Windows");
        
        if (isWindows) {
            command.add("tasklist");
        } else {
            command.add("ps");
            command.add("aux");
        }
        
        ProcessBuilder pb = new ProcessBuilder(command);
        Process process = pb.start();
        
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line;
        System.out.printf("%-10s %-8s %-8s %s\n", "PID", "CPU%", "MEM%", "名称");
        System.out.println("--------------------------------------------------");
        
        int count = 0;
        while ((line = reader.readLine()) != null && count < 50) { // 只显示前50个进程
            if (line.trim().isEmpty()) continue;
            if (isWindows) {
                if (line.startsWith("Image Name") || line.startsWith("=")) continue;
                String[] parts = line.split("\\s+");
                if (parts.length >= 2) {
                    System.out.printf("%-10s %-8s %-8s %s\n", parts[1], "-", "-", parts[0]);
                }
            } else {
                String[] parts = line.split("\\s+");
                if (parts.length >= 11 && !"USER".equals(parts[0])) {
                    System.out.printf("%-10s %-8s %-8s %s\n", parts[1], parts[2], parts[3], parts[10]);
                }
            }
            count++;
        }
        reader.close();
        process.waitFor();
    }
    
    private void killProcess(String pid) throws Exception {
        List<String> command = new ArrayList<>();
        boolean isWindows = System.getProperty("os.name").contains("Windows");
        
        if (isWindows) {
            command.add("taskkill");
            command.add("/F");
            command.add("/PID");
            command.add(pid);
        } else {
            command.add("kill");
            command.add("-9");
            command.add(pid);
        }
        
        ProcessBuilder pb = new ProcessBuilder(command);
        Process process = pb.start();
        
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        
        BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
        while ((line = errorReader.readLine()) != null) {
            System.out.println(line);
        }
        
        int exitCode = process.waitFor();
        if (exitCode == 0) {
            System.out.println("进程 " + pid + " 已成功杀死");
        } else {
            System.out.println("杀死进程失败，退出码: " + exitCode);
        }
    }
    
    @Override
    public String getHelp() {
        return "系统信息命令:\n" +
                "  sys info                - 查看系统信息\n" +
                "  sys process list        - 列出进程(前50个)\n" +
                "  sys process kill <pid>  - 杀死指定进程";
    }
}