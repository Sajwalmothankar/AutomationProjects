package SeleniumConcepts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectConcepts {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\IdeaProject\\AutomationProject\\src\\test\\resources\\driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://omayo.blogspot.com/");

        WebElement dropDown = driver.findElement(By.xpath("//select[@id='drop1']"));

        Select select = new Select(dropDown);

        select.selectByValue("jkl");

        Thread.sleep(3);

        select.selectByIndex(1);

        Thread.sleep(3);

        select.selectByVisibleText("doc 4");





    }
}
