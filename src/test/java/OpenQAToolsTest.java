import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OpenQAToolsTest {


    WebDriver driver;

    @Test
    public void FirstTest() {
        driver = new ChromeDriver();
        driver.get("https://toolsqa.com/");

    }
}
