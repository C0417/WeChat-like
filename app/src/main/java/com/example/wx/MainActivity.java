package com.example.wx;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

import com.google.android.material.bottomnavigation.BottomNavigationView;
public class MainActivity extends AppCompatActivity {

    //定义变量
    ViewPager vp;
    ViewPageAdapter adapter;
    BottomNavigationView nav;
    Intent intent;
    ActionBar actionBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        actionBar=getSupportActionBar();
        //获取viewpage的ID
        vp = findViewById(R.id.vp);
        //获取适配器
        adapter = new ViewPageAdapter(getSupportFragmentManager());
        //为viewpage添加适配器
        vp.setAdapter(adapter);
        //默认显示首页
        vp.setCurrentItem(0);

        //当viewpage页面进行切换时，底部导航栏也进行切换
        vp.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {

            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }



            @Override
            public void onPageSelected(int position) {
                nav.getMenu().getItem(position).setChecked(true);
                switch (position){
                    case 0:
                        actionBar.setTitle("微信");
                        break;
                    case 1:
                        actionBar.setTitle("通讯录");
                        break;
                    case 2:
                        actionBar.setTitle("发现");
                        break;
                    case 3:
                        actionBar.setTitle("");
                        break;
                }

            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        //点击底部导航栏，viewpage页面也进行切换
        nav = findViewById(R.id.navi);
        nav.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.wx:
                        vp.setCurrentItem(0);
                        break;
                    case R.id.txl:
                        vp.setCurrentItem(1);
                        break;
                    case R.id.fx:
                        vp.setCurrentItem(2);
                        break;
                    case R.id.w:
                        vp.setCurrentItem(3);
                        break;
                }
                return false;
            }
        });


    }
    //


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        //定义一个菜单解析器
        MenuInflater menuInflater = new MenuInflater(this);
        //调用解析方法
        menuInflater.inflate(R.menu.function, menu);
        return super.onCreateOptionsMenu(menu);
    }

    //响应菜单单项的选择
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
//        点击不同的菜单项，跳转到不同的页面
        switch (item.getItemId()) {
            case R.id.qunliao:
                intent = new Intent(MainActivity.this, qunliao.class);
                startActivity(intent);
                break;
            case R.id.pengyou:
                intent = new Intent(MainActivity.this, tianjiapengyou.class);
                startActivity(intent);
                break;
            case R.id.saoyisao:
                intent = new Intent(MainActivity.this, saoyisao.class);
                startActivity(intent);
                break;
            case R.id.shoufukaun:
                intent = new Intent(MainActivity.this, shoufukuan.class);
                startActivity(intent);
                break;
        }
        return super.onOptionsItemSelected(item);
    }

}