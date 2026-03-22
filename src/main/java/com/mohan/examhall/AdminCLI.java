package com.mohan.examhall;

public class AdminCLI {

    public static void start(AllocationService service) {
        if (!login(service)) {
            System.out.println("❌ Login failed. Returning to main menu.");
            return;
        }

        while (true) {
            System.out.println("\n--- Admin ---");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Show All Students");
            System.out.println("5. Search Student");
            System.out.println("6. Add Hall");
            System.out.println("7. Edit Hall");
            System.out.println("8. Delete Hall");
            System.out.println("9. Show All Halls");
            System.out.println("10. Search Hall");
            System.out.println("11. Allocate Seats");
            System.out.println("12. Show Allocated Seats");
            System.out.println("13. Show Allocated Seats by Hall");
            System.out.println("14. Back to Main Menu");

            int choice = service.getIntInput("Enter choice: ");

            switch (choice) {
                case 1: service.addStudent(); break;
                case 2: service.editStudent(); break;
                case 3: service.deleteStudent(); break;
                case 4: service.showAllStudents(); break;
                case 5: service.searchStudent(); break;
                case 6: service.addHall(); break;
                case 7: service.editHall(); break;
                case 8: service.deleteHall(); break;
                case 9: service.showAllHalls(); break;
                case 10: service.searchHall(); break;
                case 11: service.allocateSeats(); break;
                case 12: service.showAllocatedSeats(); break;
                case 13: service.showAllocatedSeatsByHall(); break;
                case 14: 
                    System.out.println("Returning to Main Menu..."); 
                    return;
                default: System.out.println("❌ Invalid choice");
            }
        }
    }

    private static boolean login(AllocationService service) {
        System.out.println("\n--- Admin Login ---");
        String username = service.getStringInput("Enter Username: ");
        String password = service.getStringInput("Enter Password: ");

        if (username.equals("admin") && password.equals("admin123")) {
            System.out.println("✅ Login successful! Welcome, Admin.");
            return true;
        } else {
            System.out.println("❌ Invalid credentials. Hint: use admin/admin123");
            return false;
        }
    }
}
