package org.example.test;


import org.example.pages.LoginPage;
import org.testng.annotations.*;
import utils.CSVDataLogin;
import utils.CSVDataProduct;

public class LoginTest extends BestTest {
    LoginPage login;




    @DataProvider(name = "loginDataFromCSV")
    public Object[][] provideLoginData() {
        return CSVDataLogin.getLoginData();
    }

    @Test(dataProvider = "loginDataFromCSV")
    public void loginform(String username, String password) {
        login = new LoginPage(driver);
        login.fieldLogin(username, password);


    }




}