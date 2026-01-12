package a2;

import a2.db.User;
import a2.db.UserDAO;

import java.util.Scanner;

public class MainDB {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserDAO dao = new UserDAO();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(sc.nextLine());

        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }

        dao.insertUser(new User(name, email, age));

        System.out.println("\n--- All users from DB ---");
        for (String u : dao.getAllUsers()) {
            System.out.println(u);
        }
    }
}
