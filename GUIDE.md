# JavaSE 多功能命令行工具箱 - 练习指南

## 项目概述
这是一个综合性的JavaSE练习项目，覆盖了Java核心技术点，适合检验JavaSE掌握程度。项目包含4大模块，20+个功能点，涵盖了面向对象、IO流、多线程、网络编程等核心知识点。

## 技术栈覆盖
### 面向对象基础
- ✅ 封装、继承、多态
- ✅ 接口、抽象类
- ✅ 内部类、匿名类
- ✅ 方法重写、重载

### IO流技术
- ✅ 字节流、字符流
- ✅ 缓冲流、转换流
- ✅ NIO文件操作
- ✅ 序列化、反序列化
- ✅ 压缩流使用

### 多线程技术
- ✅ 线程创建、启动
- ✅ 线程池使用
- ✅ 并发控制
- ✅ 线程通信
- ✅ 原子类使用

### 网络编程
- ✅ Socket TCP通信
- ✅ 多客户端服务端实现
- ✅ HTTP协议请求
- ✅ 端口扫描实现
- ✅ 网络超时处理

### 设计模式
- ✅ 工厂模式（命令创建）
- ✅ 策略模式（不同命令实现）
- ✅ 单例模式（工具类）
- ✅ 观察者模式（GUI事件）

### 高级特性
- ✅ 异常处理
- ✅ 泛型使用
- ✅ 反射（动态创建命令）
- ✅ 注解（可扩展）
- ✅ Lambda表达式

## 项目结构
```
javatoolbox/
├── src/main/java/com/toolbox/
│   ├── core/              # 核心模块
│   │   ├── Command.java        # 命令接口（多态基础）
│   │   ├── CommandParser.java  # 命令解析器
│   │   ├── CommandFactory.java # 命令工厂
│   │   ├── IOUtils.java        # IO工具类
│   │   └── ToolBox.java        # 命令行主入口
│   ├── file/              # 文件工具模块
│   │   ├── FileCommand.java    # 文件操作
│   │   ├── ZipCommand.java     # 压缩解压
│   │   ├── EncryptCommand.java # 加密解密
│   │   └── SearchCommand.java  # 文件搜索
│   ├── net/               # 网络工具模块
│   │   ├── SocketCommand.java  # Socket通信
│   │   ├── HttpCommand.java    # HTTP请求
│   │   └── PortScanCommand.java# 端口扫描
│   ├── system/            # 系统工具模块
│   │   ├── SystemCommand.java  # 系统信息
│   │   └── ExecCommand.java    # 命令执行
│   └── gui/               # GUI模块
│       └── ToolBoxGUI.java      # Swing图形界面
├── pom.xml                # Maven配置
└── README.md              # 项目说明
```

## 编译运行
### 命令行方式
```bash
# 编译
mvn compile

# 运行命令行版本
mvn exec:java -Dexec.mainClass="com.toolbox.core.ToolBox"

# 运行GUI版本
mvn exec:java -Dexec.mainClass="com.toolbox.gui.ToolBoxGUI"

# 打包成jar
mvn package
java -jar target/javatoolbox-1.0-SNAPSHOT.jar
```

### IDE方式
1. 导入项目到IDE（IDEA/Eclipse）
2. 运行 `com.toolbox.core.ToolBox` 启动命令行版本
3. 运行 `com.toolbox.gui.ToolBoxGUI` 启动GUI版本

## 功能测试清单
### 基础命令测试
```bash
help        # 查看帮助
clear       # 清空控制台
exit        # 退出程序
```

### 文件工具测试
```bash
file ls .                   # 列出当前目录
file info pom.xml           # 查看文件信息
file cp pom.xml test.xml    # 复制文件
file mv test.xml test2.xml  # 移动文件
file rm test2.xml           # 删除文件

zip pack src src.zip        # 压缩目录
zip unpack src.zip ./temp   # 解压文件

encrypt aes pom.xml 123456          # AES加密文件
encrypt aes pom.xml.aes 123456 decrypt # AES解密文件

search name . java           # 搜索java文件
search content . "public class" # 搜索文件内容
```

### 网络工具测试
```bash
# 窗口1启动服务端
socket server 8888

# 窗口2启动客户端
socket client 127.0.0.1 8888
# 输入消息互发

http get https://www.baidu.com    # 发送GET请求
portscan 127.0.0.1 1 1000         # 扫描本地端口
```

### 系统工具测试
```bash
sys info                    # 查看系统信息
sys process list            # 列出进程
exec echo hello world       # 执行系统命令
```

## 练习建议
### 第一阶段：理解运行
1. 导入项目，成功运行
2. 测试所有功能点，理解每个功能的作用
3. 画出项目的类图和调用关系

### 第二阶段：逐行实现
1. 新建一个空项目，不参考现有代码
2. 从核心模块开始，逐模块逐类实现
3. 实现一个功能就测试一个功能
4. 对比原有代码，找出自己实现的不足

### 第三阶段：扩展优化
1. 添加新的命令功能（例如：计算器、TODO管理、下载工具等）
2. 优化现有功能（例如：断点续传、进度条显示、批量操作等）
3. 应用更多设计模式（例如：代理模式、责任链模式等）
4. 添加日志系统、配置文件支持

### 第四阶段：知识迁移
1. 将命令行工具改造为Web项目（SpringBoot）
2. 添加数据持久化（MySQL/Redis）
3. 实现多用户在线使用
4. 微服务拆分（文件服务、网络服务等）

## 考核要点
能独立完成以下内容说明JavaSE掌握良好：
1. 独立实现核心模块（Command接口、命令工厂、命令解析）
2. 独立实现文件操作和压缩功能
3. 独立实现Socket服务端和客户端通信
4. 能解决实现过程中遇到的IO异常、线程安全、网络异常等问题
5. 能扩展2个以上新的功能命令

## 常见问题
1. **包名错误**：确保所有Java文件的package声明正确，和目录结构一致
2. **中文乱码**：编译和运行时指定UTF-8编码
3. **Socket连接失败**：检查端口是否被占用，防火墙是否开放
4. **加密解密失败**：确保密码长度符合算法要求（AES16位，DES8位）

## 扩展方向
这个项目可以作为基础，扩展为更复杂的系统：
- 本地工具箱软件
- 远程命令执行系统
- 自动化运维工具
- 网络安全测试工具
- 文件管理系统

祝你练习愉快！