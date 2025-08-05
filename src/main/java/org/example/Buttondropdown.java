package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;
import java.util.List;

public class Buttondropdown {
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
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://formy-project.herokuapp.com/dropdown");
        driver.manage().window().maximize();

        driver.findElement(By.id("dropdownMenuButton")).click();
        Thread.sleep(2000);
        //select some option
        //driver.findElement(By.xpath("//div[@class='dropdown-menu show']//a[@class='dropdown-item'][normalize-space()='Buttons']")).click();

        //driver.findElement(By.xpath("//div[@class='dropdown-menu show']//a[@class='dropdown-item'][text()='Checkbox']")).click();


        //Getoptions
        List<WebElement> optionList=driver.findElements(By.xpath("//div[@class='dropdown-menu show']//a"));
        System.out.println("List of webElements: "+optionList.size());

        for(WebElement ele: optionList){

            System.out.println(ele.getText());
            /*if(ele.getText().equals("Radio Button")){
                ele.click();
                break;
            }*/
        }


    }
}
