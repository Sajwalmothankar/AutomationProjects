import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class CalenderEvent {

    public static void main (String []args){

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\IdeaProject\\AutomationProject\\src\\test\\resources\\driver\\chromedriver.exe");
          WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://jqueryui.com/datepicker/");

        driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));

        WebElement dateInput = driver.findElement(By.id("datepicker"));
        dateInput.click();

        String targetMonth = "August";
        String targetYear = "2025";
        String targetDay = "15";

        // Locate month-year title
        WebElement monthYear = driver.findElement(By.className("ui-datepicker-title"));

        // Loop until we reach the desired month and year
        while (true) {
            String displayedText = monthYear.getText(); // Example: "November 2024"

            String[] parts = displayedText.split(" ");
            String displayedMonth = parts[0];
            String displayedYear = parts[1];

            if (displayedMonth.equalsIgnoreCase(targetMonth) && displayedYear.equals(targetYear)) {
                break;
            }

            int currentYear = Integer.parseInt(displayedYear);
            int desiredYear = Integer.parseInt(targetYear);

            if (currentYear > desiredYear ||
                    (currentYear == desiredYear && monthIndex(displayedMonth) > monthIndex(targetMonth))) {
                // Need to go backward
                driver.findElement(By.cssSelector(".ui-datepicker-prev")).click();
            } else {
                // Need to go forward
                driver.findElement(By.cssSelector(".ui-datepicker-next")).click();
            }

            monthYear = driver.findElement(By.className("ui-datepicker-title")); // Refresh element
        }

        // Select the target day
        driver.findElement(By.xpath("//a[text()='" + targetDay + "']")).click();

        // Get selected date text
        String selectedDate = dateInput.getAttribute("value");
        System.out.println("✅ Selected Date: " + selectedDate);

        driver.quit();
    }

    public static int monthIndex(String month) {
        switch (month.toLowerCase()) {
            case "january": return 1;
            case "february": return 2;
            case "march": return 3;
            case "april": return 4;
            case "may": return 5;
            case "june": return 6;
            case "july": return 7;
            case "august": return 8;
            case "september": return 9;
            case "october": return 10;
            case "november": return 11;
            case "december": return 12;
            default: return 0;
        }
    }



}
