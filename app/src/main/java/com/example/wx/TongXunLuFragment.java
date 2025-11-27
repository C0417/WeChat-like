package com.example.wx;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


public class TongXunLuFragment extends Fragment {


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_tong_xun_lu, container, false);
    }
    //    实现碎片fragment和活动activity的通信
    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        //跳转到新的朋友界面
        getActivity().findViewById(R.id.xdpy).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),xindepengyou.class);
                startActivity(intent);
            }
        });
        //跳转到群聊界面
        getActivity().findViewById(R.id.qunliao).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),qunliao.class);
                startActivity(intent);
            }
        });
        //跳转到标签界面
        getActivity().findViewById(R.id.biaoqian).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),biaoqian.class);
                startActivity(intent);
            }
        });
        //跳转到公众号界面
        getActivity().findViewById(R.id.gongzhonghao).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),gongzhonghao.class);
                startActivity(intent);
            }
        });
        //跳转到大王界面
        getActivity().findViewById(R.id.dawang).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),dawang.class);
                startActivity(intent);
            }
        });
        //跳转到老迟同志界面
        getActivity().findViewById(R.id.laochitongzhi).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),laochitongzhi.class);
                startActivity(intent);
            }
        });
        //跳转到文件传输助手界面
        getActivity().findViewById(R.id.wxcszs).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),wenjainchuanshuzhushou.class);
                startActivity(intent);
            }
        });
        //跳转到微信团队界面
        getActivity().findViewById(R.id.wxtd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),weixintuandui.class);
                startActivity(intent);
            }
        });
    }
}