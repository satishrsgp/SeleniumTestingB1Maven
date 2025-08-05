package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class ToLaunchBrowser {
    public static WebDriver driver;
    public static String Browser ="Chrome";

    public static void main(String[] args) {
        if(Browser.equals("Chrome"))
        {
            driver = new ChromeDriver();
        }
        else if(Browser.equals("Edge"))
        {
            driver = new EdgeDriver();
        }
        driver.get("https://demoqa.com/text-box");
        driver.manage().window().maximize();
        driver.findElement(By.id("userName")).sendKeys("Bhavya");
        driver.findElement(By.id("userEmail")).sendKeys("Bhavya@gamil.com");
        driver.findElement(By.id("currentAddress")).sendKeys("Bangalore");
        driver.findElement(By.id("permanentAddress")).sendKeys("HSR Layout");
        //to perform Scroll on application using Selenium
        JavascriptExecutor js = (JavascriptExecutor) driver;
        //Locating element by link text and store in variable "Element"
        WebElement Element = driver.findElement(By.id("submit"));

        // Scrolling down the page till the element is found
        js.executeScript("arguments[0].scrollIntoView();", Element);
        driver.findElement(By.id("submit")).click();
    }
}
