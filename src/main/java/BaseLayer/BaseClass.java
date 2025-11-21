package BaseLayer;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import UtilityLayer.PropertyReader;

public class BaseClass {

	protected static WebDriver driver;

	public static void initilization() throws IOException {
		try {
			String browsername = PropertyReader.getProperty("BROWSER_NAME");

			if (browsername.equalsIgnoreCase("Chrome")) {
				driver = new ChromeDriver();
			} else if (browsername.equalsIgnoreCase("incognito")) {
				ChromeOptions opt = new ChromeOptions();
				opt.addArguments("--incognito");
				driver = new ChromeDriver(opt);
			} else {
				System.out.println("Please enter valid browsername");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().deleteAllCookies();
		
		String url=PropertyReader.getProperty("URL");
		driver.get(url);

	}
	
	public static void initilization(String browsername)
	{
		if(browsername.equalsIgnoreCase("Chrome"))
		{
			driver=new ChromeDriver();
		}
	}
}
