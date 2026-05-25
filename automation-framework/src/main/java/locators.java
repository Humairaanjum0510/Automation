
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators
{
    public static void main( String[] args )
    {

        WebDriver driver = new  ChromeDriver();
        driver.get("https://naveenautomationlabs.com/opencart/");
        driver.manage().window().maximize();
        //Locators
        //1)name
        driver.findElement(By.name("search")).sendKeys("Mac");

        //2)id
        boolean logoDisplayStatus=driver.findElement(By.id("logo")).isDisplayed();
        System.out.println("Logo Display Status: "+logoDisplayStatus);

        //3)partialLinkText
             //driver.findElement(By.linkText("Tablets")).click();
        //  driver.findElement(By.partialLinkText("Tab")).click();

        //4)class,tagname=to locate group of elements
       List <WebElement> headerLinks =driver.findElements(By.className("list-inline-item"));
         System.out.println("Total header links: "+headerLinks.size());

        //5)tagname
        List <WebElement> allLinks=driver.findElements(By.tagName("a"));
        System.out.println("Total links: "+allLinks.size());

        List<WebElement> allImages=driver.findElements(By.tagName("img"));
        System.out.println("Total images: "+allImages.size());



        //findElement vs findElements
        //findElement-returns single webelement, if element is not found it throws NoSuchElementException
        //findElements-returns list of webelement, if element is not found it returns empty list

        driver.quit();
         }
}
