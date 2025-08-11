package tests;



import org.testng.annotations.Test;
import pages.AccountPage;
import pages.CustomerLoginPage;
import pages.LoginPage;
import sharedData.SharedData;

public class WithdrawalTest extends SharedData {
    @Test
    public void testWithdrawalFunctionality() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickCustomerLogin();

        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        customerLoginPage.selectCustomer("Albus Dumbledore");
        customerLoginPage.clickLogin();

        AccountPage accountPage = new AccountPage(driver);
        accountPage.selectAccount("1010");

        accountPage.clickDepositTab();
        accountPage.enterAmount("200");
        accountPage.clickSubmit();

        accountPage.clickWithdrawTab();
        accountPage.enterAmount("50");
        accountPage.clickSubmit();
    }
}