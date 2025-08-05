package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.*;
import java.util.Properties;

public class PropertiesDemo {

        public static WebDriver driver;
        //public static String Browser = "Chrome"; // Congif file, Excel file
        public static WebElement element;

        public static void main(String[] args) throws InterruptedException, IOException {
            Properties properties = new Properties(); //Class java.util
            //inputstram --  read
            InputStream File =new FileInputStream("C:\\Users\\Satish\\IdeaProjects\\SeleniumTestingB1Maven\\src\\main\\resources\\testdata.properties");
            properties.load(File); // Load the insputstream
            String Browser = properties.getProperty("Browser"); //retrive the data from properties file
            String url = properties.getProperty("Url");
            System.out.println(Browser);
            System.out.println(url);
            properties.setProperty("PhoneNumber","123456789");// temp
            String ph = properties.getProperty("PhoneNumber");
            System.out.println(ph);

            //outputstream - read/write
            OutputStream outputStream = new FileOutputStream("C:\\Users\\Satish\\IdeaProjects\\SeleniumTestingB1Maven\\src\\main\\resources\\testdatanew.properties");
            properties.store(outputStream,"saving property data");



            if(Browser.equals("Chrome")){
                driver = new ChromeDriver();
            } else if (Browser.equals("Edge")) {
                EdgeOptions options = new EdgeOptions();
                driver = new EdgeDriver(options);
            }else if (Browser.equals("Firefox")) {
                FirefoxOptions options = new FirefoxOptions();
                driver = new FirefoxDriver(options);
            }

            driver.get(url);
            String flipkart_title = driver.getTitle();
            System.out.println(flipkart_title);
            properties.getProperty("Url");
    }
}
