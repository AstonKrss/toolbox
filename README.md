# JavaSE 多功能命令行工具箱

## 项目概述
这是一个综合性的JavaSE练习项目，涵盖了Java核心技术点：
- IO流（字节流、字符流、NIO、序列化）
- 面向对象（封装、继承、多态、接口、抽象类）
- 多线程（线程池、并发控制、线程通信）
- 网络编程（Socket、TCP/UDP、HTTP、服务端开发）
- 设计模式（工厂模式、策略模式、单例模式、观察者模式）
- 异常处理、泛型、反射、注解等高级特性

## 项目结构
```
javatoolbox/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── toolbox/
│   │   │           ├── core/              # 核心模块
│   │   │           │   ├── Command.java        # 命令接口（多态基础）
│   │   │           │   ├── CommandParser.java  # 命令解析器
│   │   │           │   ├── CommandFactory.java # 命令工厂（工厂模式）
│   │   │           │   ├── IOUtils.java        # IO工具类
│   │   │           │   └── ToolBox.java        # 主程序入口
│   │   │           ├── file/              # 文件工具模块
│   │   │           │   ├── FileCommand.java    # 文件操作命令
│   │   │           │   ├── ZipCommand.java     # 压缩解压命令
│   │   │           │   ├── EncryptCommand.java # 加密解密命令
│   │   │           │   └── SearchCommand.java  # 文件搜索命令
│   │   │           ├── net/               # 网络工具模块
│   │   │           │   ├── SocketClient.java   # Socket客户端
│   │   │           │   ├── SocketServer.java   # Socket服务端
│   │   │           │   ├── HttpCommand.java    # HTTP请求命令
│   │   │           │   └── PortScanCommand.java# 端口扫描命令
│   │   │           ├── system/            # 系统工具模块
│   │   │           │   ├── SystemInfoCommand.java # 系统信息命令
│   │   │           │   ├── ProcessCommand.java    # 进程管理命令
│   │   │           │   └── ExecCommand.java       # 命令执行命令
│   │   │           └── gui/               # GUI模块（可选）
│   │   │               ├── ToolBoxGUI.java       # 主GUI界面
│   │   │               └── ConsolePanel.java     # 控制台面板
│   │   └── resources/
│   │       └── config.properties         # 配置文件
│   └── test/
│       └── java/
│           └── com/
│               └── toolbox/
│                   └── test/              # 单元测试
├── pom.xml                              # Maven配置（可选）
└── README.md                            # 项目说明
```

## 功能清单
### 基础命令
- `help` - 查看帮助信息
- `exit` - 退出程序
- `clear` - 清空控制台

### 文件工具
- `file ls [路径]` - 列出目录内容
- `file cp <源路径> <目标路径>` - 复制文件/目录
- `file mv <源路径> <目标路径>` - 移动文件/目录
- `file rm <路径>` - 删除文件/目录
- `file info <路径>` - 查看文件信息
- `zip pack <源路径> <目标zip>` - 压缩文件/目录
- `zip unpack <zip路径> <目标目录>` - 解压文件
- `encrypt aes <文件路径> <密码>` - AES加密文件
- `encrypt des <文件路径> <密码>` - DES加密文件
- `search content <目录> <关键词>` - 搜索文件内容
- `search name <目录> <文件名>` - 搜索文件名

### 网络工具
- `socket server <端口>` - 启动Socket服务端
- `socket client <主机> <端口>` - 启动Socket客户端
- `http get <url>` - 发送HTTP GET请求
- `http post <url> <参数>` - 发送HTTP POST请求
- `portscan <主机> <起始端口> <结束端口>` - 端口扫描

### 系统工具
- `sys info` - 查看系统信息
- `sys process list` - 列出所有进程
- `sys process kill <pid>` - 杀死进程
- `exec <命令>` - 执行系统命令

## 技术考点
1. **面向对象**：所有命令都实现Command接口，通过多态执行
2. **IO流**：文件操作、压缩解压、加密解密都使用IO流
3. **多线程**：Socket服务端支持多客户端连接，端口扫描使用多线程
4. **网络编程**：TCP Socket通信、HTTP协议实现
5. **设计模式**：工厂模式创建命令对象，策略模式实现不同加密算法
6. **高级特性**：反射加载命令类，注解实现命令参数解析
7. **异常处理**：自定义异常类型，统一异常处理机制

## 练习建议
1. 先理解整体结构，从核心模块开始实现
2. 每个模块先写接口，再写实现类
3. 实现完成一个功能就测试一个功能
4. 尝试自己扩展新的命令功能
5. 优化代码结构，应用更多设计模式