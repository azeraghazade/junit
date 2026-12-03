package com.qatraning2;

public class LoginService {
    public String login(String username, String password) {
        if(username == null || username.isEmpty()) {
            return "Invalid username";
        }
        if(password == null || password.isEmpty()) {
            return "Invalid password";
        }
        if(username.equals("Admin") && password.equals("Admin123")) {
            return "Success login";
        }
        return "Invalid username or password";
    }

    public boolean checkEmail(String email) {
       return email!=null && email.matches("^[^@\\s]{3,}@[^@\\s]+\\.[a-zA-Z]{2,}$");
    }

}
