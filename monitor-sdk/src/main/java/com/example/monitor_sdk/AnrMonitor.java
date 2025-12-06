package com.example.monitor_sdk;

public class AnrMonitor {
    static {
        System.loadLibrary("monitor-lib");
    }

    public void start() {
        nativeStartAnrMonitor();
    }


    public void test() {
        nativeTestSignal();
    }

    private native void nativeStartAnrMonitor();
    private native void nativeTestSignal();
}