/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritance;

/**
 *
 * @author hayun
 */
public class SegiTigaSamaKaki extends BangunDatar implements Resizeable{
    public double alas, tinggi;
    
    @Override
    public void hitungLuas(){
        luas = 0.5 * alas * tinggi;
    }
    
    @Override
    public void hitungKeliling(){
        double simir = Math.sqrt((0.5 * alas * 0.5 * alas)+(tinggi*tinggi));
        keliling = (2*simir)+alas;
    }
    
    @Override
    public void perbesar(){
        this.alas = this.alas * 2;
        this.tinggi = this.tinggi * 2;
    }
    
     @Override
    public void perkecil(){
        this.alas = this.alas / 2;
        this.tinggi = this.tinggi / 2;
    }
}
