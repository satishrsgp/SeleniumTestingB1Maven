package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Navigation {

    public static WebDriver driver;
    public static String Browser = "Chrome"; // Congif file
    public static WebElement element;

    public static void main(String[] args) throws InterruptedException {
        if (Browser.equals("Chrome")) {
            driver = new ChromeDriver();
        } else if (Browser.equals("Edge")) {
            driver = new EdgeDriver();
        } else if (Browser.equals("Firefox")) {
            driver = new FirefoxDriver();
        }


        //1.Get - Launch the browsers
        driver.get("https://the-internet.herokuapp.com/windows"); //launching this herokuapp window
        System.out.println(driver.getCurrentUrl());

        Thread.sleep(2000);
        driver.navigate().to("https://www.saucedemo.com/"); //Navigating to saucedemo
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(2000);
        driver.navigate().back(); //https://the-internet.herokuapp.com/windows
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(2000);
        driver.navigate().forward();//https://www.saucedemo.com/
        System.out.println(driver.getCurrentUrl());
        driver.navigate().refresh(); //https://www.saucedemo.com/
        System.out.println(driver.getCurrentUrl());

    }
}

