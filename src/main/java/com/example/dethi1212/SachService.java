package com.example.dethi1212;

import java.util.ArrayList;

public class SachService {
    private ArrayList<Sach> dssach = new ArrayList<>();
    public boolean themSach(Sach sc){
        if(sc==null||sc.getMaSach().isEmpty()||sc.getTenSach().isEmpty()||sc.getTacGia().isEmpty()||sc.getNamXuatBan()==0||sc.getGia()==0){
            throw new IllegalArgumentException("Cac truong ko dc de trong");
        }
        if(sc.getNamXuatBan() < 1990 || sc.getNamXuatBan() > 2025){
            throw new IllegalArgumentException("nam xuat ban phai tư 1990 den 2025");
        }
        dssach.add(sc);
        return true;
    }
    public boolean suaSach(String id, String tenmoi, String tacgiamoi, int namXuatBanmoi, float giamoi){
        for(Sach sc : dssach){
          if(sc.getMaSach().equals(id)){
              if(sc.getMaSach().isEmpty()||sc.getTenSach().isEmpty()||sc.getTacGia().isEmpty()||sc.getNamXuatBan()==0||sc.getGia()==0){
                  throw new IllegalArgumentException("Cac truong ko dc de trong");
              }
              if(namXuatBanmoi < 1990 || namXuatBanmoi > 2025){
                  throw new IllegalArgumentException("nam xuat ban phai tư 1990 den 2025");
              }
              sc.setTenSach(tenmoi);
              sc.setTacGia(tacgiamoi);
              sc.setNamXuatBan(namXuatBanmoi);
              sc.setGia(giamoi);
          }
        }
        return true;
    }
}
