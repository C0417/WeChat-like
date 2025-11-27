package com.example.wx;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;

public class shezhi extends AppCompatActivity {

    Button qiehuan,tuichu;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shezhi);

        //初始化退出按钮和切换账号按钮
        qiehuan=findViewById(R.id.qiehuanzhanghao);
        tuichu=findViewById(R.id.tuichu);

        //设置切换账号的单击事件，并延迟一秒
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                qiehuan.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent= new Intent(shezhi.this,denglu2.class);
                        startActivity(intent);
                    }
                });
            }
        },1500);

        //设置切换账号的单击事件，并延迟一秒
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                tuichu.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent= new Intent(shezhi.this,denglu1.class);
                        startActivity(intent);
                    }
                });
            }
        },1500);
    }
}