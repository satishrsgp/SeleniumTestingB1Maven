package org.example;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Frames {

        public static WebDriver driver;
        public static String Browser = "Firefox"; // Congif file
        public static WebElement element;
        public static void main(String[] args) throws InterruptedException {
            if(Browser.equals("Chrome")){
                driver = new ChromeDriver();
            } else if (Browser.equals("Edge")) {
                driver = new EdgeDriver();
            }else if (Browser.equals("Firefox")) {
                driver = new FirefoxDriver();
            }


            //1.Get - Launch the browsers
            driver.get("https://the-internet.herokuapp.com/javascript_alerts");

            // frame by index
            //driver.switchTo().frame(0);

            // frame by id or name;
            //driver.switchTo().frame("iframeWithAlert");

          /*  //frame by web element
            WebElement frame = driver.find
            Element(By.xpath("//iframe[@src='iframeWithAlert.html']"));
            driver.switchTo().frame(frame);*/

            driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button")).click();


            //Alerts

            // Get text ()

          /*  Alert popup= driver.switchTo().alert();
            String str= popup.getText();
            System.out.println(str);

            if(str.equals("framed cheese")){
                System.out.println("Pass");
            }
            else {
                System.out.println("Fail");
            }*/

            //accept()
           /* Alert popup= driver.switchTo().alert();
            Thread.sleep(2000);
            popup.accept(); //ok*/


            //Dismiss()
           /* Alert popup1= driver.switchTo().alert();
            Thread.sleep(2000);
            popup1.dismiss();*/

            //sendkeys() - Pending

            Alert popup1= driver.switchTo().alert();
            popup1.sendKeys("ABC Company");

            //accept()
            Alert popup= driver.switchTo().alert();
            Thread.sleep(2000);
            popup.accept(); //ok








    }
}
