package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CustomerLoginPage {
    private WebDriver driver;

    @FindBy(id = "userSelect")
    private WebElement userSelectDropdown;

    @FindBy(xpath = "//button[contains(text(),'Login')]")
    private WebElement loginBtn;

    public CustomerLoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectCustomer(String customerName) {
        Select select = new Select(userSelectDropdown);
        select.selectByVisibleText(customerName);
    }

    public void clickLogin() {
        loginBtn.click();
    }
}