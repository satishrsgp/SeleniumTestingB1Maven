package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Autpsuggestion {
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

        driver.get("https://www.goibibo.com");

        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[@class='logSprite icClose']")).click(); //I am closing the popup

        driver.manage().window().maximize();
        driver.findElement(By.xpath("//span[@class='sc-12foipm-3 dtSKny fswWidgetLabel' and text()='From']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@class='sc-12foipm-25 fbAAhv']/input")).sendKeys("Bengaluru");
        Thread.sleep(2000);
        //driver.findElement(By.xpath("//span[contains(text(),'Bengaluru')]")).click();
        //driver.findElement(By.xpath("//div[@class='sc-12foipm-25 fbAAhv']/input")).sendKeys(Keys.ARROW_DOWN);
        driver.findElement(By.xpath("//div[@class='sc-12foipm-25 fbAAhv']/input")).sendKeys(Keys.ENTER);
    }
}
