package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.List;

public class Checkboxclass {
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

        driver.get("https://formy-project.herokuapp.com/checkbox");
        driver.manage().window().maximize();
        List<WebElement> CheckboxList = driver.findElements(By.xpath("//div[@class='container']//input"));

        // This will check all checkboxes are selected or not --- it false
        for(WebElement ele :CheckboxList){
            System.out.println("Checkbox "+ele.getDomAttribute("value")+ "is selected :"+ele.isSelected());
        }

        // I am selecting all the checkboxes
        for(WebElement ele :CheckboxList){
            Thread.sleep(2000);
            ele.click();
        }

        // This will check all checkboxes are selected or not --- it true
        for(WebElement ele :CheckboxList){
            System.out.println("Checkbox "+ele.getDomAttribute("value")+ "is selected :"+ele.isSelected());
        }

        // I am selecting all the checkboxes - unselect
        for(WebElement ele :CheckboxList){
            Thread.sleep(2000);
            ele.click();
        }

        // This will check all checkboxes are selected or not --- it false
        for(WebElement ele :CheckboxList){
            System.out.println("Checkbox "+ele.getDomAttribute("value")+ "is selected :"+ele.isSelected());
        }

    }
}
