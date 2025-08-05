package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class JavaScriptExecutortitle {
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


        driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_alert"); //launch website
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        System.out.println(js.executeScript("return document.title"));

        //click
        driver.switchTo().frame("iframeResult");
        js.executeScript("myFunction()");
        Thread.sleep(2000);
        driver.switchTo().alert().accept();

        //highlight the element
        WebElement tryit = driver.findElement(By.xpath("/html/body/button"));
        js.executeScript("arguments[0].style.border='5px solid red'",tryit);

    }
}
