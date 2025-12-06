package com.example.monitor_sdk;

import android.os.Looper;
import android.util.Log;
import android.util.Printer;

public class FluencyMonitor {
    private static final String TAG = "FluencyMonitor";
    private static final long BLOCK_THRESHOLD_MILLIS = 200;

    public void start() {

        Log.e(TAG, " FluencyMonitor 启动成功！");

        Looper.getMainLooper().setMessageLogging(new Printer() {
            private long startTime = 0;

            @Override
            public void println(String x) {

                if (x.contains("Dispatching")) {
                    startTime = System.currentTimeMillis();
                }

                else if (x.contains("Finished")) {
                    long endTime = System.currentTimeMillis();
                    long cost = endTime - startTime;

//                     调试模式，只要耗时超过 10ms 就打印，
                    if (cost > 10) {
                        Log.e(TAG, "检测到消息耗时: " + cost + "ms");
                    }


                    if (cost > BLOCK_THRESHOLD_MILLIS) {
                        Log.e(TAG, " 严重卡顿，耗时: " + cost + "ms");
                    }
                }
            }
        });
    }
}