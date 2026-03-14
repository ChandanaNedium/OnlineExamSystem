package task4;
import java.util.Scanner;

public class OnlineExamSystem {

    static String username = "student";
    static String password = "1234";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ONLINE EXAM SYSTEM =====");

        // LOGIN
        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if(user.equals(username) && pass.equals(password)) {

            while(true) {

                System.out.println("\n1. Update Profile/Password");
                System.out.println("2. Start Exam");
                System.out.println("3. Logout");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch(choice) {

                    case 1:
                        System.out.print("Enter new password: ");
                        password = sc.nextLine();
                        System.out.println("Password Updated Successfully!");
                        break;

                    case 2:
                        startExam(sc);
                        break;

                    case 3:
                        System.out.println("Session Closed. Logged Out Successfully!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice");
                }
            }

        } else {
            System.out.println("Invalid Login Credentials!");
        }

        sc.close();
    }

    // EXAM METHOD
    public static void startExam(Scanner sc) {

        int score = 0;

        System.out.println("\nExam Started!");
        System.out.println("You have 30 seconds to complete the exam.\n");

        long startTime = System.currentTimeMillis();

        // Question 1
        System.out.println("1. Java is a ?");
        System.out.println("1. Programming Language");
        System.out.println("2. Operating System");
        System.out.println("3. Database");

        int ans1 = sc.nextInt();
        if(ans1 == 1) score++;

        // Question 2
        System.out.println("\n2. Which company developed Java?");
        System.out.println("1. Microsoft");
        System.out.println("2. Sun Microsystems");
        System.out.println("3. Apple");

        int ans2 = sc.nextInt();
        if(ans2 == 2) score++;

        // Question 3
        System.out.println("\n3. Java is ?");
        System.out.println("1. Platform Dependent");
        System.out.println("2. Platform Independent");

        int ans3 = sc.nextInt();
        if(ans3 == 2) score++;

        long endTime = System.currentTimeMillis();
        long timeTaken = (endTime - startTime) / 1000;

        if(timeTaken > 30) {
            System.out.println("\nTime Over! Exam Auto Submitted.");
        }

        System.out.println("\nExam Finished!");
        System.out.println("Your Score: " + score + "/3");
        System.out.println("Time Taken: " + timeTaken + " seconds");
    }
}
