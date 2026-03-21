package com.toolbox.gui;

import com.toolbox.core.Command;
import com.toolbox.core.CommandFactory;
import com.toolbox.core.CommandParser;

import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class ToolBoxGUI extends JFrame {
    private JTextArea outputArea;
    private JTextField inputField;
    
    public ToolBoxGUI() {
        setTitle("JavaSE 命令行工具箱");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
    }
    
    private void initComponents() {
        // 输出区域
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setBackground(Color.BLACK);
        outputArea.setForeground(Color.GREEN);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        
        // 输入区域
        JPanel inputPanel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("> ");
        inputField = new JTextField();
        inputField.setFont(new Font("Monospaced", Font.PLAIN, 14));
        
        inputPanel.add(label, BorderLayout.WEST);
        inputPanel.add(inputField, BorderLayout.CENTER);
        
        // 添加到主窗口
        add(scrollPane, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);
        
        // 事件监听
        inputField.addActionListener(e -> executeCommand());
        
        // 初始欢迎信息
        outputArea.append("=== JavaSE 多功能命令行工具箱 ===\n");
        outputArea.append("输入 'help' 查看命令列表，输入 'exit' 退出\n");
        outputArea.append("> ");
    }
    
    private void executeCommand() {
        String input = inputField.getText().trim();
        inputField.setText("");
        
        if (input.isEmpty()) {
            outputArea.append("\n> ");
            return;
        }
        
        outputArea.append(input + "\n");
        
        if ("exit".equalsIgnoreCase(input)) {
            outputArea.append("再见!\n");
            System.exit(0);
        }
        
        // 重定向System.out
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream oldOut = System.out;
        System.setOut(new PrintStream(baos));
        
        try {
            String[] parsedArgs = CommandParser.parse(input);
            String commandName = CommandParser.getCommandName(parsedArgs);
            String[] commandArgs = CommandParser.getCommandArgs(parsedArgs);
            
            Command command = CommandFactory.getCommand(commandName);
            if (command == null) {
                System.out.println("未知命令: " + commandName);
                System.out.println("输入 'help' 查看可用命令");
            } else {
                command.execute(commandArgs);
            }
        } catch (Exception e) {
            System.out.println("命令执行错误: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // 恢复System.out
            System.setOut(oldOut);
            outputArea.append(baos.toString());
            outputArea.append("> ");
            outputArea.setCaretPosition(outputArea.getDocument().getLength());
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ToolBoxGUI().setVisible(true);
        });
    }
}