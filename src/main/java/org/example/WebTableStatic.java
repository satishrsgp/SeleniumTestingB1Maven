package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class WebTableStatic {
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
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://cosmocode.io/automation-practice-webtable/");
        driver.manage().window().maximize();


        // Number of rows in the web table

        //1st approach
        List<WebElement> row_element = driver.findElements(By.xpath("//table[@id='countries']/tbody/tr"));
        int row_count = row_element.size();
        System.out.println("Number of rows in web table: "+row_count);

        //2nd approach
       /* List<WebElement> row_element1 = driver.findElements(By.tagName("tr"));
        int row_count1 = row_element.size();
        System.out.println("Number of rows in web table: "+row_count1);*/

        //Number of columns in web table
       List<WebElement> columns_element =  driver.findElements(By.xpath("//table[@id='countries']/tbody/tr[1]/td"));
        int columns_count = columns_element.size();
        System.out.println("Number of columns on web table: "+columns_count+"testing");

        // find a value based on rows and cloumns
        //table[@id='countries']/tbody/tr[4]/td[2] - find a country - Algeria

        WebElement CountryElement = driver.findElement(By.xpath("//table[@id='countries']/tbody/tr[4]/td[2]"));
        String countryName = CountryElement.getText();
        System.out.println(countryName);


        // Print all the elements in the web table

        for(int r=1;r<=row_count;r++){ // rows
            for(int c=1;c<=columns_count;c++){ //columns
                WebElement Element = driver.findElement(By.xpath("//table[@id='countries']/tbody/tr["+r+"]/td["+c+"]"));
                String ElementValue = Element.getText();
                System.out.print(ElementValue+"|"+"\t");

            }
            System.out.println();
        }

        // Find the county which is using United States Dollar and check the visited checkbox
        Actions actions = new Actions(driver);
        for(int r=1;r<=row_count;r++){ // rows
            for(int c=1;c<=columns_count;c++){ //columns
                WebElement Element = driver.findElement(By.xpath("//table[@id='countries']/tbody/tr["+r+"]/td["+c+"]"));
                String ElementValue = Element.getText();
                if(ElementValue.equals("Afghani")){
                    //table[@id='countries']/tbody/tr[2]/td[1]/input - Checkbox xpath
                    actions.moveToElement(driver.findElement(By.xpath("//table[@id='countries']/tbody/tr["+r+"]/td[1]/input"))).perform();
                    driver.findElement(By.xpath("//table[@id='countries']/tbody/tr["+r+"]/td[1]/input")).click();
                }


            }

        }











    }
}
