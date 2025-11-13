package main.java.io.fares.controller;

import main.java.io.fares.service.LoginService;

public class LoginController {

    public void login(){
        LoginService.showLoginMessage();
    }

    public void logout(){
        LoginService.showLogoutMessage();
    }
}
