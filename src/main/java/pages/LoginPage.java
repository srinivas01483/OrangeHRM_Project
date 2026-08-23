package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {


    //find locators
    WebDriver driver;
    By username=By.id("txtUsername");
    By password=By.id("txtPassword");
    By loginBtn =By.id("btnLogin");

    public LoginPage(WebDriver driver) // craeting constructot
    {

        this.driver=driver;
    }

    public void enterUsername(String user) //eneter username method
    {
        driver.findElement(username).sendKeys(user);

    }

    public void enterUserpassword(String pwd)
    {
        driver.findElement(password).sendKeys(pwd);

    }

    public void clickLoginButton()
    {
        driver.findElement(loginBtn).click();

    }

public void login(String user,String pass) // combine all the methods
{
    enterUsername(user);
    enterUserpassword(pass);
    clickLoginButton();

}

}
