package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;
import utils.DriverFactory;

public class BaseTest {

    @BeforeMethod
    public void setUp()
    {

        ConfigReader.loadProperties();//loads the values into the Properties object.
        DriverFactory.initDriver();
       //DriverFactory.getDriver().get("http://orangehrm.qedgetech.com");
DriverFactory.getDriver().get(ConfigReader.getProperty("url"));// url retrived throgh config reader file


    }

    @AfterMethod
    public void tearDown()
    {

        DriverFactory.quitDriver();
    }
}
