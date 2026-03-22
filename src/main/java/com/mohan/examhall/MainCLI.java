package com.mohan.examhall;

public class MainCLI {
    public static void main(String[] args){
        AllocationService service = new AllocationService();

        while(true){
            System.out.println("\n--- Exam Hall CLI (JDBC) ---");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");

            int choice = service.getIntInput("Enter choice: ");

            switch(choice){
                case 1: AdminCLI.start(service); break;
                case 2: UserCLI.start(service); break;
                case 3: System.out.println("Exiting..."); System.exit(0);
                default: System.out.println("❌ Invalid choice");
            }
        }
    }
}