package WorkDayTesting.WorkDayTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class requestAbsenceTestCase {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\cntdtangirala\\OneDrive - Howard County Public School System\\Desktop\\chrome\\chromedriver-win64\\chromedriver.exe");
		WebDriverManager.chromedriver().driverVersion("121.0.6167.189").setup();
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://impl.workday.com/hcpss/login.flex?redirect=n");
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.manage().window().maximize();
		
		utilityWD.logintoWD(driver,"GTangirala", "Gandhi-HCPSS-2025!!");
		
		//utilityWD.requestAbsenceSteps(driver,10,20,"start proxy", "Quiana Day","monday");
		
		utilityWD.requestAbsenceSteps(driver,10,20,"start proxy", "Sara M Webster","monday");
		
		//utilityWD.requestAbsenceSteps(driver,10,20,"start proxy", "Victoria Rodriguez");
		//utilityWD.requestAbsenceSteps(driver,10,20,"start proxy", "Victoria Rodriguez","monday");
		
		
		//utilityWD.requestAbsenceStepsTwo(driver,10,2,"start proxy","Quiana Day");

	}

}
