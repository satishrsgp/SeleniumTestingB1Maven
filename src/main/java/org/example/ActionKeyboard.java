package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class ActionKeyboard {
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
        driver.get("https://text-compare.com/");
        driver.manage().window().maximize();
        Actions actions = new Actions(driver);
        WebElement source = driver.findElement(By.id("inputText1"));
        source.click();
        actions.sendKeys("Testing").perform();
        //source.sendKeys("Testing");
        Thread.sleep(2000);
        WebElement destination  = driver.findElement(By.id("inputText2"));

        actions.keyDown(source, Keys.CONTROL).sendKeys("a").sendKeys("c").keyUp(Keys.CONTROL).build().perform(); // copy
        Thread.sleep(2000);
        actions.keyDown(destination,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).build().perform();//Paste
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@class='compareButtonText']")).click();

    }
}
