package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class BrokenLinkDemo {
    public static WebDriver driver;
    public static String Browser = "Chrome"; // Congif file
    public static WebElement element;

    public static void main(String[] args) throws InterruptedException, IOException {
        if(Browser.equals("Chrome")){
            driver = new ChromeDriver();
        } else if (Browser.equals("Edge")) {
            driver = new EdgeDriver();
        }else if (Browser.equals("Firefox")) {
            driver = new FirefoxDriver();
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();


        //GET operation
        // If a link returns 200 response code - working link
        // 4XX,5XX - Broken link

        List<WebElement> linkElement = driver.findElements(By.tagName("a"));
        for(WebElement e:linkElement){
            String link = e.getDomAttribute("href");
            if(link==null || link.isEmpty()){
                continue; ///next iteration
            }
            // below steps
            try{
                URL url = new URL(link);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.connect();
                if(connection.getResponseCode()>400){
                    System.out.println(link +" Broken link");
                }else{
                    System.out.println(link + " Working link");
                }
            }catch (Exception ex){

            }


        }

    }
}
