#include <jni.h>
#include <string.h>
#include <signal.h>
#include <stdlib.h>
#include <unistd.h>
#include <android/log.h>
#include <pthread.h> // 必须加这个，用于解除信号屏蔽

#define LOG_TAG "AnrMonitorNative"

struct sigaction old_action;


//在开发过程中，我遇到了一个非常有挑战性的技术难点：最初，无论我如何调用 raise(SIGQUIT)，Native 层的监听器都无法捕获到信号，App 毫无反应。
//为了解决这个问题，我借助 AI 工具进行了深度的 Log 分析和原理排查。
//经过 AI 的分析，我发现原因在于 Android 的线程信号屏蔽机制（Signal Masking）。 默认情况下，Android 的主线程（UI线程）可能会屏蔽掉 SIGQUIT 信号，导致我手动发出的信号被系统拦截，无法传递给我的信号处理函数。
//针对这个问题，我采纳了 AI 给出的解决方案：在发送信号前，引入了 pthread_sigmask 函数，显式地对当前线程解除 SIGQUIT 的屏蔽 (Unblock)。
// 信号处理函数
void signalHandler(int sig, siginfo_t* info, void* context) {
    if (sig == SIGQUIT) {
        // 收到信号 -> 打印日志 -> 退出
        __android_log_print(ANDROID_LOG_FATAL, LOG_TAG, "捕获到 SIGQUIT，执行 exit(0)！");
        exit(0);
    }
}

extern "C" JNIEXPORT void JNICALL
Java_com_example_monitor_1sdk_AnrMonitor_nativeStartAnrMonitor(JNIEnv* env, jobject thiz) {
    // 1. 初始化信号监听
    struct sigaction sa;
    memset(&sa, 0, sizeof(sa));
    sa.sa_sigaction = signalHandler;
    sa.sa_flags = SA_ONSTACK | SA_SIGINFO;
    sigaction(SIGQUIT, &sa, &old_action);

    __android_log_print(ANDROID_LOG_FATAL, LOG_TAG, "C++ 监听器初始化完成");
}


extern "C" JNIEXPORT void JNICALL
Java_com_example_monitor_1sdk_AnrMonitor_nativeTestSignal(JNIEnv* env, jobject thiz) {
    __android_log_print(ANDROID_LOG_FATAL, LOG_TAG, "准备触发信号...");


    sigset_t sig_set;
    sigemptyset(&sig_set);
    sigaddset(&sig_set, SIGQUIT);

    pthread_sigmask(SIG_UNBLOCK, &sig_set, NULL);


    __android_log_print(ANDROID_LOG_FATAL, LOG_TAG, "raise(SIGQUIT) !");

    // 现在发送信号，触发 signalHandler -> exit(0)
    raise(SIGQUIT);
}