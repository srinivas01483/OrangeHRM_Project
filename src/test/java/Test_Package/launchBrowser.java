package Test_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class launchBrowser {

    public static void main (String[] args)
    {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       // driver.get("http://www.facebook.com");
        driver.navigate().to("http://www.facebook.com");
        /*
        driver.navigate().refresh();
        driver.navigate().back();
        driver.navigate().forward();
*/
        String url =driver.getCurrentUrl();
        String title=driver.getTitle();
        System.out.println(url+ ""+title);


       // System.out.println(url);


    }
}
