package Day3;

import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter gender: ");
        char gender = sc.next().charAt(0);
        System.out.print("Enter cgpa");
        float cgpa = sc.nextFloat();
        System.out.print("Enter phone number: ");
        int phonenumber = sc.nextInt();  

          System.out.println("\nStudent ");
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Gender : " + gender);
        System.out.println("CGPA   : " + cgpa);
        System.out.println("Phonenumber : "+phonenumber);
       

    }
}
