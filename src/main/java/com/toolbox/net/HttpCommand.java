package com.toolbox.net;

import com.toolbox.core.Command;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;

public class HttpCommand implements Command {
    @Override
    public void execute(String[] args) throws Exception {
        if (args.length == 0 || "help".equals(args[0])) {
            System.out.println(getHelp());
            return;
        }
        
        String method = args[0].toUpperCase();
        if (args.length < 2) {
            System.out.println("用法: http " + method.toLowerCase() + " <url> [参数]");
            return;
        }
        
        String url = args[1];
        if ("GET".equals(method)) {
            sendGet(url);
        } else if ("POST".equals(method)) {
            String params = args.length > 2 ? args[2] : "";
            sendPost(url, params);
        } else {
            System.out.println("不支持的HTTP方法: " + method);
            System.out.println("支持的方法: GET, POST");
        }
    }
    
    private void sendGet(String urlStr) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("User-Agent", "Mozilla/5.0");
        
        int responseCode = conn.getResponseCode();
        System.out.println("响应码: " + responseCode);
        System.out.println("响应头:");
        for (Map.Entry<String, java.util.List<String>> entry : conn.getHeaderFields().entrySet()) {
            if (entry.getKey() != null) {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue().get(0));
            }
        }
        System.out.println("\n响应内容:");
        
        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String inputLine;
        StringBuilder response = new StringBuilder();
        
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine).append("\n");
        }
        in.close();
        conn.disconnect();
        
        System.out.println(response.toString());
    }
    
    private void sendPost(String urlStr, String params) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("User-Agent", "Mozilla/5.0");
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        conn.setDoOutput(true);
        
        OutputStream os = conn.getOutputStream();
        os.write(params.getBytes());
        os.flush();
        os.close();
        
        int responseCode = conn.getResponseCode();
        System.out.println("响应码: " + responseCode);
        System.out.println("响应头:");
        for (Map.Entry<String, java.util.List<String>> entry : conn.getHeaderFields().entrySet()) {
            if (entry.getKey() != null) {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue().get(0));
            }
        }
        System.out.println("\n响应内容:");
        
        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String inputLine;
        StringBuilder response = new StringBuilder();
        
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine).append("\n");
        }
        in.close();
        conn.disconnect();
        
        System.out.println(response.toString());
    }
    
    @Override
    public String getHelp() {
        return "HTTP请求命令:\n" +
                "  http get <url>               - 发送GET请求\n" +
                "  http post <url> <参数>        - 发送POST请求，参数格式: key1=value1&key2=value2";
    }
}