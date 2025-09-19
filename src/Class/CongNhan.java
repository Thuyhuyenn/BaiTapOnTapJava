/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

import java.util.Scanner;

/**
 *
 * @author admin
 */
public class CongNhan extends CanBo {
    //thuoc tinh
    private String bac_318;
    
    //phuong thuc
    //ham khoi tao khong doi so
    public CongNhan(){
        
    }
    
    //ham khoi tao co doi so

    public CongNhan(String bac, String hoTen, String ngaySinh, String gioiTinh, String diaChi) {
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.bac_318 = bac;
    }
    
    //ham nhap
    public void nhapThongTin(Scanner sc){
        super.nhapThongTin(sc);
        System.out.print("\tNhap bac: ");
        bac_318 = sc. nextLine();
    }
    
    //ham hien thi
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tBac: "+bac_318);
    }
}
