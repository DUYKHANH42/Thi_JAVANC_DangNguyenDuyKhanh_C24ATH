/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import context.DbContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.TheLoai;

/**
 *
 * @author ADMIN
 */
public class TheLoaiDAO {

    Connection conn;
    PreparedStatement ps;
    ResultSet rs;

    public ArrayList<TheLoai> getAll() {
        ArrayList<TheLoai> ds = new ArrayList<>();
        String sql = "select * from theloai";
        conn = new DbContext().getConnection();
        try {
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                ds.add(new TheLoai(rs.getInt(1), rs.getString(2)));
            }
        } catch (Exception ex) {
            System.out.println("Loi:" + ex.toString());
        }
        return ds;
    }

    public TheLoai getByID(int maloai) {
        String sql = "select * from theloai where MaLoai=?";
        conn = new DbContext().getConnection();
        try {
            ps = conn.prepareStatement(sql);
             ps.setInt(1, maloai);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new TheLoai(rs.getInt(1), rs.getString(2));
             }
        } catch (Exception ex) {
            System.out.println("Loi:" + ex.toString());
        }
        return null;
    }

    public static void main(String[] args) {
        TheLoaiDAO tlDAO = new TheLoaiDAO();
        for (TheLoai tl : tlDAO.getAll()) {
            System.out.println(tl);
        }
    }
}
