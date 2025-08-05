package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;
import java.util.List;

public class csslocators {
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

        /*driver.get("https://formy-project.herokuapp.com/form"); //launch website
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();*/

        //ID
        //driver.findElement(By.cssSelector("input#first-name")).sendKeys("Testing");

      /*  //Class
        List<WebElement> clssele  = driver.findElements(By.cssSelector("input.form-control"));
        System.out.println(clssele.size());*/

        //Atributes

        //driver.findElement(By.cssSelector("input[placeholder='Enter last name']")).sendKeys("TestingABC");

        //Prefix (^)

       // driver.findElement(By.cssSelector("input[placeholder^='Enter first']")).sendKeys("ABC");

        //Suffix ($)
        //driver.findElement(By.cssSelector("input[placeholder$='first name']")).sendKeys("ABC");

        //sub-string(*)
        //driver.findElement(By.cssSelector("input[placeholder*='last']")).sendKeys("ABC");

        //child (>)
        /// div[class='col-sm-8 col-sm-offset-2']>input[id='last-name']

        //Sub child

        //div[class='form-group'] input[id='last-name']

        // sibling (+)
       /* driver.findElement(By.cssSelector("option[value='0']+option")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));*/
        ////Pseudo-classes(:)
        //First child
        /*driver.findElement(By.cssSelector("select.form-control>:first-child")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));*/
        //last child
       /* driver.findElement(By.cssSelector("select.form-control>:last-child")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));*/
        //nth-child()
  /*      driver.findElement(By.cssSelector("select.form-control>:nth-child(4)")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));*/
        //nth-last-child()
        /*driver.findElement(By.cssSelector("select.form-control>:nth-last-child(4)")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));*/

        driver.get("https://www.selenium.dev/selenium/web/click_tests/html5_submit_buttons.html"); //launch website
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        //Pseudo-elements (:)

        //first-of-type --It need to have tagname as its input

        /*String text = driver.findElement(By.cssSelector("form#form1>button:first-of-type")).getText();
        System.out.println(text);*/

        //last-of-type --It need to have tagname as its input

      /*  String text = driver.findElement(By.cssSelector("form#form1>button:last-of-type")).getText();
        System.out.println(text);
*/
        //nth-of-type --It need to have tagname as its input

        String text = driver.findElement(By.cssSelector("form#form1>button:nth-of-type(2)")).getText();
        System.out.println(text);


        }

}
