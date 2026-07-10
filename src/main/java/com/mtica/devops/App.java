package com.mtica.devops;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println("Welcome to Jenkins Continuous Integration");
        System.out.println("====================================");

        System.out.print("Enter First Number : ");
        int a = sc.nextInt();

        System.out.print("Enter Second Number : ");
        int b = sc.nextInt();

        int result = add(a, b);

        System.out.println("------------------------------------");
        System.out.println("Addition = " + result);
        System.out.println("------------------------------------");

        sc.close();
    }

    public static int add(int a, int b) {
        return a + b;
    }
}
