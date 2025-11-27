package com.example.wx;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class gerenxinxi extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gerenxinxi);
        //点击返回按钮返回到我的页面
        findViewById(R.id.gerenxinxifanhui).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        //把从注册页面拿到的昵称给展示
        TextView tv =findViewById(R.id.mignzi3);
        // 从SharedPreferences中读取昵称
        SharedPreferences sharedPreferences =getSharedPreferences("username", Context.MODE_PRIVATE);
        String nickname = sharedPreferences.getString("nickname", "默认昵称");
        //设置昵称到个人信息
        tv.setText(nickname);
    }
}