package com.teguh.demo;

public class App {

    public String getMessage() {
        return "Hello from AWS DevOps CI/CD Pipeline!";
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println(app.getMessage());
    }
}
