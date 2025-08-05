package org.example;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class JavaScriptExecutorZoominandOut {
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


        driver.get("https://formy-project.herokuapp.com/scroll"); //launch website
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        //ElementinterceptedException
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='50%'");
        Thread.sleep(2000);
        js.executeScript("document.body.style.zoom='70%'");
    }
}
