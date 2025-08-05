package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

import java.util.List;

public class LocatorsRelative {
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

       /* driver.get("https://www.saucedemo.com/"); //launch website
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();*/

        // Below locator
//        WebElement Passwrodele = driver.findElement(By.id("password"));
//        WebElement loginbutton = driver.findElement(RelativeLocator.with(By.tagName("input")).below(Passwrodele));
//        loginbutton.click();

        // getText(); - gets the visible text on the web element
//        String h4label = driver.findElement(RelativeLocator.with(By.tagName("h4")).below(By.id("login-button"))).getText();
//        System.out.println(h4label);
        /*List<WebElement> lostofinputelement =  driver.findElements(By.tagName("input"));
        System.out.println(lostofinputelement.size());*/


        // Above locator
        // Identify password webelement and set value for username
//        WebElement Passwrodele = driver.findElement(By.id("password"));
//        driver.findElement(RelativeLocator.with(By.tagName("input")).above(Passwrodele)).sendKeys("Testing");

        //Above and below locator to find one element
        // Scenario is to find Password filed which can not be unique identified
        //find user name webelement
        // find login button webelement
        //above login button and below username filed is my password field

        // driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.id("login-button")).below(By.id("user-name"))).sendKeys("Testing");

        // toLeftOf
        // find explicit submit button
        driver.get("https://www.selenium.dev/selenium/web/click_tests/html5_submit_buttons.html"); //launch website
        driver.manage().window().maximize();
        //WebElement Explicitsubmitbtn = driver.findElement(By.id("internal_explicit_submit"));
        // find enter your name text filed
        //driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(Explicitsubmitbtn)).sendKeys("Satish");

        // find explicit submit button
        // find the name "Enter your name:" - print this visible text
        //WebElement Explicitsubmitbtn = driver.findElement(By.id("internal_explicit_submit"));
        //String getlabel = driver.findElement(RelativeLocator.with(By.tagName("label")).toLeftOf(Explicitsubmitbtn)).getText();
        //System.out.println(getlabel);

        // Find Enter your name: text filed
//        WebElement txtfiled = driver.findElement(By.xpath("//input[@id='name']"));
//        txtfiled.sendKeys("testing");
//        String getlabel = driver.findElement(RelativeLocator.with(By.tagName("label")).toLeftOf(txtfiled)).getText();
//        //String getlabel = driver.findElement(RelativeLocator.with(By.tagName("label")).toLeftOf(txtfiled)).getText();
//        System.out.println(getlabel);

        //toRightOf
        // find explicit submit button
        // get the text of implicit submit
//        WebElement Explicitsubmitbtn = driver.findElement(By.id("internal_explicit_submit"));
//        String btntxt = driver.findElement(RelativeLocator.with(By.tagName("button")).toRightOf(Explicitsubmitbtn)).getText();
//        driver.findElement(RelativeLocator.with(By.tagName("button")).toRightOf(Explicitsubmitbtn)).click();
//        System.out.println(btntxt);

        //near
        WebElement txtfiled = driver.findElement(By.xpath("//input[@id='name']"));
        txtfiled.sendKeys("testing");
        String getlabel = driver.findElement(RelativeLocator.with(By.tagName("label")).near(txtfiled,20)).getText();
        System.out.println(getlabel);










    }
}
