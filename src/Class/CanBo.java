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
public class CanBo {
    // thuoc tinh
    private String hoTen_318;
    private String ngaySinh_318;
    private String gioiTinh_318;
    private String diaChi_318;
    
    //phuong thuc
    //ham khoi tao khong doi so
    public CanBo(){
        
    }
    //ham khoi tao co doi so

    public CanBo(String hoTen, String ngaySinh, String gioiTinh, String diaChi) {
        this.hoTen_318 = hoTen;
        this.ngaySinh_318 = ngaySinh;
        this.gioiTinh_318 = gioiTinh;
        this.diaChi_318 = diaChi;
    }
    
    //ham nhap
    public void nhapThongTin(Scanner sc){
        System.out.print("\tNhap ho ten: ");hoTen_318=sc.nextLine();
        System.out.print("\tNhap ngay sinh (dd/MM/yyyy): ");ngaySinh_318=sc.nextLine();
        System.out.print("\tNhap gioi tinh: ");gioiTinh_318=sc.nextLine();
        System.out.print("\tNhap dia chi: ");diaChi_318=sc.nextLine();
    }
    
    //ham hien thi
    public void hienThiThongTin(){
        System.out.println("\tHo ten: "+hoTen_318);
        System.out.println("\tNgay sinh: "+ngaySinh_318);
        System.out.println("\tGioi tinh: "+gioiTinh_318);
        System.out.println("\tDia chi: "+diaChi_318);
    }
    
    //ham lay thong tin ho ten
    public String getHoTen(){
        return this.hoTen_318; 
    }
}
