package com.example.wx;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class zhuce extends AppCompatActivity {

    // 定义用户名、手机号、密码输入框
    EditText e_username, e_phone, e_pwd;
    // 手机号和密码的要求
    String now_phone = "^1[3-9]\\d{9}$"; // 11位手机号，以1开头，第二位为3-9之间的数字，其余9位为0-9之间的数字
    String now_pwd = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d!@#$%^&*()_+.]{8,16}$"; // 8到16位，至少一个字母、一个数字，可以包含指定特殊字符
    // 用来表示输进去的用户名、手机号、密码
    String username, phone, pwd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_zhuce);

        // 设置从注册返回到登录2的按钮点击事件
        findViewById(R.id.zhucefanhui).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish(); // 关闭当前活动，返回上一个活动
            }
        });

        // 初始化用户名、手机号、密码输入框
        e_username = findViewById(R.id.edt_name);
        e_phone = findViewById(R.id.edt_phone);
        e_pwd = findViewById(R.id.edt_passwd);

        // 设置注册按钮的点击事件
        findViewById(R.id.reg_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 获取用户输入的值
                username = e_username.getText().toString();
                phone = e_phone.getText().toString();
                pwd = e_pwd.getText().toString();

                // 检查所有字段是否都不为空
                if (!username.isEmpty() && !phone.isEmpty() && !pwd.isEmpty()) {
                    // 验证手机号是否符合规范
                    if (!phone.matches(now_phone)) {
                        Toast.makeText(getApplicationContext(), "手机号不符合规范", Toast.LENGTH_SHORT).show();
                    }
                    // 验证密码是否符合规范
                    else if (!pwd.matches(now_pwd)) {
                        Toast.makeText(getApplicationContext(), "密码不符合规范", Toast.LENGTH_SHORT).show();
                    }
                    // 手机号和密码都符合规范
                    else {
                        //保存昵称用于在微信主页面我的和个人信息页面展示
                        SharedPreferences sharedPreferences = getSharedPreferences("username",MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("nickname",username);
                        editor.apply();

                        // 给登录2传递数据
                        Intent intent = new Intent(zhuce.this, denglu2.class);
                        intent.putExtra("phone1", phone);
                        intent.putExtra("pwd1", pwd);
                        startActivity(intent); // 启动登录页面
                    }
                } else {
                    // 用户没有填写完整信息
                    Toast.makeText(getApplicationContext(), "请完善信息", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}



