package com.example.model;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String hoTen;
    private String email;
    private int tuoi;
    private String gioiTinh;
    private String chuyenNganh;

    public User() {}

    public User(int id, String hoTen, String email, int tuoi, String gioiTinh, String chuyenNganh) {
        this.id = id;
        this.hoTen = hoTen;
        this.email = email;
        this.tuoi = tuoi;
        this.gioiTinh = gioiTinh;
        this.chuyenNganh = chuyenNganh;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getTuoi() { return tuoi; }
    public void setTuoi(int tuoi) { this.tuoi = tuoi; }

    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }

    public String getChuyenNganh() { return chuyenNganh; }
    public void setChuyenNganh(String chuyenNganh) { this.chuyenNganh = chuyenNganh; }

}
