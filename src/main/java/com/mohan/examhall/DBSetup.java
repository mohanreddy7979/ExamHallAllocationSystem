package com.mohan.examhall;

public class DBSetup {
    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepository();
        
        System.out.println("Inserting dummy students...");
        
        studentRepository.save(new Student(101, "Alice Smith", "Science"));
        studentRepository.save(new Student(102, "Bob Jones", "Arts"));
        studentRepository.save(new Student(103, "Charlie Brown", "Commerce"));
        studentRepository.save(new Student(104, "Diana Prince", "Science"));
        studentRepository.save(new Student(105, "Ethan Hunt", "Arts"));
        studentRepository.save(new Student(106, "Fiona Shrek", "Commerce"));
        studentRepository.save(new Student(107, "George Miller", "Science"));
        studentRepository.save(new Student(108, "Hannah Abbott", "Arts"));
        studentRepository.save(new Student(109, "Ian Malcolm", "Commerce"));
        studentRepository.save(new Student(110, "Julia Roberts", "Science"));
        
        System.out.println("✅ Inserted 10 sample students into the database.");
    }
}
