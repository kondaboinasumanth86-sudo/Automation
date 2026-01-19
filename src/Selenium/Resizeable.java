package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Resizeable {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://jqueryui.com/resizable/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// Switch to the iframe that contains the resizable element
        driver.switchTo().frame(driver.findElement(By.xpath("//*[@id=\"content\"]/iframe")));
		
		WebElement resizeable = driver.findElement(By.xpath("//*[@id=\"resizable\"]/div[3]"));
		Actions actions = new Actions(driver);
		actions.dragAndDropBy(resizeable, -40, -40).perform();
	}

}
