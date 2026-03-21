package com.toolbox.net;

import com.toolbox.core.Command;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class PortScanCommand implements Command {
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
        
        String host = args[0];
        int startPort = Integer.parseInt(args[1]);
        int endPort = Integer.parseInt(args[2]);
        int timeout = args.length > 3 ? Integer.parseInt(args[3]) : 1000;
        
        if (startPort < 1 || endPort > 65535 || startPort > endPort) {
            System.out.println("端口范围无效，必须在1-65535之间，且起始端口小于结束端口");
            return;
        }
        
        System.out.println("开始扫描 " + host + " 的端口 " + startPort + "-" + endPort);
        System.out.println("超时时间: " + timeout + "ms");
        
        ExecutorService executor = Executors.newFixedThreadPool(100);
        AtomicInteger openPorts = new AtomicInteger(0);
        
        for (int port = startPort; port <= endPort; port++) {
            final int currentPort = port;
            executor.execute(() -> {
                try (Socket socket = new Socket()) {
                    socket.connect(new InetSocketAddress(host, currentPort), timeout);
                    System.out.println("端口 " + currentPort + " 是开放的");
                    openPorts.incrementAndGet();
                } catch (Exception e) {
                    // 端口关闭或不可达，忽略
                }
            });
        }
        
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.MINUTES);
        
        System.out.println("扫描完成，共发现 " + openPorts.get() + " 个开放端口");
    }
    
    @Override
    public String getHelp() {
        return "端口扫描命令:\n" +
                "  portscan <主机> <起始端口> <结束端口> [超时时间ms]\n" +
                "  示例: portscan 127.0.0.1 1 1000 500";
    }
}