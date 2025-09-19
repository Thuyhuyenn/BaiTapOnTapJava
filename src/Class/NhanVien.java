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
public class NhanVien extends CanBo {
    //thuoc tinh
    private String congViec_318;
    
    //phuong thuc
    //ham khoi tao khong doi so
    public NhanVien(){
        
    }
    //ham khoi tao co doi so

    public NhanVien(String congViec, String hoTen, String ngaySinh, String gioiTinh, String diaChi) {
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.congViec_318 = congViec;
    }
    
    //ham nhap
    public void nhapThongTin(Scanner sc){
        super.nhapThongTin(sc);
        System.out.print("\tNhap cong viec: "); congViec_318=sc.nextLine();
    }
    
    //ham hien thi
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tCong viec: " + congViec_318);
    }
}
