package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Map;

public class Airindia {
    public static WebDriver driver;
    public static void main(String[] args) {

        try {
            SimpleDateFormat formatter = new SimpleDateFormat("EEEE, MMMM dd, yyyy");

            // Set the specific date
            Calendar calendar = Calendar.getInstance();
            calendar.set(2025, Calendar.JANUARY, 14); // Month is 0-based in Calendar

            // Format the date
            String fromDate = formatter.format(calendar.getTime());


            calendar = Calendar.getInstance();
            calendar.set(2025, Calendar.JANUARY, 26); // Month is 0-based in Calendar

            // Format the date
            String toDate = formatter.format(calendar.getTime());

            // Print the result
            System.out.println(fromDate);
            System.out.println(toDate);


            ChromeOptions options = new ChromeOptions();
            options.addArguments("disable-geolocation");
            options.setExperimentalOption("prefs", Map.of("profile.default_content_setting_values.geolocation", 2 ));
            driver = new ChromeDriver(options);
            driver.get("https://www.airindia.com/");
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

            JavascriptExecutor js = (JavascriptExecutor) driver;

            // Cookie accept all
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@class = 'onetrust-banner-options']//*[text() = 'Accept All']")));
            driver.findElement(By.xpath("//*[@class = 'onetrust-banner-options']//*[text() = 'Accept All']")).click();

            // Selecting from location
            WebElement shadowHost = driver.findElement(By.cssSelector("ai-origin-destination"));
            SearchContext shadowRoot = shadowHost.getShadowRoot();
            shadowRoot.findElement(By.cssSelector("div > div")).click();
            shadowRoot = shadowRoot.findElement(By.cssSelector("div ai-autocomplete")).getShadowRoot();

            WebElement finalShadowHost = driver.findElement(By.cssSelector("ai-origin-destination")).getShadowRoot().findElement(By.cssSelector("div:nth-child(1) ai-autocomplete"));
            wait.until(driver -> js.executeScript("return arguments[0].shadowRoot.querySelector('div > input')", finalShadowHost));
            shadowRoot.findElement(By.cssSelector("div > input")).sendKeys("Bengaluru");
            wait.until(driver -> js.executeScript("return arguments[0].shadowRoot.querySelector('ai-airport-list-element')", finalShadowHost));
            shadowRoot.findElement(By.cssSelector("ai-airport-list-element")).click();


            // Selecting To location
            shadowHost = driver.findElement(By.cssSelector("ai-origin-destination"));
            shadowRoot = shadowHost.getShadowRoot();
            shadowRoot.findElement(By.cssSelector("div:nth-child(3)")).click();
            shadowRoot = shadowRoot.findElement(By.cssSelector("div:nth-child(3) ai-autocomplete")).getShadowRoot();

            WebElement finalShadowHost1 = driver.findElement(By.cssSelector("ai-origin-destination")).getShadowRoot().findElement(By.cssSelector("div:nth-child(3) ai-autocomplete"));
            wait.until(driver -> js.executeScript("return arguments[0].shadowRoot.querySelector('div > input')", finalShadowHost1));
            shadowRoot.findElement(By.cssSelector("div > input")).sendKeys("Mumbai");
            wait.until(driver -> js.executeScript("return arguments[0].shadowRoot.querySelector('ai-airport-list-element')", finalShadowHost1));
            shadowRoot.findElement(By.cssSelector("ai-airport-list-element")).click();


            // Selecting Depart and Return
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='dpFromDate']")));
            driver.findElement(By.xpath("//*[@id='dpFromDate']")).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@aria-label='" + fromDate + "']//div")));
            driver.findElement(By.xpath("//*[@aria-label='" + fromDate + "']//div")).click();
            driver.findElement(By.xpath("//*[@aria-label='" + toDate + "']//div")).click();
            driver.findElement(By.xpath("//*[@class='return-fair-confirm-btn']")).click();


            // Selecting adult and children
            shadowHost = driver.findElement(By.cssSelector("ai-dropdown"));
            shadowRoot = shadowHost.getShadowRoot();
            shadowRoot.findElement(By.cssSelector("div > div")).click();
            driver.findElement(By.xpath("//*[text() = 'Adult']/../..//ai-button[2]")).click();
            driver.findElement(By.xpath("//*[text() = 'Children']/../..//ai-button[2]")).click();

            // Selecting class
            shadowHost = driver.findElement(By.cssSelector(".ai-class-selection > ai-dropdown"));
            shadowRoot = shadowHost.getShadowRoot();
            shadowRoot.findElement(By.cssSelector("div > div")).click();
            shadowHost = driver.findElement(By.cssSelector(".ai-class-selection > ai-dropdown"));
            shadowRoot = shadowHost.getShadowRoot();
            shadowRoot.findElement(By.cssSelector("div ul li:nth-child(2)")).click();


           /* //Payby Selection
            shadowHost = driver.findElement(By.cssSelector(".ai-pay-by-selection > ai-dropdown"));
            shadowRoot = shadowHost.getShadowRoot();
            shadowRoot.findElement(By.cssSelector("div > div")).click();
            shadowHost = driver.findElement(By.cssSelector(".ai-pay-by-selection > ai-dropdown"));
            shadowRoot = shadowHost.getShadowRoot();
            shadowRoot.findElement(By.cssSelector("div ul li:nth-child(2)")).click();*/


            //concession Selection
          /*  shadowHost = driver.findElement(By.cssSelector(".ai-concession-selection > ai-dropdown"));
            shadowRoot = shadowHost.getShadowRoot();
            shadowRoot.findElement(By.cssSelector("div > div")).click();
            shadowHost = driver.findElement(By.cssSelector(".ai-concession-selection > ai-dropdown"));
            shadowRoot = shadowHost.getShadowRoot();
            shadowRoot.findElement(By.cssSelector("div ul li:nth-child(2)")).click();*/

            Thread.sleep(10000);

            driver.findElement(By.xpath("//*[text() = 'Search']")).click();

            Thread.sleep(10000);

            driver.quit();


        } catch (
                Exception e) {
            e.printStackTrace();
            driver.quit();
        }
    }
}
