package com.example.dethi1212;

public class Bai1 {
    public boolean kiemtrasonguyenduong(int so){
        if(so<1 || so >100){
            throw new IllegalArgumentException("so phai tu 1 den 100");
        }
        return true;
    }
}
