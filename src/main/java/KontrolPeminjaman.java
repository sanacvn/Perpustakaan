/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aliaatikahsana
 */
import java.util.List;

public class KontrolPeminjaman {
    private PeminjamanDAO dao = new PeminjamanDAO();
    
    public boolean validasiDanSimpan(String nama, String buku, String tanggalPinjam, String tanggalBalik){
        if(nama.isEmpty()||buku.isEmpty()){
            return false;
        }
        DataPeminjaman p = new DataPeminjaman(nama, buku, tanggalPinjam, tanggalBalik);
        dao.simpan(p);
        return true;
    }
    
    public List<DataPeminjaman> ambilSemua(){
        return dao.ambilData();    
    }
}
