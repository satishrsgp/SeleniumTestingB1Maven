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

public class ActionSelectable {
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
        driver.get("https://jqueryui.com/selectable/");
        driver.manage().window().maximize();
        Actions actions = new Actions(driver);
        driver.switchTo().frame(driver.findElement(By.xpath("//*[@id=\"content\"]/iframe")));
        WebElement item1 = driver.findElement(By.xpath("//li[text()='Item 1']"));
        WebElement item2 = driver.findElement(By.xpath("//li[text()='Item 2']"));
        WebElement item3 = driver.findElement(By.xpath("//li[text()='Item 3']"));
        WebElement item4 = driver.findElement(By.xpath("//li[text()='Item 4']"));
        actions.keyDown(Keys.CONTROL).click(item1).click(item2).click(item3).click(item4).keyUp(Keys.CONTROL).build().perform();


    }
}
