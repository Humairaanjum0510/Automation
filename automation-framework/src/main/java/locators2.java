
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators2
{
    public static void main( String[] args )
    {

        WebDriver driver = new  ChromeDriver();
        driver.get("https://naveenautomationlabs.com/opencart/");
        driver.manage().window().maximize();
        //Locators
        //6)Xpath - address of the element in the HTML DOM structure

        //two types of xpath

        //1)Absolute Xpath- starts with single slash(/)
        // it starts from the root element
        //   use only tags and not attributes
        //Syntax of absolute xpath- /html/body/div/header/div/div/div[2]/div

        //2)Relative Xpath- starts with double slash(//)
        //it can start from anywhere in the DOM structure
        // it uses both tags and attributes
        //Syntax of relative xpath- //tagname[@attribute='value'] or //*[@attribute='value']

        //Xpath with single attribute
        driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("Tshirts");

        //Xpath with multiple attributes
        driver.findElement(By.xpath("//input[@placeholder='Search'][@name='search']")).sendKeys("Tshirts");

        //xpath with 'and' 'or' operator
        driver.findElement(By.xpath("//input[@placeholder='Search' and @name='search']")).sendKeys("Tshirts");
        driver.findElement(By.xpath("//input[@placeholder='Search' or @name='search']")).sendKeys("Tshirts");

        //xpath with innertext -text()
        driver.findElement(By.xpath("//a[text()='Tablets']")).click();

        //xpath with contains() method
        driver.findElement(By.xpath("//a[contains(text(),'Tablets')]")).click();
        driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]")).sendKeys("Tshirts");

        //xpath with starts-with() method
        driver.findElement(By.xpath("//input[starts-with(@placeholder,'Sea')]")).sendKeys("Tshirts");

        //handling dynamic elements with xpath
        //*[id='start'or id='end']
        //*[contains(@id,'st')]
        //*[starts-with(@id,'st')]
        //*[contains(text(),'st')]


        //chained xpath
        //Syntax- //parenttag[@attribute='value']//childtag[@attribute='value']
        //div[@id='logo']/a/img
        driver.findElement(By.xpath("//div[@id='search']//input[@name='search']")).sendKeys("Tshirts");



        //Xpath axes

        //Locating a parent element
        //eg=//input[@id='search']/parent::div

        //Locating a child element
        //eg=//div[@id='search']/child::input
        driver.findElement(By.xpath("//div[@id='search']/child::input")).click();

        //Locating a grand children
        //form-div-input
        //from input to form =ancestor
        //from form to input = descendant

        //Locating ancestor
        //eg=//input[@id='search']/ancestor::form  ===will select form element
        //Locating descendant
        //eg=//form[@id='search']/descendant::input     ===will select input element





    }}