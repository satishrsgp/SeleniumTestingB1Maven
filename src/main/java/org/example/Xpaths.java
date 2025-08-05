package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class Xpaths {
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

        driver.get("https://formy-project.herokuapp.com/form"); //launch website
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("Satish");
        // 1. Text() method - Case sensitive
        // print first name

        String labeltext = driver.findElement(By.xpath("//label[text()='First name']")).getText();
        System.out.println(labeltext);

        // find a button by its visible name and click on it

        //driver.findElement(By.xpath("//a[text()='Submit']")).click();

        //2. Contains
        //driver.findElement(By.xpath("//a[contains(text(),'Su')]")).click();

        // Starts with
        //driver.findElement(By.xpath("//a[starts-with(text(),'Su')]")).click();

        //ends with function
        driver.findElement(By.xpath("//a[ends-with(text(),'mit')]")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));

    }
}
