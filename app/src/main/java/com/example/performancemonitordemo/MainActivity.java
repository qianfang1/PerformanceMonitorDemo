package com.example.performancemonitordemo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.monitor_sdk.PerformanceManager;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. 初始化 SDK
        PerformanceManager.getInstance().init();

        // 2. 找到按钮
        Button btnAnr = findViewById(R.id.btn_anr);

        // 3. 设置点击事件：直接调用内部信号触发
        btnAnr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "正在自爆...", Toast.LENGTH_SHORT).show();

                // 调用 SDK 的测试方法
                PerformanceManager.getInstance().triggerAnrSignal();
            }
        });


        Button btnBlock = findViewById(R.id.btn_block);
        if(btnBlock != null) {
            btnBlock.setOnClickListener(v -> {});
        }
    }
}