package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class JavaScriptExecutor extends Base{
	@Test
	public void javaScriptExecutorHandling() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement elmt=driver.findElement(By.xpath("//input[@id='single-input-field']"));
//		elmt.sendKeys("Hello");
//		js.executeScript("arguments[0].value='value';", webelement name);
		js.executeScript("arguments[0].value='Sandra';", elmt);
		
		WebElement butt=driver.findElement(By.xpath("//button[@id='button-one']"));
//		js.executeScript("arguments[0].click();", webelementname);
		js.executeScript("arguments[0].click();", butt);
//		butt.click();
		
		
	}
	@Test
	public void javaScriptExecutorScroll() {
		driver.navigate().to("https://www.flipkart.com/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,150)","");
		js.executeScript("window.scrollBy(0,-150)","");
//		js.executeScript("window.scrollBy(0,document.body.scrollHeight)", "");
		
	}

}
