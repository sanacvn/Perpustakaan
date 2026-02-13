/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aliaatikahsana
 */

import java.util.ArrayList;
import java.util.List;

public class PengelolaBukuDB {
    private BukuDAO dao;
    
    public PengelolaBukuDB(){
        dao=new BukuDAO();
    }

    private List<Buku> daftarBuku = new ArrayList<>();

    public void tambahBuku(int id, String judul, String penulis) {
        Buku buku = new Buku();
        buku.setId(id);
        buku.setJudul(judul);
        buku.setPenulis(penulis);
        dao.tambahBuku(buku);
    }

    public List<Buku> ambilSemuaBuku() {
        return daftarBuku;
    }

    public void ambilDetailSemuaBuku() {
        for (Buku buku : daftarBuku) {
            {
                System.out.println("ID: " + buku.getId() + "\n"
                        + "Judul: " + buku.getJudul() + "\n"
                        + "Penulis: " + buku.getPenulis());

            }
        }
    }
    

    public Buku ambilBukuSesuaiId(int id) {
        for (Buku buku : daftarBuku) {
            if (buku.getId()== id) {
                return buku;
            }
        }
        return null;
    }

   
    public boolean ubahBuku(int id, String judulBaru, String penulisBaru) {
        Buku buku = ambilBukuSesuaiId(id);
        if (buku != null) {
            daftarBuku.remove(buku);
            Buku bukuBaru = new Buku();    
            bukuBaru.setId(id);
            bukuBaru.setJudul(judulBaru);
            bukuBaru.setPenulis(penulisBaru);
            daftarBuku.add(bukuBaru); 
            return true;
        }
        return false;
    }

    
    public boolean hapusBuku(int id) {
        Buku buku = ambilBukuSesuaiId(id);
        if (buku != null) {
            daftarBuku.remove(buku);
            return true;
        }
        return false;
    }
}