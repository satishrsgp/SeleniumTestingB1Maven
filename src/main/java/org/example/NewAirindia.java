package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NewAirindia {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.airindia.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        // Cookie accept all
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@class = 'onetrust-banner-options']//*[text() = 'Accept All']")));
        driver.findElement(By.xpath("//*[@class = 'onetrust-banner-options']//*[text() = 'Accept All']")).click();


        JavascriptExecutor jexe = (JavascriptExecutor)driver;
        WebElement srcelement = (WebElement)jexe.executeScript("return document.querySelector(\"#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-origin-dest-search.valid-input > ai-origin-destination\").shadowRoot.querySelector(\"#originAutoComplete\").shadowRoot.querySelector(\"div > div > div.ai-input-wrap > input\")");
        WebElement destelement =(WebElement) jexe.executeScript("return document.querySelector(\"#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-origin-dest-search.valid-input > ai-origin-destination\").shadowRoot.querySelector(\"#destinationAutoComplete\").shadowRoot.querySelector(\"div > div > div.ai-input-wrap > input\")");
        WebElement passangerelement =(WebElement) jexe.executeScript("return document.querySelector(\"#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-search-trip > div > div.ai-search-categories > div.ai-pax-selection > ai-passenger-selection-dropdown > div > ai-dropdown\").shadowRoot.querySelector(\"div > div.ai-dropdown-button.ai-border-dropdown.ai-filled-border > div > label\")");
        String js="arguments[0].setAttribute('value','Bengaluru')";
        jexe.executeScript(js,srcelement);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        String js1="arguments[0].setAttribute('value','Bengaluru')";
        ((JavascriptExecutor)driver).executeScript(js1,destelement);
        ((JavascriptExecutor)driver).executeScript("arguments[0].click()",passangerelement);
        WebElement Adultpluselement =(WebElement) jexe.executeScript("return document.querySelector(\"#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-search-trip > div > div.ai-search-categories > div.ai-pax-selection > ai-passenger-selection-dropdown > div > ai-dropdown > ai-dropdown-options > ai-pax-selector > slot-fb > div > ul > li:nth-child(1) > div.pax-button-container.sc-ai-pax-selector > ai-button:nth-child(3) > button\")");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click()",Adultpluselement);
        WebElement classelement =(WebElement) jexe.executeScript("return document.querySelector(\"#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-search-trip > div > div.ai-search-categories > div.ai-class-selection > ai-dropdown\").shadowRoot.querySelector(\"div > ul\")");
        //((JavascriptExecutor)driver).executeScript("arguments[0].click()",classelement);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
        WebElement Preminumclasselement =(WebElement) jexe.executeScript("return document.querySelector(\"#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-search-trip > div > div.ai-search-categories > div.ai-class-selection > ai-dropdown\").shadowRoot.querySelector(\"div > ul>:nth-child(2)\")");
        ((JavascriptExecutor)driver).executeScript("arguments[0].click()",Preminumclasselement);
        // Selecting class
        WebElement shadowHost = driver.findElement(By.cssSelector(".ai-class-selection > ai-dropdown"));
        SearchContext shadowRoot = shadowHost.getShadowRoot();
        shadowRoot.findElement(By.cssSelector("div > div")).click();
        shadowHost = driver.findElement(By.cssSelector(".ai-class-selection > ai-dropdown"));
        shadowRoot = shadowHost.getShadowRoot();
        shadowRoot.findElement(By.cssSelector("div ul li:nth-child(2)")).click();


    }
}
