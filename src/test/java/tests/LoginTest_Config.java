package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;

import static utils.DriverFactory.driver;

public class LoginTest_Config extends BaseTest {

    @Test
    public static void verfiyloginwithConfigfile()
    {

        LoginPage loginPage=new LoginPage(driver);
        String username =ConfigReader.getProperty("username");
        String password =ConfigReader.getProperty("password");
        loginPage.login(username,password);

        //Verify Dashboard

        DashboardPage dashboardPage=new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isdashBoardDisplayed(),"is dashboard is not displayed after login");


    }



}
