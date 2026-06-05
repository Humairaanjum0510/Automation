
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//Methods
//1)get methods
//2)conditionals methods
//3)broswer methods
//4)navigation methods
//5)waiting methods


//1)get methods
// - we can access these methods through webdriver instance

//get(url) - opens the url on the browser
//getTitle() - returns title of the page
//getCurrentUrl() - retuns URL of the page
//getPageSource()- returns source code of the page
//getWindowHandle() - returns ID of the single Browser window
//getWindowHandles() - retuns ID's of the multiple browser windows

public class methods
{
    public static void main( String[] args )
    {
        WebDriver driver = new  ChromeDriver();
        driver.get("https://naveenautomationlabs.com/opencart/");
        driver.manage().window().maximize();

        //getTitle() - returns title of the page
        String title=driver.getTitle();
        System.out.println("Title of the page: "+title);

        //getCurrentUrl() - retuns URL of the page
        String url=driver.getCurrentUrl();
        System.out.println("URL of the page: "+url);

        //getPageSource()- returns source code of the page
        String pageSource=driver.getPageSource();
        System.out.println("Page Source: "+pageSource);

        //getWindowHandle() - returns ID of the single Browser window
        String windowHandle=driver.getWindowHandle();
        System.out.println("Window Handle: "+windowHandle);

        //getWindowHandles() - retuns ID's of the multiple browser windows
       driver.findElement(By.linkText("Tablets")).click();
       Set<String> windowHandles=driver.getWindowHandles();
       System.out.println("Window Handles: "+windowHandles);


        //conditionals methods
        //-access these methods through webelement instance
        //-returns boolean value- true or false

        //isEnabled()- returns true if element is enabled on the page
        boolean searchBoxEnableStatus=driver.findElement(By.name("search")).isEnabled();
        System.out.println("Search Box Enable Status: "+searchBoxEnableStatus);
        //isDisplayed()- returns true if element is displayed on the page
        boolean logoDisplayStatus=driver.findElement(By.id("logo")).isDisplayed();
        System.out.println("Logo Display Status: "+logoDisplayStatus);
        //isSelected()- returns true if element is selected on the page
        boolean newsletterCheckboxStatus=driver.findElement(By.name("newsletter")).isSelected();
        System.out.println("Newsletter Checkbox Status: "+newsletterCheckboxStatus);






        driver.quit();
    }
}
