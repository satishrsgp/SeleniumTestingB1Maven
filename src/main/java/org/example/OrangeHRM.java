package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class OrangeHRM {
    public static WebDriver driver;
    public static String Browser = "Chrome"; // Congif file
    public static WebElement element;
    public static void main(String[] args) {
        if(Browser.equals("Chrome")){
            driver = new ChromeDriver();
        } else if (Browser.equals("Edge")) {
            driver = new EdgeDriver();
        }else if (Browser.equals("Firefox")) {
            driver = new FirefoxDriver();
        }

        driver.get("https://opensource-demo.orangehrmlive.com"); //launch website
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));

        // AND operator

        driver.findElement(By.xpath("//input[@class='oxd-input' AND @name='username']")).sendKeys("Admin");
    }
}
