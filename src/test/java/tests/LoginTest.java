package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

import static utils.DriverFactory.driver;

public class LoginTest extends BaseTest {
@Test
    public void verifySuccessfulLogin()
    {

        LoginPage loginPage=new LoginPage(driver);

        loginPage.login("Admin","Qedge123!@#");

        DashboardPage dashboardPage=new DashboardPage(driver);

        Assert.assertTrue(dashboardPage.isdashBoardDisplayed(),"is dashboard is not displayed after login");

    }
    @Test(priority = 1)
    public void verfiyLoginwithincorrectCredentials()
    {

        LoginPage loginPage=new LoginPage(driver);

        loginPage.login("Admin","Qedge123!@#");

        DashboardPage dashboardPage=new DashboardPage(driver);

        Assert.assertTrue(dashboardPage.isdashBoardDisplayed(),"is dashboard is not displayed after login");

    }

}


