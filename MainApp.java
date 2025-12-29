import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Register");
            System.out.println("2.Login");
            System.out.println("3.Exit");
            System.out.print("Choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    Register.registerUser();
                    break;
                case 2:
                    Login.loginUser();
                    break;
                case 3:
                    System.exit(0);
            }
        }
    }
}
