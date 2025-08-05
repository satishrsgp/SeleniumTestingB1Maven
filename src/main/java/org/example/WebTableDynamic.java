package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WebTableDynamic {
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
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(5));

        //login to the website

        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        WebElement Admin_element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='oxd-main-menu-item']/span[text()='Admin']")));
        Admin_element.click();

        //find the row count
        List<WebElement> row_elements = driver.findElements(By.xpath("//div[@class='oxd-table-card']/div[contains(@class,'oxd-table-row') and @role='row']"));
        System.out.println("Number of rows: "+row_elements.size());

       /* // find all the values in the table
        for(int r=0;r<=row_elements.size()-1;r++){ //row for loop
            WebElement row = row_elements.get(r); //  would give entire row
            List<WebElement> column_elements =row.findElements(By.xpath(".//div[contains(@class,'oxd-table-cell') and @role='cell']"));
            int column_count = column_elements.size();
            //System.out.println("Row number: "+r+" Column number: "+column_count);
            for(int c=1;c<=column_count-1;c++){ //column loop
                System.out.print(column_elements.get(c).getText()+"\t"+"|");
            }
            System.out.println();
        }*/

        /*// Click on 2nd row edit button
        for(int r=0;r<=row_elements.size()-1;r++){ //row for loop
            WebElement row = row_elements.get(r); //  would give entire row
            WebElement Edit_elements =row.findElement(By.xpath(".//div[contains(@class,'oxd-table-cell') and @role='cell']//i[@class='oxd-icon bi-pencil-fill']"));
                if(r==1){
                Edit_elements.click();
                break;
            }
        }*/

        // Click on 2nd row delete button
        for(int r=0;r<=row_elements.size()-1;r++){ //row for loop
            WebElement row = row_elements.get(r); //  would give entire row
            WebElement Edit_elements =row.findElement(By.xpath(".//div[contains(@class,'oxd-table-cell') and @role='cell']//i[@class='oxd-icon bi-trash']"));
            if(r==1){
                Edit_elements.click();
                break;
            }
        }





    }
}
