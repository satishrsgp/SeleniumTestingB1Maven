package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocators {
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

//        driver.get("https://www.saucedemo.com/"); //launch website
//        driver.manage().window().maximize();
//        driver.findElement(By.name("password")).sendKeys("testing");

        //Below
//        WebElement passelement = driver.findElement(By.name("password"));
//        driver.findElement(RelativeLocator.with(By.tagName("input")).below(passelement)).click();


//        driver.get("https://omayo.blogspot.com/"); //launch website
//        driver.manage().window().maximize();
        //toRightOf
//        driver.findElement(By.xpath("//input[@name='q']")).sendKeys("testing");
//        WebElement leftelement = driver.findElement(By.xpath("//input[@name='q']"));
//        driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(leftelement)).click();

        //toLeftOf
//        WebElement loginbutton = driver.findElement(By.xpath("//button[normalize-space()='Login']"));
//        String buttontext = driver.findElement(RelativeLocator.with(By.tagName("button")).toLeftOf(loginbutton)).getText();
//        System.out.println(buttontext);
//        driver.quit();

        driver.get("https://www.selenium.dev/selenium/web/click_tests/html5_submit_buttons.html"); //launch website
        driver.manage().window().maximize();

        //above
//        WebElement expicitbutton = driver.findElement(By.id("external_explicit_submit"));
//        String label = driver.findElement(RelativeLocator.with(By.tagName("label")).above(expicitbutton)).getText();
//        System.out.println(label);

        //near
        WebElement expicitbutton = driver.findElement(By.id("external_explicit_submit"));
        String label = driver.findElement(RelativeLocator.with(By.tagName("label")).near(expicitbutton)).getText();
        System.out.println(label);
    }
}
