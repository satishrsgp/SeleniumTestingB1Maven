package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;


public class ActionBuild {
    public static WebDriver driver;
    public static String Browser = "Chrome"; // Congif file
    public static WebElement element;

    public static void main(String[] args) throws InterruptedException {
        if(Browser.equals("Chrome")){
            driver = new ChromeDriver();
        } else if (Browser.equals("Edge")) {
            driver = new EdgeDriver();
        }else if (Browser.equals("Firefox")) {
            driver = new FirefoxDriver();
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();

        Actions actions = new Actions(driver);

        WebElement Electronics = driver.findElement(By.xpath("//span[contains(text(),'Electronics')]"));
        actions.moveToElement(Electronics).perform();
        WebElement Audio = driver.findElement(By.xpath("//a[normalize-space()='Audio']"));
        WebElement Bluetooth = driver.findElement(By.xpath("//a[normalize-space()='Bluetooth Headphones']"));
        actions.moveToElement(Audio).moveToElement(Bluetooth).click().build().perform();

        // Click
        //actions.moveToElement(laptop).click().perform();

        //click(WebElement target)
       // actions.moveToElement(laptopandDesktop).click(laptop).perform();




    }


}
