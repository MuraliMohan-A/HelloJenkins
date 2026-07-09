package com.mtica.devops;

public class App {

    public int add(int a, int b) {
        return a + b;
    }


    public String welcome() {
        return "Welcome to Jenkins Continuous Integration";
    }

    public static void main(String[] args) {

        App obj = new App();

        System.out.println(obj.welcome());

        System.out.println("Addition = " + obj.add(25,35));

    }
}

