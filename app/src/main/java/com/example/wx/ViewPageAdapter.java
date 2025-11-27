package com.example.wx;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

//ViewPage适配器
public class ViewPageAdapter extends FragmentStatePagerAdapter {
//    创建fragment对象
    Fragment fragment;
    //直接生成的代码，让ViewPageAdapter继承FragmentStatePagerAdapter
    //报错直接点旁边的红灯修复就行
    public ViewPageAdapter(@NonNull FragmentManager fm) {
        super(fm);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position){
            case 0:
                fragment=new WeiXinFragment();
                break;
            case 1:
                fragment=new TongXunLuFragment();
                break;
            case 2:
                fragment=new FaXianFragment();
                break;
            case 3:
                fragment=new WoFragment();
                break;
        }
        return fragment;
    }

    @Override
    public int getCount() {
        return 4;
    }
}
