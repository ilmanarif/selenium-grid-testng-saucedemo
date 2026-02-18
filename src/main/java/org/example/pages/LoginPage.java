package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

   WebDriver driver;

    @FindBy(id = "user-name")
    WebElement usr;
    @FindBy(id = "password")
    WebElement pwd;
    @FindBy(id = "login-button")
    WebElement btn;



    public void fieldLogin(String username, String password) {
        usr.sendKeys(username);
        pwd.sendKeys(password);
        btn.click();
    }

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }



}

