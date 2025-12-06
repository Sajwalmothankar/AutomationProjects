import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchURL {

    public static void main (String []args){

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\IdeaProject\\AutomationProject\\src\\test\\resources\\driver\\chromedriver.exe");
          WebDriver driver = new ChromeDriver();

          driver.get("https://www.youtube.com/");




    }
}
