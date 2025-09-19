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
public class KySu extends CanBo {
    //thuoc tinh
    private String nganhDaoTao_318;
    
    //phuong thuc
    //ham khoi tao khong doi so
    public KySu(){
        
    }
    
    //ham khoi tao co doi so

    public KySu(String nganhDaoTao, String hoTen, String ngaySinh, String gioiTinh, String diaChi) {
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.nganhDaoTao_318 = nganhDaoTao;
    }
    
    //ham nhap
    public void nhapThongTin(Scanner sc){
        super.nhapThongTin(sc);
        System.out.print("\tNhap nganh dao tao: ");nganhDaoTao_318=sc.nextLine();
        
    }
    
    //ham hien thi
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tNganh dao tao: "+nganhDaoTao_318);
    }
}
