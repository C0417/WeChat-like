package com.example.wx;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


public class WoFragment extends Fragment {


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_wo, container, false);
    }
    //    实现碎片fragment和活动activity的通信
    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        //把从注册页面拿到的昵称给展示
        TextView tv =getActivity().findViewById(R.id.textView);
        // 从SharedPreferences中读取昵称
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("username", Context.MODE_PRIVATE);
        String nickname = sharedPreferences.getString("nickname", "默认昵称");
        //设置昵称到我的页面
        tv.setText(nickname);
        //跳转到个人信息界面
        getActivity().findViewById(R.id.gerenxinxi).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),gerenxinxi.class);
                startActivity(intent);
            }
        });
        //跳转到状态界面
        getActivity().findViewById(R.id.zhuangtai).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),zhuangtai.class);
                startActivity(intent);
            }
        });
        //跳转到支付界面
        getActivity().findViewById(R.id.zhifu).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(), fuwu.class);
                startActivity(intent);
            }
        });
        //跳转到收藏界面
        getActivity().findViewById(R.id.shoucang).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),shoucang.class);
                startActivity(intent);
            }
        });
        //跳转到朋友圈界面
        getActivity().findViewById(R.id.fourpengyouquan).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),pengyouquan.class);
                startActivity(intent);
            }
        });
        //跳转到表情界面
        getActivity().findViewById(R.id.bioaqing).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),biaoqing.class);
                startActivity(intent);
            }
        });
        //跳转到设置界面
        getActivity().findViewById(R.id.shezhi).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),shezhi.class);
                startActivity(intent);
            }
        });
    }
}