package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class JavaScripExecutorScroll {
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


        driver.get("https://testautomationpractice.blogspot.com/"); //launch website
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        //ElementinterceptedException
        JavascriptExecutor js = (JavascriptExecutor) driver;

        //scroll by some pixel
        /*js.executeScript("window.scrollBy(0,250)","");
        System.out.println(js.executeScript("return window.pageYOffset;"));*/

        //scroll by some visible element
        /*Thread.sleep(2000);
        WebElement fullName = driver.findElement(By.xpath("//input[@id='field1']"));
        js.executeScript("arguments[0].scrollIntoView()",fullName);
        System.out.println(js.executeScript("return window.pageYOffset;"));
*/

        // Scoll to end of page
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset;"));

        //scrol to first point
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset;"));



















    }
}
