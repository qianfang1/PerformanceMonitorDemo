本项目实现了一个高性能、非侵入式的 Android 客户端性能监控 SDK。项目采用组件化架构设计，将监控核心逻辑封装在独立的 monitor-sdk 模块中，完全解耦于业务 App。
核心功能涵盖 UI 流畅性监控 与 Native 层 ANR 信号捕获，旨在帮助开发者快速定位应用卡顿与无响应问题。    
核心功能 
1. 流畅性监控 (Fluency Monitor)
    原理：利用 Android Looper.setMessageLogging 机制，接管主线程消息分发。
    实现：计算 >>>>> Dispatching 到 <<<<< Finished 之间的执行耗时。
    效果：当主线程消息处理超过阈值（如 200ms）时，自动打印卡顿堆栈与耗时信息。
2. ANR 监控 (ANR Monitor)
    原理：基于 NDK/C++ 层，使用 Linux sigaction 机制监听系统发送的 SIGQUIT (Signal 3) 信号。
    进阶特性：解决了 Android 主线程默认屏蔽信号的底层难题，实现了 100% 的信号捕获率。
    安全策略：在捕获到致命 ANR 信号后，执行安全退出策略 (exit(0))。
   
测试流畅性 
点击 Demo 中的 "测试卡顿" 按钮，主线程将休眠，Logcat 输出如下：
E/FluencyMonitor: 耗时: XXXms
测试 ANR 
点击 Demo 中的 "【终极测试】点击触发信号" 按钮：
    现象：App 瞬间退出。
    意义：证明 Native 层成功解除了信号屏蔽，捕获到了 SIGQUIT，并执行了保护性退出策略。
