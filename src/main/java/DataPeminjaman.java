/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aliaatikahsana
 */

import java.time.LocalDate;

public class DataPeminjaman {
    private String nama;
    private String buku;
    private String tanggalPinjam;
    private String tanggalBalik;
    
    public DataPeminjaman(){
        
    }
    
    public DataPeminjaman(String nama, String buku, String tanggalPinjam, String tanggalBalik){
        this.nama = nama;
        this.buku = buku;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalBalik = tanggalBalik;
    }
    
    public String getNama(){
        return nama;
    }
    
    public void setNama(String nama){
        this.nama = nama;
    }
    
    public String getBuku(){
        return buku;
    }
    
    public void setBuku(String buku){
        this.buku = buku;
    }
    
    public void setTanggalPinjam(String tanggalPinjam){
        this.tanggalPinjam = tanggalPinjam;
    }
    
    public String getTanggalPinjam(){
        return tanggalPinjam;
    }
    
    public String getTanggalBalik(){
        return tanggalBalik;
    }
    
    public void setTanggalBalik(String tanggalBalik){
        this.tanggalBalik = tanggalBalik;
    }
    
}

