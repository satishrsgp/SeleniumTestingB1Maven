package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class OperatorsXpath {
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

        driver.get("https://www.saucedemo.com/"); //launch website
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();


        //And operator
        //driver.findElement(By.xpath("//input[@class='input_error form_input' and @type='text']")).sendKeys("Testing");

        //OR operator
        //input[@placeholder='Password' or @type='password']

        //input[@class='input_error form_input' and (@placeholder='Password' or @type='text')] --2 elements
            // @class='input_error form_input' - 2
            //(@placeholder='Password' or @type='text') - 2 elements


        //input[@placeholder='Password' and (@class='input_error form_input' or @type='text')] -
            //@placeholder='Password' - 1 element - True
            //input[(@class='input_error form_input' or @type='text')] 2 elements - true
            // match element


        //input[@class ='someclass' and (@placeholder = 'user' or start-with(@id,'user')] - 1 element

        //driver.findElement(By.xpath("//input[@placeholder='Password' or @type='password']")).sendKeys("testing");

        // find an webelements using class as "input class" and type = text
        //class='inputclass' - 10
        //type ='text' - 2
        //input[@class='inputclass' or type ='text'] - 12

        // Not operator
        driver.findElement(By.xpath("//input[@class='input_error form_input' and not(@name='user-name')]")).sendKeys("12346");
    }
}
