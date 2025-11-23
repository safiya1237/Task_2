package com.example.dao; //CRUD methods

import com.example.db.DbUtil;
import com.example.model.Student;
import java.sql.*;

public class StudentDAO {
    public void insertStudent(String name, int age) throws Exception {
        String q = "INSERT INTO students(name, age) VALUES(?, ?)";
        Connection con = DbUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.executeUpdate();
        System.out.println("Inserted Successfully!");
    }

    public void getAllStudents() throws Exception {
        String q = "SELECT * FROM students";
        Connection con = DbUtil.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(q);
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("age"));
        }
    }

    public void updateStudent(int id, String newName) throws Exception {
        String q = "UPDATE students SET name=? WHERE id=?";
        Connection con = DbUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, newName);
        ps.setInt(2, id);
        ps.executeUpdate();
        System.out.println("Updated Successfully!");
    }

    public void deleteStudent(int id) throws Exception {
        String q = "DELETE FROM students WHERE id=?";
        Connection con = DbUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(q);
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Deleted Successfully!");
    }
}
