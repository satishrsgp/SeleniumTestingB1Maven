package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class MutiSelectdropdown {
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

        driver.get("https://demoqa.com/select-menu");
        driver.manage().window().maximize();

        WebElement options = driver.findElement(By.id("cars"));
        Select selectedoptions = new Select(options);

        selectedoptions.selectByVisibleText("Volvo");
        selectedoptions.selectByValue("saab");
        selectedoptions.selectByIndex(2);
        selectedoptions.selectByContainsVisibleText("Au");

        List<WebElement> optionList=selectedoptions.getOptions();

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

        System.out.println("ismultiple :"+selectedoptions.isMultiple());

        //7.getFirstSelectedOption() - it returns the selected option from the dorpdown

        System.out.println(selectedoptions.getFirstSelectedOption().getText());

        //8. getAllSelectedOptions() - list of selected options in the dropdown

        List<WebElement> listofselectop = selectedoptions.getAllSelectedOptions();
        System.out.println("List of selected options: "+listofselectop.size());

        for(WebElement ele:listofselectop){
            System.out.println(ele.getText());
        }

        //9.deselectByVisibleText
        Thread.sleep(2000);
        selectedoptions.deselectByVisibleText("Volvo");

        //.10. deselectByValue(String value)
        Thread.sleep(2000);
        selectedoptions.deselectByValue("saab");

        //11.deselectByIndex(int index)
        Thread.sleep(2000);
        selectedoptions.deselectByIndex(2);

        //12.deSelectByContainsVisibleText(String text)
        Thread.sleep(2000);
        selectedoptions.deSelectByContainsVisibleText("Au");

        selectedoptions.selectByVisibleText("Volvo");
        selectedoptions.selectByValue("saab");
        selectedoptions.selectByIndex(2);
        selectedoptions.selectByContainsVisibleText("Au");

        //13.deselectAll()
        Thread.sleep(2000);
        selectedoptions.deselectAll();


        List<WebElement> Listofselectdropdown = driver.findElements(By.xpath("//div[@class=' css-1wy0on6']//div[@class=' css-tlfecz-indicatorContainer' and @aria-hidden='true']"));
        Listofselectdropdown.get(2).click();
        Thread.sleep(3000);
        List<WebElement> list= driver.findElements(By.xpath("//div[@class=' css-11unzgr']/div"));
        System.out.println(list.size());
        for (WebElement e: list){
            System.out.println(e.getText());
            if(e.getText().equals("Green")||e.getText().equals("Blue")){
                e.click();
            }
        }









    }
}
