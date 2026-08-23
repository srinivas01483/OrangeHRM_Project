package tests;

import org.testng.annotations.Test;
import utils.ConfigReader;

public class ConfigReaderTest {

    @Test
    public void readConfig() {

        ConfigReader.loadProperties();

        String url =
                ConfigReader.getProperty("url");

        String username =
                ConfigReader.getProperty("username");
        String password =ConfigReader.getProperty("password");

        String browser =
                ConfigReader.getProperty("browser");

        System.out.println("URL: " + url);
        System.out.println("Username: " + username);
        System.out.println("Browser: " + browser);
        System.out.println("password "+password);
    }
}