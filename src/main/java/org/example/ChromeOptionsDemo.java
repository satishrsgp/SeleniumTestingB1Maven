package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class ChromeOptionsDemo {
    public static WebDriver driver;
    public static String Browser = "Chrome"; // Congif file, Excel file
    public static WebElement element;

    public static void main(String[] args) throws InterruptedException {
        if(Browser.equals("Chrome")){
            ChromeOptions options = new ChromeOptions();
            // Headless - means launching the application without opening the browser
            //options.addArguments("--headless=new");

            // Jenkins - CI/CD tool
            options.setAcceptInsecureCerts(true);
            String name = options.getBrowserName();
            System.out.println(name);
            String version = "134.0.6998.3";
            options.setBrowserVersion(version);
            // Advantage
            //1) Multi tasking is possible with headless
            //2) Much faster
            // Disadvantage
            //Difficult for New joinee to understand your existing workflows
            driver = new ChromeDriver(options);
        } else if (Browser.equals("Edge")) {
            EdgeOptions options = new EdgeOptions();
            driver = new EdgeDriver(options);
        }else if (Browser.equals("Firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            driver = new FirefoxDriver(options);
        }

        driver.get("https://www.flipkart.com/");
        String flipkart_title = driver.getTitle();
        System.out.println(flipkart_title);
        //driver.quit();

    }
}
