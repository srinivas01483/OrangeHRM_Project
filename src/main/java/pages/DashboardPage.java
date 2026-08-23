package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {

    WebDriver driver;

    By dashboard=By.xpath("//a[@href='/symfony/web/index.php/dashboard']");  //find locator

    public DashboardPage(WebDriver driver)//constructor
    {
        this.driver=driver;
    }


    public boolean isdashBoardDisplayed()
    {

       return  driver.findElement(dashboard).isDisplayed();
    }


}
