package SeleniumConcepts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsConcepts {

    public static void main (String []args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\IdeaProject\\AutomationProject\\src\\test\\resources\\driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.get("https://jqueryui.com/demos/");

          WebElement draggable =driver.findElement(By.xpath("(//*[contains(text(), 'Draggable')])[2]"));

          draggable.click();

          driver.switchTo().frame(0);

          WebElement draggableBox = driver.findElement(By.xpath("//div[@id='draggable']"));

        // Step 2: Locate the draggable box
        WebElement box = driver.findElement(By.id("draggable"));

          Actions actions = new Actions(driver);

        actions.dragAndDropBy(draggableBox, 150, 120).perform();
        actions.contextClick(draggableBox).build().perform();
        actions.clickAndHold().perform();
        actions.doubleClick().perform();
        actions.dragAndDrop(draggableBox,box).perform();
        actions.release();
        actions.moveToElement(draggableBox);

          Thread.sleep(5);




    }
    }
