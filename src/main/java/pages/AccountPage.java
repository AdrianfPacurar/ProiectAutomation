package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AccountPage {
    private WebDriver driver;

    @FindBy(xpath = "//div[contains(text(),'Welcome')]")
    private WebElement welcomeMessage;

    @FindBy(xpath = "//span[@class='fontBig ng-binding']")
    private WebElement customerNameLabel;

    @FindBy(id = "accountSelect")
    private WebElement accountSelectDropdown;

    @FindBy(xpath = "//div[@ng-hide='noAccount']/strong[2]")
    private WebElement balanceLabel;

    @FindBy(xpath = "//button[contains(text(),'Deposit')]")
    private WebElement depositTabBtn;

    @FindBy(xpath = "//button[contains(text(),'Withdrawl')]")
    private WebElement withdrawTabBtn;

    @FindBy(xpath = "//input[@placeholder='amount']")
    private WebElement amountInput;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submitBtn;

    @FindBy(xpath = "//span[@class='error ng-binding']")
    private WebElement transactionMessage;

    public AccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getWelcomeMessage() {
        return welcomeMessage.getText();
    }

    public String getCustomerName() {
        return customerNameLabel.getText();
    }

    public void selectAccount(String accountNumber) {
        Select select = new Select(accountSelectDropdown);
        select.selectByVisibleText(accountNumber);
    }

    public int getBalance() {
        return Integer.parseInt(balanceLabel.getText());
    }

    public void clickDepositTab() {
        depositTabBtn.click();
    }

    public void clickWithdrawTab() {
        withdrawTabBtn.click();
    }

    public void enterAmount(String amount) {
        amountInput.sendKeys(amount);
    }

    public void clickSubmit() {
        submitBtn.click();
    }

    public String getTransactionMessage() {
        return transactionMessage.getText();
    }
}