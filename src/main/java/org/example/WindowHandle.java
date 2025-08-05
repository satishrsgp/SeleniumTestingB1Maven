package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Iterator;
import java.util.Set;

public class WindowHandle {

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


        //1.Get - Launch the browsers
        driver.get("https://the-internet.herokuapp.com/windows");


        //1.getWindowHandle - get handle of this current opened window
        String mainwindow = driver.getWindowHandle();
        System.out.println("Main Window :"+mainwindow);

        //some clicks -each is launching separate windows
        driver.findElement(By.xpath("//*[@id=\"page-footer\"]/div/div/a")).click(); //Elemental Selenium
        driver.switchTo().window(mainwindow);
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"content\"]/div/a")).click(); //Click Here



        //2.getWindowHandles() --  it would return three handles
        Set<String>  windlowset = driver.getWindowHandles();
        Iterator<String> iter =   windlowset.iterator();
        String parentWindow =iter.next();
        System.out.println("Parent window :"+parentWindow); // https://the-internet.herokuapp.com/windows
        String Child1Window =iter.next();
        System.out.println(Child1Window); //Elemental Selenium
        String Child2Window =iter.next();
        System.out.println(Child2Window); //Click Here
        Thread.sleep(1000);
        driver.switchTo().window(Child1Window);
        Thread.sleep(1000);

        //*[@id="email"]
        driver.findElement(By.xpath("//*[@id='email']")).sendKeys("Testing@abc.com");

        //driver.close();
        driver.quit();






        /*for(String str:windlowset){
            driver.switchTo().window(str);
            Thread.sleep(1000);
            System.out.println(driver.getTitle());
        }*/

        //Switching back to main window
       /* driver.switchTo().window(mainwindow);*/




    }
}
