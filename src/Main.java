
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

        WebDriver driver = new ChromeDriver();
        driver.get("https://en-gb.facebook.com/login/");
        WebElement name= driver.findElement(By.id("email"));
        name.sendKeys("Helloo");
        WebElement pass= driver.findElement(By.id("pass"));
        pass.sendKeys("AM hereeeeeee");
        }
    }