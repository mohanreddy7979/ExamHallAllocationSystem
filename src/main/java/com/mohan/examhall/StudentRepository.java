package com.mohan.examhall;

import java.sql.*;
import java.util.*;

public class StudentRepository {

    public void save(Student s){
        try(Connection conn=DBConnection.getConnection()){
            PreparedStatement ps=conn.prepareStatement(
                "MERGE INTO students KEY(id) VALUES(?,?,?)");
            ps.setInt(1,s.getId());
            ps.setString(2,s.getName());
            ps.setString(3,s.getGroup());
            ps.executeUpdate();
        } catch(SQLException e){ System.out.println("⚠ "+e.getMessage()); }
    }

    public void delete(Student s){
        try(Connection conn=DBConnection.getConnection()){
            PreparedStatement ps=conn.prepareStatement("DELETE FROM students WHERE id=?");
            ps.setInt(1,s.getId());
            ps.executeUpdate();
        } catch(SQLException e){ System.out.println("⚠ "+e.getMessage()); }
    }

    public List<Student> findAll(){
        List<Student> list=new ArrayList<>();
        try(Connection conn=DBConnection.getConnection()){
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery("SELECT * FROM students");
            while(rs.next()){
                list.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getString("group_name")));
            }
        } catch(SQLException e){ System.out.println("⚠ "+e.getMessage()); }
        return list;
    }

    public Student findById(int id){
        try(Connection conn=DBConnection.getConnection()){
            PreparedStatement ps=conn.prepareStatement("SELECT * FROM students WHERE id=?");
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            if(rs.next()) return new Student(rs.getInt("id"), rs.getString("name"), rs.getString("group_name"));
        } catch(SQLException e){ System.out.println("⚠ "+e.getMessage()); }
        return null;
    }
}