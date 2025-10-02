/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritance;

/**
 *
 * @author hayun
 */
public class SegiEmpat extends BangunDatar implements Resizeable {
    public double panjang , lebar , diagonal;
    @Override
    public void hitungLuas(){
        luas = panjang*lebar;
    }

    @Override
    public void hitungKeliling(){
        keliling  = 2*(panjang + lebar);
    }
    
    @Override 
    public void perbesar(){
        this.panjang = this.panjang * 2;
        this.lebar = this.lebar * 2;
    }
    
    @Override 
    public void perkecil(){
        this.panjang = this.panjang / 2;
        this.lebar = this.lebar / 2;
    }
}
