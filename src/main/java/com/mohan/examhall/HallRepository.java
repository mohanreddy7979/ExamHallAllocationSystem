package com.mohan.examhall;

import java.sql.*;
import java.util.*;

public class HallRepository {

    public void save(Hall h){
        try(Connection conn=DBConnection.getConnection()){
            PreparedStatement ps=conn.prepareStatement(
                "MERGE INTO halls KEY(id) VALUES(?,?,?)");
            ps.setInt(1,h.getId());
            ps.setString(2,h.getName());
            ps.setInt(3,h.getCapacity());
            ps.executeUpdate();
        } catch(SQLException e){ System.out.println("⚠ "+e.getMessage()); }
    }

    public void delete(Hall h){
        try(Connection conn=DBConnection.getConnection()){
            PreparedStatement ps=conn.prepareStatement("DELETE FROM halls WHERE id=?");
            ps.setInt(1,h.getId());
            ps.executeUpdate();
        } catch(SQLException e){ System.out.println("⚠ "+e.getMessage()); }
    }

    public List<Hall> findAll(){
        List<Hall> list=new ArrayList<>();
        try(Connection conn=DBConnection.getConnection()){
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery("SELECT * FROM halls");
            while(rs.next()){
                list.add(new Hall(rs.getInt("id"), rs.getString("name"), rs.getInt("capacity")));
            }
        } catch(SQLException e){ System.out.println("⚠ "+e.getMessage()); }
        return list;
    }

    public Hall findById(int id){
        try(Connection conn=DBConnection.getConnection()){
            PreparedStatement ps=conn.prepareStatement("SELECT * FROM halls WHERE id=?");
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            if(rs.next()) return new Hall(rs.getInt("id"), rs.getString("name"), rs.getInt("capacity"));
        } catch(SQLException e){ System.out.println("⚠ "+e.getMessage()); }
        return null;
    }
}
