package testscript;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class FileUpload extends Base{
	@Test
	public void fileUploadUsingSendkeys() {
		System.out.println("file upload");
		driver.navigate().to("https://the-internet.herokuapp.com/upload");
		WebElement choosefile=driver.findElement(By.xpath("//input[@id='file-upload' and @name='file']"));
		choosefile.sendKeys("C:\\Users\\Shabna\\OneDrive\\Desktop\\WebElement.txt");
		WebElement upload=driver.findElement(By.xpath("//input[@id='file-submit']"));
		upload.click();
		
	}
	@Test
	public void fileUploadUsingRobotClass() throws AWTException {
		driver.navigate().to("https://www.ilovepdf.com/pdf_to_word");
		WebElement elmt=driver.findElement(By.xpath("//span[text()='Select PDF file']"));
		elmt.click();
		StringSelection stringselection=new StringSelection("C:\\Users\\Shabna\\Downloads\\SandraVarghese.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringselection, null); //these 3 methods is used to copy inside the clipboard
		Robot robot=new Robot();
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);//VK_CONTROL is the constant inside the class KeyEvent.VK->virtual key
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		
		
		
	}

}
