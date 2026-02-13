/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aliaatikahsana
 */
public class DataAnggota {
    private int idAnggota;
    private String nama;
    private String email;
    
    public DataAnggota(){
        
    }
    
    public DataAnggota(int idAnggota, String nama, String email){
        this.idAnggota  = idAnggota;
        this.nama = nama;
        this.email = email;
    }
    
    public int getIdAnggota(){
        return idAnggota;
    }
    
    public void setIdAnggota(int idAnggota){
        this.idAnggota = idAnggota;
    }
    
    public String getNama(){
        return nama;
    }
    
    public void setNama(String nama){
        this.nama = nama;
    }
    
    public String getEmail(){
        return email;
    }
    
    public void setEmail(String email){
        this.email = email;
    }
}
