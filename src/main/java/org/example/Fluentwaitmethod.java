package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Fluentwaitmethod {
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

        Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(5))
                .ignoring(NoSuchElementException.class)
                .ignoring(ElementNotInteractableException.class)
                .withMessage("Disabled element");

        driver.get("https://formy-project.herokuapp.com/enabled");
        driver.manage().window().maximize();

        //WebElement Disabledele = wait.until(ExpectedConditions.elementToBeClickable(By.id("disabledInput")));
        //Disabledele.click();
       if(wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("disabledInput1"))))
       {
           System.out.println("Element is not visible");
       }
       else {
           System.out.println("Element is visible");
       }


    }
}
