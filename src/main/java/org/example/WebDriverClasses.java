package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;
import java.util.List;

public class WebDriverClasses {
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


        //1.Get
        driver.get("https://formy-project.herokuapp.com/form");

        /*//2. findelement
        WebElement element = driver.findElement(By.id("first-name"));
        element.sendKeys("Testing");

        //3. FindElements
        List<WebElement> elementList= driver.findElements(By.xpath("//input"));
        for(WebElement e: elementList){
            System.out.println(e.getDomAttribute("id"));
        }

        //4. GetcurrentURL

        System.out.println(driver.getCurrentUrl());

        //5.getPageSource

        System.out.println(driver.getPageSource());

        //6. Gettitle
        System.out.println(driver.getTitle());*/

        /*//7. Manage()
        driver.manage().window().maximize();
        driver.manage().window().minimize();*/

        //8.Navigate
        driver.navigate().to("https://www.saucedemo.com/");
        Thread.sleep(10000);
        driver.navigate().back();

        //9. Quit
        driver.quit();



    }

}
