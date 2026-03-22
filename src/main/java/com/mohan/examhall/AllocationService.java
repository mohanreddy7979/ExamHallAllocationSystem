package com.mohan.examhall;

import java.sql.*;
import java.util.*;

public class AllocationService {

    private StudentRepository studentRepo = new StudentRepository();
    private HallRepository hallRepo = new HallRepository();
    private Scanner scanner = new Scanner(System.in);

    private Map<Student, Hall> allocations = new HashMap<>();

    public AllocationService(){
        loadAllocations();
    }

    private void loadAllocations(){
        try(Connection conn=DBConnection.getConnection()){
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery("SELECT * FROM allocations");
            while(rs.next()){
                Student s=studentRepo.findById(rs.getInt("student_id"));
                Hall h=hallRepo.findById(rs.getInt("hall_id"));
                if(s!=null && h!=null) allocations.put(s,h);
            }
        } catch(SQLException e){ System.out.println("⚠ "+e.getMessage()); }
    }

    private void saveAllocation(Student s, Hall h){
        try(Connection conn=DBConnection.getConnection()){
            PreparedStatement ps=conn.prepareStatement(
                "MERGE INTO allocations KEY(student_id) VALUES(?,?)");
            ps.setInt(1,s.getId());
            ps.setInt(2,h.getId());
            ps.executeUpdate();
        } catch(SQLException e){ System.out.println("⚠ "+e.getMessage()); }
    }

    private void deleteAllocation(Student s){
        try(Connection conn=DBConnection.getConnection()){
            PreparedStatement ps=conn.prepareStatement("DELETE FROM allocations WHERE student_id=?");
            ps.setInt(1,s.getId());
            ps.executeUpdate();
        } catch(SQLException e){ System.out.println("⚠ "+e.getMessage()); }
    }

    // ------------------- CLI Helper Methods -------------------
    public int getIntInput(String prompt){
        while(true){
            try{
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            }catch(Exception e){ System.out.println("❌ Invalid number"); }
        }
    }

    public String getStringInput(String prompt){
        while(true){
            System.out.print(prompt);
            String s=scanner.nextLine().trim();
            if(!s.isEmpty()) return s;
            System.out.println("❌ Cannot be empty");
        }
    }

    // ------------------- Students -------------------
    public void addStudent(){
        int id = getIntInput("Enter Student ID: ");
        String name = getStringInput("Enter Name: ");
        String group = getStringInput("Enter Group/Class: ");
        Student s=new Student(id,name,group);
        studentRepo.save(s);
        System.out.println("✅ Student added!");
    }

    public void editStudent(){
        int id=getIntInput("Enter Student ID to edit: ");
        Student s=studentRepo.findById(id);
        if(s!=null){
            String name=getStringInput("Enter new name: ");
            String group=getStringInput("Enter new group: ");
            s.setName(name); s.setGroup(group);
            studentRepo.save(s);
            System.out.println("✅ Student updated!");
        }else System.out.println("❌ Student not found!");
    }

    public void deleteStudent(){
        int id=getIntInput("Enter Student ID to delete: ");
        Student s=studentRepo.findById(id);
        if(s!=null){
            String confirm=getStringInput("Delete "+s.getName()+"? (Y/N): ");
            if(confirm.equalsIgnoreCase("Y")){
                studentRepo.delete(s);
                allocations.remove(s);
                deleteAllocation(s);
                System.out.println("✅ Student deleted!");
            }else System.out.println("❌ Deletion cancelled");
        }else System.out.println("❌ Student not found");
    }

    public void showAllStudents(){
        List<Student> students=studentRepo.findAll();
        if(students.isEmpty()){ System.out.println("No students"); return; }
        System.out.printf("%-10s %-20s %-10s\n","ID","Name","Group");
        System.out.println("----------------------------------");
        for(Student s:students){
            System.out.printf("%-10d %-20s %-10s\n",s.getId(),s.getName(),s.getGroup());
        }
    }

    public void searchStudent(){
        String input=getStringInput("Enter ID or Name: ");
        boolean found=false;
        System.out.printf("%-10s %-20s %-10s\n","ID","Name","Group");
        System.out.println("----------------------------------");
        for(Student s: studentRepo.findAll()){
            if(String.valueOf(s.getId()).equals(input) || s.getName().equalsIgnoreCase(input)){
                System.out.printf("%-10d %-20s %-10s\n",s.getId(),s.getName(),s.getGroup());
                found=true;
            }
        }
        if(!found) System.out.println("❌ No student found");
    }

    // ------------------- Halls -------------------
    public void addHall(){
        int id=getIntInput("Enter Hall ID: ");
        String name=getStringInput("Enter Hall Name: ");
        int capacity=24; 
        System.out.println("Capacity is fixed to 24 members.");
        hallRepo.save(new Hall(id,name,capacity));
        System.out.println("✅ Hall added!");
    }

    public void editHall(){
        int id=getIntInput("Enter Hall ID to edit: ");
        Hall h=hallRepo.findById(id);
        if(h!=null){
            String name=getStringInput("Enter new name: ");
            int capacity=24;
            System.out.println("Capacity is kept at 24 members.");
            h.setName(name); h.setCapacity(capacity);
            hallRepo.save(h);
            System.out.println("✅ Hall updated!");
        }else System.out.println("❌ Hall not found");
    }

    public void deleteHall(){
        int id=getIntInput("Enter Hall ID to delete: ");
        Hall h=hallRepo.findById(id);
        if(h!=null){
            String confirm=getStringInput("Delete "+h.getName()+"? (Y/N): ");
            if(confirm.equalsIgnoreCase("Y")){
                hallRepo.delete(h);
                allocations.entrySet().removeIf(entry->entry.getValue().getId()==id);
                try(Connection conn=DBConnection.getConnection()){
                    PreparedStatement ps=conn.prepareStatement("DELETE FROM allocations WHERE hall_id=?");
                    ps.setInt(1,id); ps.executeUpdate();
                }catch(SQLException e){}
                System.out.println("✅ Hall deleted!");
            }else System.out.println("❌ Deletion cancelled");
        }else System.out.println("❌ Hall not found");
    }

    public void showAllHalls(){
        List<Hall> halls=hallRepo.findAll();
        if(halls.isEmpty()){ System.out.println("No halls"); return; }
        System.out.printf("%-10s %-20s %-10s\n","ID","Name","Capacity");
        System.out.println("----------------------------------");
        for(Hall h:halls){
            System.out.printf("%-10d %-20s %-10d\n",h.getId(),h.getName(),h.getCapacity());
        }
    }

    public void searchHall(){
        String input=getStringInput("Enter ID or Name: ");
        boolean found=false;
        System.out.printf("%-10s %-20s %-10s\n","ID","Name","Capacity");
        System.out.println("----------------------------------");
        for(Hall h: hallRepo.findAll()){
            if(String.valueOf(h.getId()).equals(input) || h.getName().equalsIgnoreCase(input)){
                System.out.printf("%-10d %-20s %-10d\n",h.getId(),h.getName(),h.getCapacity());
                found=true;
            }
        }
        if(!found) System.out.println("❌ No hall found");
    }

    // ------------------- Allocations -------------------
    public void allocateSeats(){
        List<Student> students=studentRepo.findAll();
        List<Hall> halls=hallRepo.findAll();
        if(students.isEmpty() || halls.isEmpty()){ System.out.println("❌ Cannot allocate"); return; }
        allocations.clear();

        System.out.println("1. Automatic  2. Manual  3. Random");
        int choice=getIntInput("Choose allocation type: ");
        switch(choice){
            case 1: automaticAllocation(students,halls); break;
            case 2: manualAllocation(students,halls); break;
            case 3: randomAllocation(students,halls); break;
            default: System.out.println("❌ Invalid choice"); return;
        }

        for(Map.Entry<Student, Hall> entry: allocations.entrySet()){
            saveAllocation(entry.getKey(), entry.getValue());
        }
        System.out.println("✅ Allocation done!");
    }

    private void automaticAllocation(List<Student> students,List<Hall> halls){
        int hallIndex=0, seatCount=0;
        Hall hall=halls.get(hallIndex);
        for(Student s:students){
            allocations.put(s,hall);
            seatCount++;
            if(seatCount>=hall.getCapacity()){
                hallIndex++;
                if(hallIndex<halls.size()){ hall=halls.get(hallIndex); seatCount=0; } else break;
            }
        }
    }

    private void manualAllocation(List<Student> students,List<Hall> halls){
        for(Student s:students){
            showAllHalls();
            int hallId=getIntInput("Enter Hall ID for "+s.getName()+": ");
            Hall h=hallRepo.findById(hallId);
            if(h!=null) allocations.put(s,h);
            else System.out.println("❌ Hall not found for "+s.getName());
        }
    }

    private void randomAllocation(List<Student> students,List<Hall> halls){
        Random rnd=new Random();
        for(Student s:students){
            allocations.put(s,halls.get(rnd.nextInt(halls.size())));
        }
    }

    public void showAllocatedSeats(){
        if(allocations.isEmpty()){ System.out.println("No allocations"); return; }
        System.out.printf("%-10s %-20s %-20s\n","ID","Name","Hall");
        System.out.println("-------------------------------------------");
        for(Map.Entry<Student, Hall> entry: allocations.entrySet()){
            System.out.printf("%-10d %-20s %-20s\n", entry.getKey().getId(),
                    entry.getKey().getName(), entry.getValue().getName());
        }

        System.out.println("\nTotal Students: "+studentRepo.findAll().size());
        System.out.println("Total Halls: "+hallRepo.findAll().size());
        System.out.println("Allocated Seats: "+allocations.size());
    }

    public void showAllocatedSeatsByHall(){
        showAllHalls();
        int hallId=getIntInput("Enter Hall ID: ");
        System.out.printf("%-10s %-20s\n","ID","Name");
        System.out.println("--------------------");
        for(Map.Entry<Student, Hall> entry: allocations.entrySet()){
            if(entry.getValue().getId()==hallId){
                System.out.printf("%-10d %-20s\n",entry.getKey().getId(),entry.getKey().getName());
            }
        }
    }
}