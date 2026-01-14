package core;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {

	public static void captureScreenshot(WebDriver driver,String scenarioName) throws IOException
	{
		//filename-> date time scenario name
		//return null;
		LocalDateTime dt = LocalDateTime.now();
		String formatedDate = dt.format(DateTimeFormatter.ofPattern("dd mm yyyy HH_mm_ss"));
		
		
		TakesScreenshot t = (TakesScreenshot)driver;
		
		File source=t.getScreenshotAs(OutputType.FILE);
		scenarioName = scenarioName.replaceAll("[^a-zA-Z0-9]", "_");
		String screenshotname =formatedDate + scenarioName;
		
		File dest = new File("test-output/Screenshot/"+screenshotname +".png");
		FileHandler.copy(source, dest);
	}
}
