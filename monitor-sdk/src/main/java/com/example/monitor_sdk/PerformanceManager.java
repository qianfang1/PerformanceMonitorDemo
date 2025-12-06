package com.example.monitor_sdk;

public class PerformanceManager {
    private static final PerformanceManager instance = new PerformanceManager();
    private FluencyMonitor fluencyMonitor;
    private AnrMonitor anrMonitor;

    private PerformanceManager() {
        fluencyMonitor = new FluencyMonitor();
        anrMonitor = new AnrMonitor();
    }

    public static PerformanceManager getInstance() {
        return instance;
    }

    public void init() {
        fluencyMonitor.start();
        anrMonitor.start();
    }

    //  MainActivity 调用
    public void triggerAnrSignal() {
        if (anrMonitor != null) {
            anrMonitor.test();
        }
    }
}