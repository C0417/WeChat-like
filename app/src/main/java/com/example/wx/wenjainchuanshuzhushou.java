package com.example.wx;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class wenjainchuanshuzhushou extends AppCompatActivity {
    private ImageView voiceIcon;
    private TextView textView;
    private boolean isVoiceIcon = true; // 默认为声音图标

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wenjainchuanshuzhushou);

        // 初始化UI组件
        textView = findViewById(R.id.wenbenkuang);
        voiceIcon = findViewById(R.id.yuyin);

        // 设置初始状态，默认显示声音图标和空文本
        setInitialViewState();

        // 返回到原页面
        findViewById(R.id.fanhui).setOnClickListener(v -> finish());

        // 切换图标和文本框内容
        voiceIcon.setOnClickListener(v -> toggleIconAndText());
    }

    private void setInitialViewState() {
        // 设置初始图标为声音图标，并确保文本框为空
        voiceIcon.setImageResource(R.drawable.yuyin);
        textView.setText(""); // 清空文本框
    }

    private void toggleIconAndText() {
        if (isVoiceIcon) {
            // 当前是声音图标，切换为键盘图标并更改文本
            voiceIcon.setImageResource(R.drawable.jianpan);
            textView.setText("按住 说话");
            isVoiceIcon = false;
        } else {
            // 当前是键盘图标，切换回声音图标并清空文本框
            voiceIcon.setImageResource(R.drawable.yuyin);
            textView.setText(""); // 清空文本框
            isVoiceIcon = true;
        }
    }
}