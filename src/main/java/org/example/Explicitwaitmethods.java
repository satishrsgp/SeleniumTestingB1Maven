package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Explicitwaitmethods {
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
       /* driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();


        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        Actions acttions = new Actions(driver);

        WebElement Electronics = driver.findElement(By.xpath("//span[@class='_1XjE3T']/span[text()='Electronics']"));
        acttions.moveToElement(Electronics).perform();
        WebElement laptopanddesktop = driver.findElement(By.xpath("//a[contains(text(),'Laptop and Desktop')]"));
        acttions.moveToElement(laptopanddesktop).perform();

        WebElement laptop = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='_3490ry' and text()='Laptops ']")));
        //WebElement laptop = driver.findElement(By.xpath("//a[@class='_3490ry' and text()='Laptops']"));
        //Thread.sleep(3000);
        laptop.click();*/


        driver.get("https://formy-project.herokuapp.com/enabled");
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement Disabledele = wait.until(ExpectedConditions.elementToBeClickable(By.id("disabledInput")));
        //WebElement Disabledele = driver.findElement(By.id("disabledInput"));

        Disabledele.click();

    }
}
