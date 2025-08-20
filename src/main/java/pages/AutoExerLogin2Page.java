package pages;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AutoExerLoginPage {
    WebDriver driver;
   private By emailLocator = By.xpath("//input[@data-qa='login-email']");
   private By passwordLocator = By.xpath("//input[@data-qa='login-password']");
   private By loginLocator = By.xpath("//button[@data-qa='login-button']");



    public AutoExerLoginPage(WebDriver driver){
        this.driver= driver;
    }
    public void setEmail(String eMl){
        driver.findElement(emailLocator).sendKeys(eMl);
    }
    public void setPassword(String pwd){
        driver.findElement(passwordLocator).sendKeys(pwd);
    }
    public void clickOnLoginBtn(){
        driver.findElement(loginLocator).click();
    }

}
