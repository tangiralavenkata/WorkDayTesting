package WorkDayTesting.WorkDayTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class workDayTimeTracking {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\cntdtangirala\\OneDrive - Howard County Public School System\\Desktop\\chrome\\chromedriver-win64\\chromedriver.exe");
		WebDriverManager.chromedriver().driverVersion("121.0.6167.189").setup();
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://impl.workday.com/wday/authgwy/hcpss_preview/login.htmld?redirect=n");
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.manage().window().maximize();
		
		utilityWD.logintoWD(driver,"GTangirala", "TestPassword@1234");
		utilityWD.navigateWDThree(driver,10,2,"E57867");
	}

}
