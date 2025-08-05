package org.example;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.File;
import java.io.IOException;
import java.util.Date;

public class Screenshotdemo {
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

        Date currentdate = new Date();
        String filename = currentdate.toString().replace(" ","-").replace(":","-");
        System.out.println(currentdate);

        driver.get("https://www.flipkart.com/"); //launch website
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;

        //1) Screenshot for a full screen

        File sourcefile = takesScreenshot.getScreenshotAs(OutputType.FILE); // Screenshot
        //C:\Users\Satish\Project
        File targetfile = new File("Screenshot\\Testing\\"+filename+".png");
        sourcefile.renameTo(targetfile); // Saves the file

        //2) Specific to web element
        WebElement flipkartlogo = driver.findElement(By.xpath("//div[@class='_3sdu8W emupdz']"));
        File sourceFlipkartfile=flipkartlogo.getScreenshotAs(OutputType.FILE);
        File targetFlipkartfile = new File("Screenshot\\Testing\\flipkart\\"+filename+".png");
        try {
            FileUtils.copyFile(sourceFlipkartfile,targetFlipkartfile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        driver.quit();





    }
}
