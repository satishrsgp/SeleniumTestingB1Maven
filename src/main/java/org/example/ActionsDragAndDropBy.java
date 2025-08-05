package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class ActionsDragAndDropBy {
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
        driver.get("https://jqueryui.com/draggable/");
        driver.manage().window().maximize();
        Actions actions = new Actions(driver);
        driver.switchTo().frame(driver.findElement(By.xpath("//*[@id=\"content\"]/iframe")));
        WebElement source = driver.findElement(By.id("draggable"));
        actions.dragAndDropBy(source,170,120).perform();

    }
}
