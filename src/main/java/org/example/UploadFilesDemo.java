package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.List;

public class UploadFilesDemo {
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

        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
        driver.manage().window().maximize();

        //single file upload

       /* WebElement choosefile = driver.findElement(By.xpath("//input[@id='filesToUpload']"));
        choosefile.sendKeys("C:\\Users\\Satish\\Downloads\\Test\\Test1.txt");
        List<WebElement> filelist = driver.findElements(By.xpath("//*[@id=\"fileList\"]/li"));
        if(filelist.get(0).getText().equals("Test1.txt")){
            System.out.println("File uploaded Sucessfully");
        }else {
            System.out.println("Fail");
        }*/

        ////Multiple file upload
        WebElement choosefile = driver.findElement(By.xpath("//input[@id='filesToUpload']"));
        String file1 = "C:\\Users\\Satish\\Downloads\\Test\\Test1.txt";
        String file2 = "C:\\Users\\Satish\\Downloads\\Test\\Test2.txt";
        choosefile.sendKeys(file1+"\n"+file2);
        List<WebElement> filelist = driver.findElements(By.xpath("//*[@id=\"fileList\"]/li"));
        if(filelist.size() == 2){
            if(filelist.get(0).getText().equals("Test1.txt") && filelist.get(1).getText().equals("Test2.txt")){
                System.out.println("File uploaded Sucessfully");
            }else {
                System.out.println("Fail");
            }
        }

    }
}
