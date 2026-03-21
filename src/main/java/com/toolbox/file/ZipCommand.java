package com.toolbox.file;

import com.toolbox.core.Command;
import com.toolbox.core.IOUtils;

import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public class ZipCommand implements Command {
    @Override
    public void execute(String[] args) throws Exception {
        if (args.length == 0 || "help".equals(args[0])) {
            System.out.println(getHelp());
            return;
        }
        
        String operation = args[0];
        if ("pack".equals(operation)) {
            if (args.length < 3) {
                System.out.println("用法: zip pack <源路径> <目标zip文件>");
                return;
            }
            pack(args[1], args[2]);
        } else if ("unpack".equals(operation)) {
            if (args.length < 3) {
                System.out.println("用法: zip unpack <zip文件> <目标目录>");
                return;
            }
            unpack(args[1], args[2]);
        } else {
            System.out.println("未知操作: " + operation);
            System.out.println("支持的操作: pack, unpack");
        }
    }
    
    private void pack(String sourcePath, String zipPath) throws IOException {
        File sourceFile = new File(sourcePath);
        if (!sourceFile.exists()) {
            System.out.println("源路径不存在: " + sourcePath);
            return;
        }
        
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipPath))) {
            if (sourceFile.isDirectory()) {
                zipDirectory(sourceFile, sourceFile.getName(), zos);
            } else {
                zipFile(sourceFile, "", zos);
            }
        }
        System.out.println("压缩完成: " + zipPath);
    }
    
    private void zipDirectory(File dir, String parentPath, ZipOutputStream zos) throws IOException {
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                String entryPath = parentPath + "/" + file.getName();
                if (file.isDirectory()) {
                    zipDirectory(file, entryPath, zos);
                } else {
                    zipFile(file, parentPath, zos);
                }
            }
        }
    }
    
    private void zipFile(File file, String parentPath, ZipOutputStream zos) throws IOException {
        String entryName = parentPath.isEmpty() ? file.getName() : parentPath + "/" + file.getName();
        ZipEntry entry = new ZipEntry(entryName);
        zos.putNextEntry(entry);
        
        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                zos.write(buffer, 0, length);
            }
        }
        zos.closeEntry();
    }
    
    private void unpack(String zipPath, String targetDir) throws IOException {
        File zipFile = new File(zipPath);
        if (!zipFile.exists()) {
            System.out.println("压缩文件不存在: " + zipPath);
            return;
        }
        
        File targetDirectory = new File(targetDir);
        if (!targetDirectory.exists()) {
            targetDirectory.mkdirs();
        }
        
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFile))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                File entryFile = new File(targetDirectory, entry.getName());
                
                if (entry.isDirectory()) {
                    entryFile.mkdirs();
                } else {
                    entryFile.getParentFile().mkdirs();
                    try (FileOutputStream fos = new FileOutputStream(entryFile)) {
                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = zis.read(buffer)) > 0) {
                            fos.write(buffer, 0, length);
                        }
                    }
                }
                zis.closeEntry();
            }
        }
        System.out.println("解压完成: " + targetDir);
    }
    
    @Override
    public String getHelp() {
        return "压缩解压命令:\n" +
                "  zip pack <源路径> <目标zip>   - 压缩文件/目录\n" +
                "  zip unpack <zip路径> <目标目录> - 解压zip文件";
    }
}