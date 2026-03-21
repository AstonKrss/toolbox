package com.toolbox.file;

import com.toolbox.core.Command;
import com.toolbox.core.IOUtils;

import java.io.*;

public class SearchCommand implements Command {
    @Override
    public void execute(String[] args) throws Exception {
        if (args.length == 0 || "help".equals(args[0])) {
            System.out.println(getHelp());
            return;
        }
        
        if (args.length < 3) {
            System.out.println("参数不足");
            System.out.println(getHelp());
            return;
        }
        
        String type = args[0];
        String directory = args[1];
        String keyword = args[2];
        
        File dir = new File(directory);
        if (!dir.exists() || !dir.isDirectory()) {
            System.out.println("目录不存在: " + directory);
            return;
        }
        
        if ("name".equals(type)) {
            searchByName(dir, keyword);
        } else if ("content".equals(type)) {
            searchByContent(dir, keyword);
        } else {
            System.out.println("未知搜索类型: " + type);
            System.out.println("支持的类型: name, content");
        }
    }
    
    private void searchByName(File dir, String keyword) {
        File[] files = dir.listFiles();
        if (files == null) return;
        
        for (File file : files) {
            if (file.getName().contains(keyword)) {
                System.out.println(file.getAbsolutePath());
            }
            if (file.isDirectory()) {
                searchByName(file, keyword);
            }
        }
    }
    
    private void searchByContent(File dir, String keyword) throws IOException {
        File[] files = dir.listFiles();
        if (files == null) return;
        
        for (File file : files) {
            if (file.isDirectory()) {
                searchByContent(file, keyword);
            } else if (file.isFile() && isTextFile(file.getName())) {
                String content = IOUtils.readFile(file.getAbsolutePath());
                if (content.contains(keyword)) {
                    System.out.println(file.getAbsolutePath());
                }
            }
        }
    }
    
    private boolean isTextFile(String fileName) {
        String[] textExtensions = {".txt", ".java", ".xml", ".html", ".htm", ".js", ".css", 
                ".json", ".md", ".properties", ".yml", ".yaml", ".sql", ".py", ".cpp", ".c", ".h"};
        for (String ext : textExtensions) {
            if (fileName.toLowerCase().endsWith(ext)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String getHelp() {
        return "文件搜索命令:\n" +
                "  search name <目录> <关键词>    - 按文件名搜索\n" +
                "  search content <目录> <关键词> - 按文件内容搜索";
    }
}