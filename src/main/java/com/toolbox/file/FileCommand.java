package com.toolbox.file;

import com.toolbox.core.Command;
import com.toolbox.core.IOUtils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileCommand implements Command {
    @Override
    public void execute(String[] args) throws Exception {
        if (args.length == 0 || "help".equals(args[0])) {
            System.out.println(getHelp());
            return;
        }
        
        String operation = args[0];
        switch (operation) {
            case "ls":
                listFiles(args.length > 1 ? args[1] : ".");
                break;
            case "cp":
                if (args.length < 3) {
                    System.out.println("用法: file cp <源路径> <目标路径>");
                    return;
                }
                copy(args[1], args[2]);
                break;
            case "mv":
                if (args.length < 3) {
                    System.out.println("用法: file mv <源路径> <目标路径>");
                    return;
                }
                move(args[1], args[2]);
                break;
            case "rm":
                if (args.length < 2) {
                    System.out.println("用法: file rm <路径>");
                    return;
                }
                delete(args[1]);
                break;
            case "info":
                if (args.length < 2) {
                    System.out.println("用法: file info <路径>");
                    return;
                }
                fileInfo(args[1]);
                break;
            default:
                System.out.println("未知操作: " + operation);
                System.out.println("支持的操作: ls, cp, mv, rm, info");
        }
    }
    
    private void listFiles(String path) {
        File dir = new File(path);
        if (!dir.exists()) {
            System.out.println("路径不存在: " + path);
            return;
        }
        if (!dir.isDirectory()) {
            System.out.println(path + " 不是目录");
            return;
        }
        
        File[] files = dir.listFiles();
        if (files == null) {
            System.out.println("无法读取目录内容");
            return;
        }
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.printf("%-20s %-10s %s\n", "修改时间", "大小", "名称");
        System.out.println("--------------------------------------------------");
        for (File file : files) {
            String type = file.isDirectory() ? "/" : "";
            String size = file.isDirectory() ? "<dir>" : formatSize(file.length());
            String modifyTime = sdf.format(new Date(file.lastModified()));
            System.out.printf("%-20s %-10s %s%s\n", modifyTime, size, file.getName(), type);
        }
    }
    
    private String formatSize(long size) {
        if (size < 1024) return size + " B";
        if (size < 1024 * 1024) return String.format("%.1f KB", size / 1024.0);
        if (size < 1024 * 1024 * 1024) return String.format("%.1f MB", size / (1024.0 * 1024));
        return String.format("%.1f GB", size / (1024.0 * 1024 * 1024));
    }
    
    private void copy(String source, String target) throws Exception {
        File sourceFile = new File(source);
        if (!sourceFile.exists()) {
            System.out.println("源路径不存在: " + source);
            return;
        }
        
        if (sourceFile.isDirectory()) {
            IOUtils.copyDirectory(sourceFile, new File(target));
        } else {
            IOUtils.copyFile(source, target);
        }
        System.out.println("复制完成: " + source + " -> " + target);
    }
    
    private void move(String source, String target) {
        File sourceFile = new File(source);
        File targetFile = new File(target);
        if (sourceFile.renameTo(targetFile)) {
            System.out.println("移动完成: " + source + " -> " + target);
        } else {
            System.out.println("移动失败");
        }
    }
    
    private void delete(String path) {
        File file = new File(path);
        if (!file.exists()) {
            System.out.println("路径不存在: " + path);
            return;
        }
        deleteRecursive(file);
        System.out.println("删除完成: " + path);
    }
    
    private void deleteRecursive(File file) {
        if (file.isDirectory()) {
            File[] children = file.listFiles();
            if (children != null) {
                for (File child : children) {
                    deleteRecursive(child);
                }
            }
        }
        file.delete();
    }
    
    private void fileInfo(String path) {
        File file = new File(path);
        if (!file.exists()) {
            System.out.println("路径不存在: " + path);
            return;
        }
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("文件信息:");
        System.out.println("路径: " + file.getAbsolutePath());
        System.out.println("名称: " + file.getName());
        System.out.println("类型: " + (file.isDirectory() ? "目录" : "文件"));
        System.out.println("大小: " + formatSize(file.length()));
        System.out.println("可读: " + file.canRead());
        System.out.println("可写: " + file.canWrite());
        System.out.println("可执行: " + file.canExecute());
        System.out.println("隐藏: " + file.isHidden());
        System.out.println("创建时间: " + sdf.format(new Date(file.lastModified())));
    }
    
    @Override
    public String getHelp() {
        return "文件操作命令:\n" +
                "  file ls [路径]     - 列出目录内容\n" +
                "  file cp <源> <目标> - 复制文件/目录\n" +
                "  file mv <源> <目标> - 移动文件/目录\n" +
                "  file rm <路径>     - 删除文件/目录\n" +
                "  file info <路径>   - 查看文件信息";
    }
}