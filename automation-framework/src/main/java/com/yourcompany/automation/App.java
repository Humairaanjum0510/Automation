package com.yourcompany.automation;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
/* Test Case-
1)Launch the browser
2)Open URL-https://demo.opencart.com/
3)Validate the title of the page
4)Close the browser

*/
public class App
{
    public static void main( String[] args )
    {
        //Step 1-Launch the browser
       WebDriver driver = new  ChromeDriver();

        //Step 2-Open URL-https://demo.opencart.com/
        driver.get("https://demo.opencart.com/");

        //Step 3-Validate the title of the page
        String act_title=driver.getTitle();
       if(act_title.equals("Your Store")) {
         System.out.println("Test Passed");
                 }
       else {
        System.out.println("Test Failed");
     }

        //Step 4-Close the browser
        driver.quit();
    }
}
}
