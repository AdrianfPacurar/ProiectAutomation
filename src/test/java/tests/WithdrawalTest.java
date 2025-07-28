package tests;


import org.testng.Assert;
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


        try {
            Thread.sleep(1000); // Small delay for UI update
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        int initialBalance = accountPage.getBalance();
        accountPage.clickWithdrawTab();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        accountPage.enterAmount("50");
        accountPage.clickSubmit();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertEquals(accountPage.getTransactionMessage(), "Transaction successful",
                "Withdrawal transaction message mismatch");

        int updatedBalance = accountPage.getBalance();
        Assert.assertEquals(updatedBalance, initialBalance - 50,
                "Balance after withdrawal is incorrect");
    }
}