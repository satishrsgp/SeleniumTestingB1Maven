package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

import java.util.List;


public class LoginPage {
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

        driver.get("https://www.selenium.dev/documentation/"); //launch website
        driver.manage().window().maximize();

        //1.id - unique
        //element = driver.findElement(By.id("user-name"));
        //element.sendKeys("standard_user");

        // 2. name -unique
        //driver.findElement(By.name("password")).sendKeys("secret_sauce");

        //3.Class nme - not unique

        //driver.findElement(By.className("input_error")).sendKeys("Testing");

        //4.Xpath
        // //tagname[@attribute="value"]
        // /html/body/div/div/div[2]/div[1]/div/div/div/forms//form/div[1]/input - Absoulute xpath --username
        // /html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input -- password
        // //input[@id="user-name"] - relative xpath
        //*[@id="user-name"]
        //driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("Testing");

        //5.CSS selector
        // driver.findElement(By.cssSelector("#user-name")).sendKeys("Testing");

        //6. link text

        //driver.findElement(By.linkText("Overview")).click();


        //7. partial link text

        //driver.findElement(By.partialLinkText("W3C WebDriver")).click();


        //8. tag name
        List<WebElement> lostoflink =  driver.findElements(By.tagName("a"));
        System.out.println(lostoflink.size());
        for (WebElement e: lostoflink){
            String linktext = e.getText();
            System.out.println(linktext);
        }



       // driver.findElement(By.name("login-button")).click();
        //driver.close();



//        WebElement Passelement= driver.findElement(By.id("password"));
//        By usernamelocator =  (RelativeLocator.with(By.tagName("input")).above(Passelement));

    }
}
