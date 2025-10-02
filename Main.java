/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritance;

/**
 *
 * @author hayun
 */
public class Main {
    public static void main(String []args){
        SegiEmpat se = new SegiEmpat();
        se.panjang = 10;
        se.lebar = 10;
        se.hitungKeliling();
        se.hitungLuas();
        System.out.println("Luas SE sebelum diperbesar = " +se.luas);
        System.out.println("Keliling SE sebelum diperbesar = " +se.keliling);
        se.perbesar();
        se.hitungLuas();
        se.hitungKeliling();
        System.out.println("Luas SE setelah diperbesar = " +se.luas);
        System.out.println("Keliling SE setelah diperbesar = " +se.keliling);
    }
}
