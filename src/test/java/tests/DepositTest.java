package tests;

//import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountPage;
import pages.CustomerLoginPage;
import pages.LoginPage;
import sharedData.SharedData;

public class DepositTest extends SharedData {
    @Test
    public void testDepositFunctionality() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickCustomerLogin();

        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        customerLoginPage.selectCustomer("Harry Potter");
        customerLoginPage.clickLogin();

        AccountPage accountPage = new AccountPage(driver);
        accountPage.selectAccount("1004");

        int initialBalance = accountPage.getBalance();


        accountPage.clickDepositTab();
        accountPage.enterAmount("100");
        accountPage.clickSubmit();


        Assert.assertEquals(accountPage.getTransactionMessage(), "Deposit Successful");


        int updatedBalance = accountPage.getBalance();
        Assert.assertEquals(updatedBalance, initialBalance + 100);
    }
}