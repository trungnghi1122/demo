package iuh.fit.bai5_tuan3.dao;

import iuh.fit.bai5_tuan3.model.Employee;
import iuh.fit.bai5_tuan3.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public List<Employee> listByDept(int deptId) throws Exception {
        String sql = "SELECT id, name, salary, department_id FROM employees WHERE department_id=? ORDER BY id";
        List<Employee> list = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, deptId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Employee(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDouble("salary"),
                            rs.getInt("department_id")));
                }
            }
        }
        return list;
    }

    public Employee findById(int id) throws Exception {
        String sql = "SELECT id, name, salary, department_id FROM employees WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())
                    return new Employee(rs.getInt("id"), rs.getString("name"),
                            rs.getDouble("salary"), rs.getInt("department_id"));
            }
        }
        return null;
    }

    public void insert(Employee e) throws Exception {
        String sql = "INSERT INTO employees(name, salary, department_id) VALUES(?,?,?)";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getName());
            ps.setDouble(2, e.getSalary());
            ps.setInt(3, e.getDepartmentId());
            ps.executeUpdate();
        }
    }

    public void update(Employee e) throws Exception {
        String sql = "UPDATE employees SET name=?, salary=?, department_id=? WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getName());
            ps.setDouble(2, e.getSalary());
            ps.setInt(3, e.getDepartmentId());
            ps.setInt(4, e.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM employees WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
