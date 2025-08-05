package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RadioButton {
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

        driver.get("https://formy-project.herokuapp.com/radiobutton");

       /* Thread.sleep(2000);
        driver.findElement(By.xpath("//span[@class='logSprite icClose']")).click(); //I am closing the popup*/

        driver.manage().window().maximize();

      /*  WebElement onwwayRadioButton = driver.findElement(By.xpath("//span[@class='sc-12foipm-70 fPPRk']"));
        System.out.println("One Way Radio Button :"+onwwayRadioButton.isSelected());
        if(!onwwayRadioButton.isSelected()){
            System.out.println("pass");
        }else {
            onwwayRadioButton.click();
        }

        WebElement roundTripRadioButton = driver.findElement(By.xpath("//span[@class='sc-12foipm-70 bWWMhV']"));
        System.out.println("Round trip Radio Button :"+roundTripRadioButton.isSelected());
        if(!onwwayRadioButton.isSelected()){
            roundTripRadioButton.click();
        }else {
            System.out.println("One Way Radio Button :"+onwwayRadioButton.isSelected());
        }
        System.out.println("One Way Radio Button :"+onwwayRadioButton.isSelected());*/


        WebElement RadioButton1 = driver.findElement(By.id("radio-button-1"));
        System.out.println("radio Button 1: " +RadioButton1.isSelected());
        WebElement RadioButton2 = driver.findElement(By.xpath("//input[@value='option2']"));
        System.out.println("radio Button 2: " +RadioButton2.isSelected());
        if (RadioButton2.isSelected()){
            System.out.println("radio Button 2: " +RadioButton2.isSelected());
        }else{
            RadioButton2.click();
            System.out.println("radio Button 2: " +RadioButton2.isSelected());
            System.out.println("radio Button 1: " +RadioButton1.isSelected());
        }
        WebElement RadioButton3 = driver.findElement(By.xpath("//input[@value='option3']"));
        System.out.println("radio Button 3: " +RadioButton3.isSelected());
        if (RadioButton3.isSelected()){
            System.out.println("radio Button 2: " +RadioButton3.isSelected());
        }else{
            RadioButton3.click();
            System.out.println("radio Button 3: " +RadioButton3.isSelected());
            System.out.println("radio Button 2: " +RadioButton2.isSelected());
            System.out.println("radio Button 1: " +RadioButton1.isSelected());
        }

    }
}
