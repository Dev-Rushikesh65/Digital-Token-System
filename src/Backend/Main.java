package Backend;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static TokenService service = new TokenService();

    public static void main(String[] args) {

        while (true) {
        	System.out.println("\n=================================");
        	System.out.println("        DIGITAL TOKEN SYSTEM");
        	System.out.println("=================================");
        	System.out.println("1. User Panel");
        	System.out.println("2. Admin Panel");
        	System.out.println("3. Exit");
        	System.out.println("=================================");
        	System.out.print("Enter choice: ");int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    userMenu();
                    break;

                case 2:
                    adminLogin();
                    break;

                case 3:
                    System.out.println("Exit...");
                    return;
                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }

    // USER MENU
    static void userMenu() {
        while (true) {
            System.out.println("\n1. Generate Token\n2. Show Queue\n3. Waiting Time\n4. Back");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    service.generateToken();
                    break;
                case 2:
                    service.showQueue();
                    break;
                case 3:
                	System.out.print("Enter Token ID: ");
                    int id = sc.nextInt();
                    service.estimateTimeForToken(id);
                    break;
                case 4:
                    return;
                default:
                    System.out.println("❌ Invalid choice! Please select valid option.");
            }
        }
    }

    // ADMIN LOGIN
    static void adminLogin() {
        System.out.print("Username: ");
        String user = sc.next();

        System.out.print("Password: ");
        String pass = sc.next();

        if (user.equals("admin") && pass.equals("1234")) {
            adminMenu();
        } else {
            System.out.println("Invalid credentials");
        }
    }

    // ADMIN MENU
    static void adminMenu() {
        while (true) {
            System.out.println("\n1. Call Next\n2. Cancel Token\n3. Show Queue\n4. History\n5. Back");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    service.callNextToken();
                    break;
                case 2:
                    System.out.print("Enter Token ID: ");
                    int id = sc.nextInt();
                    service.cancelToken(id);
                    break;
                case 3:
                    service.showQueue();
                    break;
                case 4:
                    service.getAllTokens();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("❌ Invalid choice! Please select valid option.");
            }
        }
    }
}