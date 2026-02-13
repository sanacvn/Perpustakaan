import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aliaatikahsana
 */
public class PeminjamanDAO {
    private Connection conn;
    
    public PeminjamanDAO(){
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
    
    public void simpan(DataPeminjaman p) {
        try {
            String sql = "INSERT INTO peminjaman VALUES (?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(2, p.getNama());
            ps.setString(3, p.getBuku());
            ps.setString(4, p.getTanggalPinjam());
            ps.setString(5, p.getTanggalBalik());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<DataPeminjaman> ambilData() {
        List<DataPeminjaman> list = new ArrayList<>();
        
        try {
            String sql = "SELECT * FROM peminjaman";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                DataPeminjaman p = new DataPeminjaman();
                p.setNama(rs.getString(2));
                p.setBuku(rs.getString(3));
                p.setTanggalPinjam(rs.getString(4));
                p.setTanggalBalik(rs.getString(5));
                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
