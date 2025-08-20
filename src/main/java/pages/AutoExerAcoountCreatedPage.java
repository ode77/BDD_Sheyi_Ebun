package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AutoExerHomePage {
    WebDriver driver;

    private By cookiesLocator = By.xpath("//p[contains(text(),'Consent')]");
    private By homePageVisible = By.xpath("//header[@id='header']");
    private By logo = By.xpath("//div[@class='logo pull-left']");
    private By signUpSign = By.xpath("//a[contains(text(),' Signup / Login')]");


    public AutoExerHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean homePageIsVisible() {
        return driver.findElement(homePageVisible).isDisplayed();

    }

    public boolean logoIsVisible() {
       return driver.findElement(logo).isDisplayed();

    }
    public void clickOnSignUpBtn(){
        driver.findElement(signUpSign).click();
    }
    public void clickOnCookiesBtn(){
        driver.findElement(cookiesLocator).click();
    }


}


