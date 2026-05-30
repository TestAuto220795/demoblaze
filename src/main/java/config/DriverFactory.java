package config;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class DriverFactory {

    private static ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    public static void initDriver() {

        switch (Config.BROWSER.toLowerCase()) {

        case "chrome":

            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");

            driver.set(new ChromeDriver(options));
            break;

        case "firefox":

            WebDriverManager.firefoxdriver().setup();

            driver.set(new FirefoxDriver());
            driver.get().manage().window().maximize();

            break;

        default:

            System.out.println(
                    "Invalid Browser: "
                    + Config.BROWSER
                    + " Launching Chrome");

            WebDriverManager.chromedriver().setup();

            driver.set(new ChromeDriver());

            driver.get().manage().window().maximize();
        }

        driver.get().manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));
    }

    public static WebDriver getDriver() {

        if (driver.get() == null) {
            initDriver();
        }

        return driver.get();
    }

    public static void quitDriver() {

        if (driver.get() != null) {

            driver.get().quit();
            driver.remove();
        }
    }
}