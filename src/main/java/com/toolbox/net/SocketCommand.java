package com.toolbox.net;

import com.toolbox.core.Command;
import com.toolbox.core.IOUtils;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SocketCommand implements Command {
    @Override
    public void execute(String[] args) throws Exception {
        if (args.length == 0 || "help".equals(args[0])) {
            System.out.println(getHelp());
            return;
        }
        
        String mode = args[0];
        if ("server".equals(mode)) {
            if (args.length < 2) {
                System.out.println("用法: socket server <端口>");
                return;
            }
            int port = Integer.parseInt(args[1]);
            startServer(port);
        } else if ("client".equals(mode)) {
            if (args.length < 3) {
                System.out.println("用法: socket client <主机> <端口>");
                return;
            }
            String host = args[1];
            int port = Integer.parseInt(args[2]);
            startClient(host, port);
        } else {
            System.out.println("未知模式: " + mode);
            System.out.println("支持的模式: server, client");
        }
    }
    
    private void startServer(int port) throws IOException {
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Socket服务端已启动，端口: " + port);
        System.out.println("按 Ctrl+C 停止服务");
        
        ExecutorService threadPool = Executors.newCachedThreadPool();
        
        while (true) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("新客户端连接: " + clientSocket.getInetAddress());
            threadPool.execute(new ClientHandler(clientSocket));
        }
    }
    
    private static class ClientHandler implements Runnable {
        private final Socket clientSocket;
        
        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }
        
        @Override
        public void run() {
            BufferedReader reader = null;
            PrintWriter writer = null;
            try {
                reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                writer = new PrintWriter(clientSocket.getOutputStream(), true);
                
                writer.println("欢迎连接到Socket服务端!");
                writer.println("输入 'exit' 断开连接");
                
                String input;
                while ((input = reader.readLine()) != null) {
                    if ("exit".equalsIgnoreCase(input)) {
                        break;
                    }
                    System.out.println("客户端 " + clientSocket.getInetAddress() + ": " + input);
                    writer.println("收到: " + input);
                }
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                IOUtils.closeQuietly(reader);
                IOUtils.closeQuietly(writer);
                IOUtils.closeQuietly(clientSocket);
                System.out.println("客户端断开连接: " + clientSocket.getInetAddress());
            }
        }
    }
    
    private void startClient(String host, int port) throws IOException {
        Socket socket = new Socket(host, port);
        System.out.println("已连接到服务端: " + host + ":" + port);
        
        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));
        
        // 读取服务端消息的线程
        new Thread(() -> {
            try {
                String response;
                while ((response = reader.readLine()) != null) {
                    System.out.println("\n服务端: " + response);
                    System.out.print("> ");
                }
            } catch (IOException e) {
                System.out.println("与服务端断开连接");
            }
        }).start();
        
        // 发送控制台输入
        String input;
        while ((input = consoleReader.readLine()) != null) {
            writer.println(input);
            if ("exit".equalsIgnoreCase(input)) {
                break;
            }
        }
        
        IOUtils.closeQuietly(consoleReader);
        IOUtils.closeQuietly(reader);
        IOUtils.closeQuietly(writer);
        IOUtils.closeQuietly(socket);
    }
    
    @Override
    public String getHelp() {
        return "Socket通信命令:\n" +
                "  socket server <端口>        - 启动Socket服务端\n" +
                "  socket client <主机> <端口> - 启动Socket客户端连接到服务端";
    }
}