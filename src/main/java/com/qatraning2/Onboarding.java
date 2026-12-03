package com.qatraning2;

public class Onboarding {

   /*
       3 dene fieldimiz var
       username - minim 3 herf olmalidi
       email - @ isaresi olmalidir, . den sonra minimum 2 herf olmalidi
       age  - minimum 21 yas olmalidir
    */

    private  String username;
    private String email;
    private int age;

    public String getUsername() {
        return username;
    }

    public String setUsername(String username) {
        if(username == null || username.isEmpty()) {
            return "Invalid username";
        }
        if(username.length() < 3) {
            return "minimum 3 characters are required";
        }
        this.username = username;
        return "Valid username";
    }

    public String getEmail() {
        return email;
    }

    public String setEmail(String email) {
        if(email == null || email.isEmpty()) {
            return "Fill email input field";
        }
        if(email.matches("^[^@\\s]+@[^@\\s]+\\.[A-Za-z]{2,}$")) {
            this.email = email;
            return "Valid email";
        }else{
            return "Invalid email";
        }
    }

    public int getAge() {
        return age;
    }

    public String setAge(int age) {
        if(age >= 21) {
            this.age = age;
            return "Valid age";
        }
        return "Invalid age";
    }
}
