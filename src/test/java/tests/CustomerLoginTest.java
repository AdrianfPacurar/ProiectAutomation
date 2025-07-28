package tests;


import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountPage;
import pages.CustomerLoginPage;
import pages.LoginPage;
import sharedData.SharedData;

public class CustomerLoginTest extends SharedData {
    @Test
    public void testCustomerLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickCustomerLogin();

        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        customerLoginPage.selectCustomer("Hermoine Granger");
        customerLoginPage.clickLogin();

        AccountPage accountPage = new AccountPage(driver);
        Assert.assertEquals(accountPage.getCustomerName(), "Hermoine Granger");
    }
}