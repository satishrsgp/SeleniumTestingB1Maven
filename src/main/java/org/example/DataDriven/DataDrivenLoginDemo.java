package org.example.DataDriven;

import org.apache.poi.xssf.extractor.XSSFExportToXml;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.IOException;
import java.time.Duration;

public class DataDrivenLoginDemo {
    public static WebDriver driver;
    public static String Browser = "Chrome"; // Congif file
    public static WebElement element;

    public static void main(String[] args) throws InterruptedException, IOException {

        String xlfile = "TestData/LoginTestData.xlsx";
        String XlSheet = "Sheet1";

        // Row count
        int row_count = ExcelUtilities.getRowCount(xlfile,XlSheet);

        for(int r=1;r<=row_count;r++){

            //I want to fetch the test data from XL file

            String username = ExcelUtilities.getCellData(xlfile,XlSheet,r,0); // username from xl file
            String password = ExcelUtilities.getCellData(xlfile,XlSheet,r,1); //password from excel file

            // Script to launch the browser
            // find objects
            // Set test data
            //Verify the status - login is success/fail
            if(Browser.equals("Chrome")){
                driver = new ChromeDriver();
            } else if (Browser.equals("Edge")) {
                driver = new EdgeDriver();
            }else if (Browser.equals("Firefox")) {
                driver = new FirefoxDriver();
            }
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();
            WebElement usernameEle = driver.findElement(By.id("user-name"));
            WebElement PasswordEle = driver.findElement(By.id("password"));
            WebElement loginbtn = driver.findElement(By.id("login-button"));

            usernameEle.sendKeys(username);
            Thread.sleep(2000);
            PasswordEle.sendKeys(password);
            Thread.sleep(2000);
            loginbtn.click();


            Thread.sleep(2000);
           /* try{
                if(driver.findElement(By.xpath("//div[@class='error-message-container error']")).isDisplayed()){
                    //Write Pass/Fail to the excel sheet
                    ExcelUtilities.SetCellData(xlfile,XlSheet,r,3,"Fail");
                }else{
                    //Write Pass/Fail to the excel sheet
                    ExcelUtilities.SetCellData(xlfile,XlSheet,r,3,"Pass");
                }

            }catch (Exception ex){
                //Write Pass/Fail to the excel sheet
                ExcelUtilities.SetCellData(xlfile,XlSheet,r,3,"Pass");
            }*/

            boolean isloggedin = driver.getCurrentUrl().contains("inventory.html");
            if(isloggedin){
                ExcelUtilities.SetCellData(xlfile,XlSheet,r,3,"Pass");
            }else{
                ExcelUtilities.SetCellData(xlfile,XlSheet,r,3,"Fail");
            }

            //quit the Browser
            driver.quit();

        }












    }
}
