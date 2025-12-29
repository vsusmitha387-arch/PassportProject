import java.util.Scanner;

public class Login {
    public static void loginUser() throws Exception {

        Scanner sc = new Scanner(System.in);
        PassportDAO dao = new PassportDAO();

        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        if (!dao.login(u, p)) {
            System.out.println(" Invalid Credentials");
            return;
        }

        while (true) {
            System.out.println("\n1.Apply Passport");
            System.out.println("2.View Passport");
            System.out.println("3.Logout");
            System.out.print("Choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nationality: ");
                    String nation = sc.nextLine();

                    if (dao.applyPassport(u, name, age, nation))
                        System.out.println(" Passport Applied Successfully");
                    else
                        System.out.println(" Already Applied");
                    break;

                case 2:
                    dao.viewPassport(u);
                    break;

                case 3:
                    return;
            }
        }
    }
}
