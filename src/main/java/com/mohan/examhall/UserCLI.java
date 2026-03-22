package com.mohan.examhall;

public class UserCLI {

    public static void start(AllocationService service) {
        if (!login(service)) {
            System.out.println("❌ Login failed. Returning to main menu.");
            return;
        }

        while (true) {
            System.out.println("\n--- User ---");
            System.out.println("1. Show All Students");
            System.out.println("2. Search Student");
            System.out.println("3. Show All Halls");
            System.out.println("4. Search Hall");
            System.out.println("5. Show Allocated Seats");
            System.out.println("6. Show Allocated Seats by Hall");
            System.out.println("7. Logout / Back to Main Menu");

            int choice = service.getIntInput("Enter choice: ");

            switch (choice) {
                case 1: service.showAllStudents(); break;
                case 2: service.searchStudent(); break;
                case 3: service.showAllHalls(); break;
                case 4: service.searchHall(); break;
                case 5: service.showAllocatedSeats(); break;
                case 6: service.showAllocatedSeatsByHall(); break;
                case 7: 
                    System.out.println("Logging out..."); 
                    return;
                default: System.out.println("❌ Invalid choice");
            }
        }
    }

    private static boolean login(AllocationService service) {
        System.out.println("\n--- User Login ---");
        String username = service.getStringInput("Enter Username: ");
        String password = service.getStringInput("Enter Password: ");

        // For MVP purposes, accept any non-empty username/password or a hardcoded one.
        // In a real application, this should check the database.
        if (username.equals("user") && password.equals("password")) {
            System.out.println("✅ Login successful! Welcome, " + username + ".");
            return true;
        } else {
            System.out.println("❌ Invalid credentials. Hint: use user/password");
            return false;
        }
    }
}
