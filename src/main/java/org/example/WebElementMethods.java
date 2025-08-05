package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class WebElementMethods {
    public static WebDriver driver;
    public static String Browser = "Firefox"; // Congif file
    public static WebElement element;
    public static void main(String[] args) throws InterruptedException {
        if (Browser.equals("Chrome")) {
            driver = new ChromeDriver();
        } else if (Browser.equals("Edge")) {
            driver = new EdgeDriver();
        } else if (Browser.equals("Firefox")) {
            driver = new FirefoxDriver();
        }


        //Get - Launch the browsers
        driver.get("https://formy-project.herokuapp.com/form");


        //1. Clear()
        WebElement firstele = driver.findElement(By.xpath("//*[@id=\"first-name\"]"));
        firstele.sendKeys("Satish");
        Thread.sleep(2000);
        firstele.clear();

        //2.Click()

        WebElement Buttonele = driver.findElement(By.xpath("//a[text()='Submit']"));
        //Buttonele.click();


        //3 getAccessibleName()
        String buttonname = Buttonele.getAccessibleName();
        System.out.println("getAccessibleName of a button :"+buttonname);


        //4. getAriaRole()
        String Ariarole = Buttonele.getAriaRole();
        System.out.println("ARIA role :"+Ariarole);

        System.out.println(
                driver.findElement(By.xpath("//*[@id=\"datepicker\"]")).getAriaRole()
        );

        //5.getAttribute
         String getattribute =  Buttonele.getAttribute("role");
        System.out.println("Get Attribute value of role :"+getattribute);
        String getattribute1 =  Buttonele.getAttribute("class");
        System.out.println("Get Attribute value of class:"+getattribute1);
        String getattribute2 =  Buttonele.getAttribute("href");
        System.out.println("Get Attribute value of href:"+getattribute2);

        WebElement datepickerele = driver.findElement(By.xpath("//*[@id=\"datepicker\"]"));
        String placeholder = datepickerele.getAttribute("placeholder");
        System.out.println("Get attribute value of placeholder :" + placeholder);

        //6. getDomAttribute

       /* String getattribute3 =  Buttonele.getDomAttribute("role");
        System.out.println("getDomAttribute value of role :"+getattribute3);
        String getattribute5 =  Buttonele.getDomAttribute("class");
        System.out.println("getDomAttribute value of class:"+getattribute5);
        String getattribute4 =  Buttonele.getDomAttribute("href");
        System.out.println("getDomAttribute value of href:"+getattribute4);

        WebElement datepickerele1 = driver.findElement(By.xpath("//*[@id=\"datepicker\"]"));
        String placeholder1 = datepickerele1.getDomAttribute("placeholder");
        System.out.println("getDomAttribute value of placeholder :" + placeholder1);
*/

        //7.getDomProperty
        String getattribute3 =  Buttonele.getDomProperty("role");
        System.out.println("getDomAttribute value of role :"+getattribute3);
        String getattribute5 =  Buttonele.getDomProperty("class");
        System.out.println("getDomAttribute value of class:"+getattribute5);
        String getattribute4 =  Buttonele.getDomProperty("href");
        System.out.println("getDomAttribute value of href:"+getattribute4);

        WebElement datepickerele1 = driver.findElement(By.xpath("//*[@id=\"datepicker\"]"));
        String placeholder1 = datepickerele1.getDomProperty("placeholder");
        System.out.println("getDomAttribute value of placeholder :" + placeholder1);

        WebElement firstele1 = driver.findElement(By.xpath("//*[@id=\"first-name\"]"));
        firstele1.sendKeys("Satish");
        System.out.println(firstele1.getDomProperty("value"));
        if(firstele1.getDomProperty("value").equals("Satish")){
            System.out.println("Pass");
        }else
            System.out.println("Fail");

        //8.getCssValue

        String displaycss = Buttonele.getCssValue("display");
        System.out.println("Display CSS of button :"+displaycss);


        String verticalaligncss = Buttonele.getCssValue("vertical-align");
        System.out.println("vertical align CSS of button :"+verticalaligncss);

        //9. Getlocation

        Point buttonlocation = Buttonele.getLocation();
        System.out.println("Location of Submit button :"+buttonlocation);
        System.out.println("X Location of Submit button :"+buttonlocation.getX());
        System.out.println("Y Location of Submit button :"+buttonlocation.getY());

        //10 GetSize

        Dimension buttonDimension=  Buttonele.getSize();
        System.out.println(" Width of Submit button :"+buttonDimension.width);
        System.out.println("Height of Submit button :"+buttonDimension.height);


        //11.GetRect

        Rectangle ButtonRect = Buttonele.getRect();
        System.out.println("Width of Submit button :"+ButtonRect.getWidth());
        System.out.println("Height of Submit button :"+ButtonRect.getHeight());
        System.out.println("Location of Submit button :"+ButtonRect.getPoint());
        System.out.println("X Location of Submit button :"+ButtonRect.getX());
        System.out.println("Y Location of Submit button :"+ButtonRect.getY());
        System.out.println("Y Location of Submit button :"+ButtonRect.getDimension());

        //12.getTagName()
        String buttontag = Buttonele.getTagName();
        System.out.println("Tag name of submit button :"+buttontag);

        System.out.println("Tag name of first name :"+firstele1.getTagName());

        //13. Gettext

        String buttontext = Buttonele.getText();
        System.out.println("Text of submit button :"+buttontext);

        //14. isDisplayed

       /* boolean buttonndisplay =Buttonele.isDisplayed();
        System.out.println("Button display :"+buttonndisplay);
        if(buttonndisplay){
            Buttonele.click();
        }else{
            System.out.println("Button not displayed");
        }*/



        //14. isenabled
        boolean buttonnenabled =Buttonele.isEnabled();
        System.out.println("Button is enabled? :"+buttonnenabled);

        //15 isSelected()

        WebElement maleCheckbox = driver.findElement(By.xpath("//*[@id=\"checkbox-1\"]"));
        maleCheckbox.click();
        System.out.println("is male checkbox selected :"+maleCheckbox.isSelected());


        WebElement femaleCheckbox = driver.findElement(By.xpath("//*[@id=\"checkbox-2\"]"));
        System.out.println("is female checkbox selected :"+femaleCheckbox.isSelected());


        //16.submit
        driver.navigate().to("https://www.saucedemo.com/");
        driver.findElement(By.id("password")).submit();

























    }
}
