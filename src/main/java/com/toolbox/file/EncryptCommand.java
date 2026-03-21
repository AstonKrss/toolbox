package com.toolbox.file;

import com.toolbox.core.Command;
import com.toolbox.core.IOUtils;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;

public class EncryptCommand implements Command {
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
        
        String algorithm = args[0].toUpperCase();
        String filePath = args[1];
        String password = args[2];
        String operation = args.length > 3 ? args[3] : "encrypt";
        
        if (!"AES".equals(algorithm) && !"DES".equals(algorithm)) {
            System.out.println("不支持的加密算法: " + algorithm);
            System.out.println("支持的算法: AES, DES");
            return;
        }
        
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("文件不存在: " + filePath);
            return;
        }
        
        if ("encrypt".equals(operation)) {
            encrypt(filePath, password, algorithm);
        } else if ("decrypt".equals(operation)) {
            decrypt(filePath, password, algorithm);
        } else {
            System.out.println("未知操作: " + operation);
            System.out.println("支持的操作: encrypt, decrypt");
        }
    }
    
    private void encrypt(String filePath, String password, String algorithm) throws Exception {
        byte[] data = IOUtils.readBytes(filePath);
        byte[] encrypted = doCipher(data, password, algorithm, Cipher.ENCRYPT_MODE);
        
        String outputPath = filePath + "." + algorithm.toLowerCase();
        IOUtils.writeBytes(outputPath, encrypted);
        System.out.println("加密完成: " + outputPath);
    }
    
    private void decrypt(String filePath, String password, String algorithm) throws Exception {
        byte[] data = IOUtils.readBytes(filePath);
        byte[] decrypted = doCipher(data, password, algorithm, Cipher.DECRYPT_MODE);
        
        String outputPath = filePath.replace("." + algorithm.toLowerCase(), ".decrypted");
        IOUtils.writeBytes(outputPath, decrypted);
        System.out.println("解密完成: " + outputPath);
    }
    
    private byte[] doCipher(byte[] data, String password, String algorithm, int mode) throws Exception {
        int keyLength = "AES".equals(algorithm) ? 16 : 8;
        byte[] keyBytes = new byte[keyLength];
        byte[] passwordBytes = password.getBytes();
        System.arraycopy(passwordBytes, 0, keyBytes, 0, Math.min(passwordBytes.length, keyLength));
        
        SecretKeySpec key = new SecretKeySpec(keyBytes, algorithm);
        Cipher cipher = Cipher.getInstance(algorithm);
        cipher.init(mode, key);
        
        return cipher.doFinal(data);
    }
    
    @Override
    public String getHelp() {
        return "文件加密解密命令:\n" +
                "  encrypt aes <文件路径> <密码> [encrypt/decrypt] - AES加密/解密\n" +
                "  encrypt des <文件路径> <密码> [encrypt/decrypt] - DES加密/解密\n" +
                "  默认操作是加密，解密需要指定第四个参数为decrypt";
    }
}