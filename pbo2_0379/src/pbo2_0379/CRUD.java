package pbo2_0379;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CRUD {
    private String database = "pbo_2310010379";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/" + database;
    public Connection koneksiDB;
    public String var_judul, var_keterangan = null;
    public boolean validasi = false;
    public String var_nama = null;
    
    public CRUD() {
        try {
            Driver driverKoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverKoneksi);
            
            koneksiDB = DriverManager.getConnection(url, username, password);
            
            System.out.println("Berhasil koneksi!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
    
    // Method loadData yang generik - akan menampilkan kolom sesuai dengan query
    public void loadData(JTable tabel, String sql){
        try {
            Statement perintah = koneksiDB.createStatement();
            ResultSet ds = perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();
            
            // Ambil nama kolom dari metadata
            for (int i = 1; i <= kolom; i++) {
                model.addColumn(data.getColumnName(i));
            }
            
            model.getDataVector().clear();
            model.fireTableDataChanged();
            while (ds.next()){
                Object[] baris = new Object[kolom];
                for(int j = 1; j <= kolom; j++){
                    baris[j-1] = ds.getObject(j);
                }
                model.addRow(baris);  
            }
            tabel.setModel(model);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error load data: " + e.getMessage());
        }
    }
    
    // Method untuk Agenda
    public void simpanAgendaPrepared(String id, String judul, String tglAwal, String tglAkhir, String keterangan) {
        try {
            String checkPrimary = "SELECT * FROM tbl_agenda WHERE id_agenda='" + id + "'";
            Statement checkData = koneksiDB.createStatement();
            ResultSet res = checkData.executeQuery(checkPrimary);
            
            if (res.next()) {
                String isi = "Judul: " + res.getString("judul")
                        + "\nTanggal Awal: " + res.getString("tgl_awal")
                        + "\nTanggal Akhir: " + res.getString("tgl_akhir");
                
                JOptionPane.showMessageDialog(null, "ID Agenda sudah terdaftar!\n" + isi);
                
                this.validasi = true;
                this.var_judul = res.getString("judul");
                this.var_keterangan = res.getString("keterangan");
            } else {
                String sql = "INSERT INTO tbl_agenda(id_agenda,judul,tgl_awal,tgl_akhir,keterangan) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement perintah = koneksiDB.prepareStatement(sql);
                perintah.setString(1, id);
                perintah.setString(2, judul);
                perintah.setString(3, tglAwal);
                perintah.setString(4, tglAkhir);
                perintah.setString(5, keterangan);
                perintah.executeUpdate();
            
                JOptionPane.showMessageDialog(null, "Data agenda berhasil disimpan!");
                
                this.validasi = false;
                this.var_judul = null;
                this.var_keterangan = null;
            }                  
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error simpan agenda: " + e.getMessage());
        }
    }
    
    public void ubahAgendaPrepared(String id, String judul, String tglAwal, String tglAkhir, String keterangan) {
        try {
            String sqlUbah = "UPDATE tbl_agenda SET judul=?, tgl_awal=?, tgl_akhir=?, keterangan=? WHERE id_agenda=?";
            
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, judul);
            ubah.setString(2, tglAwal);
            ubah.setString(3, tglAkhir);
            ubah.setString(4, keterangan);
            ubah.setString(5, id);
            
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data agenda berhasil diubah!");            
        } catch (Exception e) {   
            JOptionPane.showMessageDialog(null, "Error ubah agenda: " + e.getMessage());
        }
    }
    
    public void hapusAgendaPrepared(String id) {
        try {
            String sqlHapus = "DELETE FROM tbl_agenda WHERE id_agenda=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, id);
            hapus.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Data agenda berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error hapus agenda: " + e.getMessage());
        }
    }
    
    // Method untuk Kategori
    public void simpanKategoriPrepared(String id, String nama) {
        try {
            String checkPrimary = "SELECT * FROM tbl_kategori WHERE id_kategori='" + id + "'";
            Statement checkData = koneksiDB.createStatement();
            ResultSet res = checkData.executeQuery(checkPrimary);
            
            if (res.next()) {
                String isi = "Nama Kategori: " + res.getString("nama_kategori");
                
                JOptionPane.showMessageDialog(null, "ID Kategori sudah terdaftar!\n" + isi);
                
                this.validasi = true;
                this.var_nama = res.getString("nama_kategori");
            } else {
                String sql = "INSERT INTO tbl_kategori(id_kategori, nama_kategori) VALUES (?, ?)";
                PreparedStatement perintah = koneksiDB.prepareStatement(sql);
                perintah.setString(1, id);
                perintah.setString(2, nama);
                perintah.executeUpdate();
            
                JOptionPane.showMessageDialog(null, "Data kategori berhasil disimpan!");
                
                this.validasi = false;
                this.var_nama = null;
            }                  
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error simpan kategori: " + e.getMessage());
        }
    }

    public void ubahKategoriPrepared(String id, String nama) {
        try {
            String sqlUbah = "UPDATE tbl_kategori SET nama_kategori=? WHERE id_kategori=?";
            
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, nama);
            ubah.setString(2, id);
            
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kategori berhasil diubah!");            
        } catch (Exception e) {   
            JOptionPane.showMessageDialog(null, "Error ubah kategori: " + e.getMessage());
        }
    }

    public void hapusKategoriPrepared(String id) {
        try {
            String sqlHapus = "DELETE FROM tbl_kategori WHERE id_kategori=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setString(1, id);
            hapus.executeUpdate();
        
            JOptionPane.showMessageDialog(null, "Data kategori berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error hapus kategori: " + e.getMessage());
        }
    }
    
            // Method untuk Pemasukan
public void simpanPemasukanPrepared(String id, String idKategori, String nama, String tipe, String total) {
    try {
        String checkPrimary = "SELECT * FROM tbl_pemasukan WHERE id_pemasukan='" + id + "'";
        Statement checkData = koneksiDB.createStatement();
        ResultSet res = checkData.executeQuery(checkPrimary);
        
        if (res.next()) {
            String isi = "Nama: " + res.getString("nama")
                    + "\nTipe Pemasukan: " + res.getString("tipe_pemasukan")
                    + "\nTotal: " + res.getString("total_pemasukan");
            
            JOptionPane.showMessageDialog(null, "ID Pemasukan sudah terdaftar!\n" + isi);
            
            this.validasi = true;
            this.var_nama = res.getString("nama");
        } else {
            String sql = "INSERT INTO tbl_pemasukan(id_pemasukan, id_kategori, nama, tipe_pemasukan, total_pemasukan) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement perintah = koneksiDB.prepareStatement(sql);
            perintah.setString(1, id);
            perintah.setString(2, idKategori);
            perintah.setString(3, nama);
            perintah.setString(4, tipe);
            perintah.setString(5, total);
            perintah.executeUpdate();
        
            JOptionPane.showMessageDialog(null, "Data pemasukan berhasil disimpan!");
            
            this.validasi = false;
            this.var_nama = null;
        }                  
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error simpan pemasukan: " + e.getMessage());
    }
}

public void ubahPemasukanPrepared(String id, String idKategori, String nama, String tipe, String total) {
    try {
        String sqlUbah = "UPDATE tbl_pemasukan SET id_kategori=?, nama=?, tipe_pemasukan=?, total_pemasukan=? WHERE id_pemasukan=?";
        
        PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
        ubah.setString(1, idKategori);
        ubah.setString(2, nama);
        ubah.setString(3, tipe);
        ubah.setString(4, total);
        ubah.setString(5, id);
        
        ubah.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data pemasukan berhasil diubah!");            
    } catch (Exception e) {   
        JOptionPane.showMessageDialog(null, "Error ubah pemasukan: " + e.getMessage());
    }
}

public void hapusPemasukanPrepared(String id) {
    try {
        String sqlHapus = "DELETE FROM tbl_pemasukan WHERE id_pemasukan=?";
        PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
        hapus.setString(1, id);
        hapus.executeUpdate();
    
        JOptionPane.showMessageDialog(null, "Data pemasukan berhasil dihapus!");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error hapus pemasukan: " + e.getMessage());
    }
}

// Method untuk Pengeluaran
public void simpanPengeluaranPrepared(String id, String idKategori, String tglPengeluaran, String nominal, String keterangan) {
    try {
        String checkPrimary = "SELECT * FROM tbl_pengeluaran WHERE id_pengeluaran='" + id + "'";
        Statement checkData = koneksiDB.createStatement();
        ResultSet res = checkData.executeQuery(checkPrimary);
        
        if (res.next()) {
            String isi = "Tanggal: " + res.getString("tgl_pengeluaran")
                    + "\nNominal: " + res.getString("nominal")
                    + "\nKeterangan: " + res.getString("keterangan");
            
            JOptionPane.showMessageDialog(null, "ID Pengeluaran sudah terdaftar!\n" + isi);
            
            this.validasi = true;
            this.var_keterangan = res.getString("keterangan");
        } else {
            // HANYA INSERT 5 KOLOM, biarkan id_petugas NULL
            String sql = "INSERT INTO tbl_pengeluaran(id_pengeluaran, id_kategori, tgl_pengeluaran, nominal, keterangan) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement perintah = koneksiDB.prepareStatement(sql);
            perintah.setString(1, id);
            perintah.setString(2, idKategori);
            perintah.setString(3, tglPengeluaran);
            perintah.setString(4, nominal);
            perintah.setString(5, keterangan);
            perintah.executeUpdate();
        
            JOptionPane.showMessageDialog(null, "Data pengeluaran berhasil disimpan!");
            
            this.validasi = false;
            this.var_keterangan = null;
        }                  
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error simpan pengeluaran: " + e.getMessage());
    }
}

public void ubahPengeluaranPrepared(String id, String idKategori, String tglPengeluaran, String nominal, String keterangan) {
    try {
        // HANYA UPDATE 4 KOLOM, tidak ubah id_petugas
        String sqlUbah = "UPDATE tbl_pengeluaran SET id_kategori=?, tgl_pengeluaran=?, nominal=?, keterangan=? WHERE id_pengeluaran=?";
        
        PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
        ubah.setString(1, idKategori);
        ubah.setString(2, tglPengeluaran);
        ubah.setString(3, nominal);
        ubah.setString(4, keterangan);
        ubah.setString(5, id);
        
        ubah.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data pengeluaran berhasil diubah!");            
    } catch (Exception e) {   
        JOptionPane.showMessageDialog(null, "Error ubah pengeluaran: " + e.getMessage());
    }
}

public void hapusPengeluaranPrepared(String id) {
    try {
        String sqlHapus = "DELETE FROM tbl_pengeluaran WHERE id_pengeluaran=?";
        PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
        hapus.setString(1, id);
        hapus.executeUpdate();
    
        JOptionPane.showMessageDialog(null, "Data pengeluaran berhasil dihapus!");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error hapus pengeluaran: " + e.getMessage());
    }
}
}