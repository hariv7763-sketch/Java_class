package Day2;

import java.util.*;

public class main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter CGPA: ");
        float cgpa = sc.nextFloat();

        System.out.print("Enter Gender: ");
        char gender = sc.next().charAt(0);

        System.out.println("\nStudent Details");
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("CGPA   : " + cgpa);
        System.out.println("Gender : " + gender);

        sc.close();
    }
}