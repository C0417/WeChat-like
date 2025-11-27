package com.example.wx;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class Bottom extends AppCompatActivity {

    //private boolean isVoiceIcon = true; // 标志变量用于切换图标

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bottom);

        //final TextView textViewToChange = findViewById(R.id.wenbenkuang);
        //final ImageView voiceIcon = findViewById(R.id.yuyin);

        /*voiceIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 更改TextView的文本内容
                textViewToChange.setText("按住 说话");

                // 切换图标
                if (isVoiceIcon) {
                    voiceIcon.setImageResource(R.drawable.fanhui); // 替换成实际的键盘图标资源ID
                    isVoiceIcon = false;
                } else {
                    voiceIcon.setImageResource(R.drawable.addnew); // 替换成实际的声音图标资源ID
                    isVoiceIcon = true;
                }
            }
        });*/
    }
}