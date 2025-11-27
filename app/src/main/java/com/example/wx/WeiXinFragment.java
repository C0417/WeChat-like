package com.example.wx;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


public class WeiXinFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_wei_xin, container, false);
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        //跳转到大王的聊天界面
        getActivity().findViewById(R.id.dw).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),dawang.class);
                startActivity(intent);
            }
        });
        //跳转到老迟同志的聊天界面
        getActivity().findViewById(R.id.lctz).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),laochitongzhi.class);
                startActivity(intent);
            }
        });
        //跳转到微信传输助手的聊天界面
        getActivity().findViewById(R.id.chuanshu).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),wenjainchuanshuzhushou.class);
                startActivity(intent);
            }
        });
        //跳转到微信团队的聊天界面
        getActivity().findViewById(R.id.onetb).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(),weixintuandui.class);
                startActivity(intent);
            }
        });
    }

}