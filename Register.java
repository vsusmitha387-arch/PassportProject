import java.util.Scanner;

public class Register {
    public static void registerUser() {

        Scanner sc = new Scanner(System.in);
        PassportDAO dao = new PassportDAO();

        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        if (dao.register(u, p))
            System.out.println(" User Registered Successfully");
        else
            System.out.println(" Registration Failed");
    }
}

