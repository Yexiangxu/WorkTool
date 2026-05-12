package com.ai.jksauto.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Log {
    public static void show(String msg){
        System.out.println(toData() + " tid：" + Thread.currentThread().getId() + ":" + msg);
    }

    private static String toData(){
        Date date = new Date(System.currentTimeMillis());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS");
        return simpleDateFormat.format(date);
    }
}
