package com.example.wx;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


public class FaXianFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_fa_xian, container, false);
    }
    //    实现碎片fragment和活动activity的通信
    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        //跳转到朋友圈界面
        getActivity().findViewById(R.id.pengyouquan).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),pengyouquan.class);
                startActivity(intent);
            }
        });
        //跳转到视频号界面
        getActivity().findViewById(R.id.shipinhao).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),shipinhao.class);
                startActivity(intent);
            }
        });
        //跳转到扫一扫界面
        getActivity().findViewById(R.id.saoyisao).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),saoyisao.class);
                startActivity(intent);
            }
        });
        //跳转到摇一摇界面
        getActivity().findViewById(R.id.yaoyiyao).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),yaoyiyao.class);
                startActivity(intent);
            }
        });
        //跳转到看一看界面
        getActivity().findViewById(R.id.kanyikan).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),kanyikan.class);
                startActivity(intent);
            }
        });
        //跳转到搜一搜界面
        getActivity().findViewById(R.id.souyisou).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),souyisou.class);
                startActivity(intent);
            }
        });
        //跳转到小程序界面
        getActivity().findViewById(R.id.xiaochengxu).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),xiaochengxu.class);
                startActivity(intent);
            }
        });
    }
}