package org.example;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class JavaScripExecutorDemo {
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


        driver.get("https://www.saucedemo.com/"); //launch website
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        WebElement Username = driver.findElement(By.id("user-name"));

        //ElementinterceptedException
        JavascriptExecutor js = (JavascriptExecutor) driver;

        //Sendkey - alternative
        Thread.sleep(2000);
        //String script = "arguments[0].setAttribute('value','standard_user')";
        String script = "return document.getElementById('user-name').Value ='username'";
        //Username.setAttribute('value','standard_user')
        js.executeScript("document.getElementById('user-name').Value ='username'");

        Thread.sleep(2000);
        WebElement password = driver.findElement(By.id("password"));
        js.executeScript("arguments[0].setAttribute('value','secret_sauce')",password);

        //Click - alternative
        Thread.sleep(2000);
        WebElement login = driver.findElement(By.id("login-button"));
        js.executeScript("arguments[0].click()",login);

















    }
}
