package iuh.fit.bai5_tuan3.dao;

import iuh.fit.bai5_tuan3.model.Department;
import iuh.fit.bai5_tuan3.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {

    public List<Department> listAll() throws Exception {
        String sql = "SELECT id, name FROM departments ORDER BY id";
        List<Department> list = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Department(rs.getInt("id"), rs.getString("name")));
            }
        }
        return list;
    }

    public List<Department> searchByName(String kw) throws Exception {
        String sql = "SELECT id, name FROM departments WHERE name LIKE ? ORDER BY id";
        List<Department> list = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + (kw == null ? "" : kw.trim()) + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Department(rs.getInt("id"), rs.getString("name")));
                }
            }
        }
        return list;
    }

    public Department findById(int id) throws Exception {
        String sql = "SELECT id, name FROM departments WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Department(rs.getInt("id"), rs.getString("name"));
            }
        }
        return null;
    }

    public void insert(Department d) throws Exception {
        String sql = "INSERT INTO departments(name) VALUES(?)";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, d.getName());
            ps.executeUpdate();
        }
    }

    public void update(Department d) throws Exception {
        String sql = "UPDATE departments SET name=? WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, d.getName());
            ps.setInt(2, d.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM departments WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
