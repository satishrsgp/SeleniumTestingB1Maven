package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;


public class Selectdropdwon {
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

        driver.get("https://formy-project.herokuapp.com/form");
        driver.manage().window().maximize();


        WebElement Webelementdropdowm =driver.findElement(By.id("select-menu"));
        Select option = new Select(Webelementdropdowm);
        Thread.sleep(2000);
        //7.getFirstSelectedOption()

        System.out.println(option.getFirstSelectedOption().getText());

        //1.selectByIndex //5-9
        option.selectByIndex(3);

        //2. selectByValue // 2-4
        Thread.sleep(2000);
        option.selectByValue("2");

        //3.selectByVisibleText
        Thread.sleep(2000);
        option.selectByVisibleText("10+");

        //4.selectByContainsVisibleText -- pending
        Thread.sleep(2000);
        option.selectByContainsVisibleText("2");

        //5. getOptions() -- list of options that are under select tag

       List<WebElement> optionList=option.getOptions();

        System.out.println("No of options in dropdown : "+optionList.size());

      /*  for(int i=0;i<=optionList.size()-1;i++){
            System.out.println(optionList.get(i).getText());
        }*/

        for(WebElement ele:optionList){
            System.out.println(ele.getText());
        }

        //6. isMultiple() - Is it a single select dropdown or is it multi select dropdown
        // isMultiple() - --True ---multi select dropdown
        //isMultiple() - false -- single select dropdown

        System.out.println("ismultiple :"+option.isMultiple());

        //7.getFirstSelectedOption() - it returns the selected option from the dorpdown

        System.out.println(option.getFirstSelectedOption().getText());

        //8. getAllSelectedOptions() - list of selected options in the dropdown

        List<WebElement> listofselectop = option.getAllSelectedOptions();
        System.out.println("List of selected options: "+listofselectop.size());

        System.out.println("selected options :"+listofselectop.get(0).getText());















    }
}
