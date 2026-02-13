

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aliaatikahsana
 */

import java.sql.SQLException;
import java.lang.Exception;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class BukuDAO {
    private Connection conn;
    
    public BukuDAO(){
        try{
            conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/Perpustakaan",
            "root",
            ""
            );
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void tambahBuku(Buku buku){
        String sql = "INSERT INTO buku (id, judul, penulis) VALUES (?,?,?)";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, buku.getId());
            ps.setString(2, buku.getJudul());
            ps.setString(3, buku.getPenulis());
            ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    
    public void pinjamBuku(Buku buku){
        String sql ="Update Buku SET stok = stok -1 where id = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){ //belum 
            ps.setInt(1, buku.getId());
            ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    }
    
    
    

