package com.example.wx;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class denglu2 extends AppCompatActivity {

    EditText edt_phone, edt_pwd; // 定义手机号和密码输入框
    String phone, pwd; // 用来表示用户输入的手机号和密码

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_denglu2);

        // 设置从登录2返回到登录1的按钮点击事件
        findViewById(R.id.denglu2fanhui).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish(); // 关闭当前活动，返回上一个活动
            }
        });

        // 初始化手机号和密码输入框
        edt_phone = findViewById(R.id.reg_phone);
        edt_pwd = findViewById(R.id.reg_passwd);

        // 接收从注册界面传递的数据
        Intent intent = getIntent();
        final String phone11 = intent.getStringExtra("phone1"); // 从Intent中获取手机号
        final String pwd11 = intent.getStringExtra("pwd1"); // 从Intent中获取密码

        // 设置登录按钮的点击事件
        findViewById(R.id.reg_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 获取用户输入的手机号和密码
                phone = edt_phone.getText().toString();
                pwd = edt_pwd.getText().toString();

                // 检查手机号和密码是否为空
                if (phone.isEmpty() || pwd.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "请输入手机号和密码", Toast.LENGTH_SHORT).show();
                } else {
                    // 验证手机号和密码是否匹配
                    if (phone.equals(phone11) && pwd.equals(pwd11)) {
                        Toast.makeText(getApplicationContext(), "登录成功", Toast.LENGTH_SHORT).show();
                        //如跳转到主页面
                        Intent intent1=new Intent(denglu2.this,MainActivity.class);
                        startActivity(intent1);
                    } else {
                        Toast.makeText(getApplicationContext(), "手机号或密码错误", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}



