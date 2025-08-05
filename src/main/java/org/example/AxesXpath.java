package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.List;

public class AxesXpath {
    public static WebDriver driver;
    public static String Browser = "Chrome"; // Congif file
    public static WebElement element;
    public static void main(String[] args) {
        if(Browser.equals("Chrome")){
            driver = new ChromeDriver();
        } else if (Browser.equals("Edge")) {
            driver = new EdgeDriver();
        }else if (Browser.equals("Firefox")) {
            driver = new FirefoxDriver();
        }

        driver.get("https://formy-project.herokuapp.com/form"); //launch website
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        //Self
       /* List<WebElement> webele = driver.findElements(By.xpath("//input[@value='checkbox-1']/self::input"));
        System.out.println(webele.size());
        for(WebElement e: webele){
            System.out.println(e.getAttribute("id"));
        }*/

        // Child
         /*List<WebElement> webele = driver.findElements(By.xpath("//div[@class='form-group']/child::div"));
        System.out.println(webele.size());
        for(WebElement e: webele){
            System.out.println(e.getAttribute("class"));
        }*/

        // Parent
       /* List<WebElement> webele = driver.findElements(By.xpath("//input[@id='checkbox-1']/parent::*"));
        System.out.println(webele.size());
        for(WebElement e: webele){
            System.out.println(e.getAttribute("class"));
        }*/

        //ancestor

        ////input[@id='first-name']/ancestor::*

        /*List<WebElement> webele = driver.findElements(By.xpath("//input[@id='first-name']/ancestor::*"));
        System.out.println(webele.size());
        for(WebElement e: webele){
            System.out.println(e.getAttribute("class"));
        }*/

        //ancestor-or-self

       /* List<WebElement> webele = driver.findElements(By.xpath("//input[@id='first-name']/ancestor-or-self::*"));
        System.out.println(webele.size());
        for(WebElement e: webele){
            System.out.println(e.getAttribute("class"));
        }*/

        //descendant

        /*List<WebElement> webele = driver.findElements(By.xpath("//div[@class='form-group']/descendant::input"));
        System.out.println(webele.size());
        for(WebElement e: webele){
            System.out.println(e.getAttribute("class"));
        }*/

        //descendant-or-self

        List<WebElement> webele = driver.findElements(By.xpath("//div[@class='form-group']/descendant-or-self::div"));
        System.out.println(webele.size());
        for(WebElement e: webele){
            System.out.println(e.getAttribute("class"));
        }

    }
}
