package WorkDayTesting.WorkDayTesting;

import java.io.File;
//import java.security.PublicKey;
import java.time.Duration;
import java.util.ArrayList;
//import java.util.Iterator;
import java.util.List;
//import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class utilityWD {


	public static By userNameBy = By.xpath("//input[@aria-label='Username']");
	 
	public static By passwordBy =By.xpath("//input[@type='password']");
	 
	public static By signInBy = By.xpath("//button[@data-automation-id='goButton']");
	 
	public static By popUpOne = By.xpath("//button[@data-automation-id='tour-skip-button']");
	
	public static By closePopUpBy = By.xpath("//button[@data-automation-id='closeButton']");
	
	public static By searchIconBy = By.xpath("//button[@class='wdappchrome-aam undefined']");
	
	public static By searchBy = By.xpath("//input[@data-automation-id='globalSearchInput']");
	
	public static By clickSearchResultBy = By.xpath("//span[@data-automation-id='pex-search-result-avatar']");
	
	public static By bannerBy = By.xpath("//button[@aria-label='close environment banner']");
	
	public static By actionsButtonBy = By.xpath("//button[@data-automation-id ='relatedActionsButton']");
	
	public static By timeAndAbsenceBy = By.xpath("//div[@data-automation-id='relatedActionsList']//div[contains(text(),'Time and Absence')]");
	
	public static By searchResultBy = By.xpath("//div[@data-automation-id ='pex-search-result-header']");
	
	public static By timeAndAbsenceLink  = By.xpath("//div[@data-automation-label ='Time and Absence']");	
	public static By dateOnEnterTimeBoxBy = By.xpath("//div[@data-automation-id='dateInputWrapper']");
	
	public static By okButtonBy = By.xpath("//button[@data-automation-id='wd-CommandButton_uic_okButton']");
	
	public static By dateListBy  = By.xpath("//ul[@class='WP40']//li/span");
	
	public static By dateListLoop = By.xpath("//ul[@class='WP40']//li/span[@data-automation-id='toggleButtonContent-0']");
	
	public static By dateLoopToCompareDate = By.xpath("//ul[@class='WP40']//li/span[@class='gwt-InlineLabel WJ40']");
	
	public static By dateFragmentBy  =By.xpath("//input[@data-automation-id='dateSectionDay-input']");
	
	public static By iconButtonBy  = By.xpath("//div[@data-automation-id='dropDownCommandButton']/button[@class='WNQM WA4N WODN WBRM WERM']");
	
	public static By mondayBy = By.xpath("//div[@class='WPP1 WD5']//ul[@class='WP40']/li[@data-automation-id='toggleButton-4']");
	
	public static By banner = By.xpath("//h2[@data-automation-id='dateRangeTitle']");
	
	public static By calenderBy = By.xpath("//div[@class='day-separator'][@data-automation-id='nonTimedDaySeparator_1']");
	
	public static By timeInBy = By.xpath("//div[@data-automation-id='popUpDialog']//div[@data-uxi-form-item-child-list-index='1']//input[@class='gwt-TextBox WBW0 WBX0 WB5']");
    public static By timeOutBy = By.xpath("//div[@data-automation-id='popUpDialog']//div[@data-uxi-form-item-child-list-index='2']//input[@class='gwt-TextBox WBW0 WBX0 WB5']");
    
    
    public static By finalOk = By.xpath("//button[@class='WNQM WA4N WODN WCSM WBRM'][@data-automation-id ='wd-CommandButton']");
    
	public static By actionsDropDown = By.xpath("//button[@aria-label='Actions'][@data-automation-id='dropdownArrow']");
	
	public static By quickAddBy = By.xpath("//div[@data-automation-label='Quick Add'][@data-automation-id='dropdown-option']");
	
	public static By nextButtonBy = By.xpath("//button[@data-automation-id='wd-CommandButton'][@title='Next']");
	
	
	public static By inTime = By.xpath("//div[@data-uxi-form-item-child-list-index='0']//input[@class='gwt-TextBox WBW0 WBX0']");
	
	public static By outTime = By.xpath("//div[@data-uxi-form-item-child-list-index='1']//input[@class='gwt-TextBox WBW0 WBX0']");
	
	public static By costCenterBy = By.xpath("//div[@data-automation-id='multiselectInputContainer']//div[@data-automation-id='monikerSearchBox']/input");
	
	public static By thursdayCheckBoxBy =By.xpath("//label[contains(text(),'Thursday')]");
	
	public static By fridayCheckBoxBy = By.xpath("//label[contains(text(),'Friday')]");
	
	public static By submitTimeBtnBy =By.xpath("//span[@class='WPQM'][@title='OK']");
	public static By saturdayCheckBox =By.xpath("//label[contains(text(),'Saturday')]");
	
	public static By sundayCheckBox =By.xpath("//label[contains(text(),'Sunday')]");
	
	public static By tuesdayCheckBox =By.xpath("//label[contains(text(),'Tuesday')]");
	public static By wednesdayCheckBox =By.xpath("//label[contains(text(),'Wednesday')]");
	
	public static By mondayCheckBox =By.xpath("//label[contains(text(),'Monday')]");
	
	
	public static By startProxyLinkBy = By.xpath("//a[@data-automation-id ='pex-search-results-header-title-link']");
	
	public static By proxySearchBy = By.xpath("//input[@enterkeyhint ='search']");
	
	public static By proxyOkButtonBy = By.xpath("//span[@class='WBRM'][@title='OK']");
	//--proxyOKButton //button[@data-automation-button-type='SECONDARY'][@title='OK']
	
	public static By proxyGreetingBy = By.xpath("//h1[@data-automation-id ='pex-welcome-greeting']");
	
	public static By requestAbsenceButtonBy = By.xpath("//button/span[contains(text(),' Absence')]");
	
	public static By onBehalf = By.xpath("//span[contains(text(),'On behalf of:')]");
	
	public static By menuListButtonBy = By.xpath("//li[@data-uxi-element-id='pex-quick-actions-context-menu-button']");
	
	//public static By manageAbsenceLinkBy = By.xpath("//button[@data-uxi-actionbutton-tasktitle='Manage Absence']");
	
	public static By manageAbsenceLinkBy = By.xpath("//span[contains(text(),'Manage Absence')]");
	
	public static  By holidayCellInTheCalendarBy = By.xpath("//div[@data-automation-id='dateTextLabel'][@title='Holiday']"); //gives a list of holidays in the month
	
	public static By todayCellInByTheCalendarBy  = By.xpath("//div[@data-automation-id='dateTextLabel'][contains(text(),'Today')]");
	
	public static By closeWindowButtonBy = By.xpath("//button[@data-uxi-element-id='closeButton']");
	
	public static By calendarCellsBy = By.xpath("//div[@role='cell']");
	
	public static By menuButtonBy = By.xpath("//span[contains(text(),'MENU')]");
	
	public static By manageAbsenceLink = By.xpath("//span[contains(text(),'Manage Absence')]");
	
	public static By requestAbsenceOKButton = By.xpath("//span[@class='WBRM'][contains(text(), 'Absence')]");
	
	public static By holidayDatetext =By.xpath("//div[following-sibling::*[1][self::div[@data-automation-id='dateTextLabel'][contains(text(),'Holiday')]]]");
	
	public static By downTriangleIconBy = By.xpath("//button[@data-automation-id='calendarMoreLink']");
	
	public static By secondDownTriangleBy = By.xpath("//button[@data-automation-id='calendarMoreLink'][2]");
	
	public static By holidayPopUpText = By.xpath("//div[@data-automation-widget='wd-popup']//h3");
	
	public static By closePopUpButton = By.xpath("//div[@data-automation-widget='wd-popup']/div[@role='button']");
	
	public static By typeOfAbsenceDropdownBy= By.xpath("//div[@data-automation-id='popUpDialog']//span[@data-uxi-selectinputicon-type='promptSearchButton']");
	
	
	public static By typeOfAbsenceDropdown= By.xpath("//div[@class='WPT wd-popup-content']//div[@data-automation-id='multiselectInputContainer']");
	////div[@data-automation-id='multiSelectContainer']
	//div[@class='WPT wd-popup-content']//div[@data-automation-id='multiselectInputContainer']
	
	public static By personalLeaveRadioBtnBy = By.xpath("//div[@data-automation-id='promptOption'][contains(text(),'Personal Leave')]");
	
	public static By reasonDropDown = By.xpath("//div[@data-automation-id='reasonField']//span");
	
	public static By personalIllnessBy = By.xpath("//div[@data-automation-label='Intermittent FMLA – Personal Illness']");
	
	public static By commentBy = By.xpath("//textarea[@label='Comment']");
	
	public static By commentToApproverBy = By.xpath("//textarea[@label='Comment to Approver']");
	
	public static By submitRequestBy = By.xpath("//div[@data-automation-id='toolbar']//button[@data-automation-id='submitButton']");
	
	public static By inputHoursBy = By.xpath("//input[@data-automation-id='numberInput']");
	
	
	public static By instructionalInfoBtnBy = By.xpath("//button[@data-automation-id='instructionalInfoButton']");
	
	public static By fileUploadBy = By.xpath("//input[@data-automation-id='file-upload-input-ref']");
	
	public static By categoryBy =By.xpath("//span[contains(text(),'Category')]");
	
	public static By categorySearchBox = By.xpath("//input[@id='1876']");
	
	public static By categorySearchBoxTwoBy = By.xpath("//input[@data-automation-id='searchBox']");
	public static By uploadDescBy = By.xpath("//input[@data-uxi-element-id='myTime-attachment-additionalFields-description']");
	
	public static By leaveValueBy = By.xpath("//span[@data-automation-id='calendarEntryLabel']");
	
	public static By manageAbsenceLinktwo = By.xpath("//span[contains(text(),'Manage Absence')]");
	
	public static By thursdayBy = By.xpath("//div[normalize-space()='Thursday']//following::div[@class='css-aztk8w-Label e18qv8io0'][normalize-space()='27']");
	
	
	//div[@role='cell']//div[@title='Holiday']//preceding::div[@role='rowgroup']
	//div[@role='cell']//div[@title='Holiday']//preceding::div[@data-automation-id='calendarWeek']
	public static void clickWithWait( WebDriver driver, By locator,int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}
	
	
	
	
	
	
	public static void sendKeysWithWait(WebDriver driver,By locator,int timeOut,String searchValue) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		
		wait.until(ExpectedConditions.elementToBeClickable(locator)).sendKeys(searchValue);
		driver.findElement(locator).sendKeys(Keys.ENTER);
	}
	
	public static void enterData(WebDriver driver,By locator,String value){
		
		driver.findElement(locator).sendKeys(value);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		
	}
	
	public static WebElement getElement(WebDriver driver,By locator ) {
		WebElement element = (driver.findElement(locator));
		return element;
	}
	
	public static void getTextWithFluentWait(WebDriver driver,By locator,  int timeOut, int pollingTime) {
		WebElement element = waitForElementPrsentWithFluentWait(driver,locator,timeOut, pollingTime);
		String textString = element.getText();
		System.out.println(textString);
	}
	
	public static String returnTextWithFluentWait(WebDriver driver,By locator,  int timeOut, int pollingTime) {
		WebElement element = waitForElementPrsentWithFluentWait(driver,locator,timeOut, pollingTime);
		String textString = element.getText();
		System.out.println(textString);
		return textString;
	}
	//================================JAVASCRIPT Utility Methods=====================================================================	
	public void clickElementByJS(WebDriver driver, By locator) {
		
		WebElement element = driver.findElement(locator);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", element);
		
	}
	
	public static void waitAndClickByJS(WebDriver driver,By locator, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", element);
		
	}
	
	public static void waitAndClickElementByJS(WebDriver driver,WebElement element, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		WebElement element1 = wait.until(ExpectedConditions.elementToBeClickable(element));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", element1);
		
	}
	
	public static void waitForElementToBeVisibleAndClickJS(WebDriver driver,By locator, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", element);
	}
	
	public static void enterTextByJS(WebDriver driver,By locator, String text) {
		WebElement element = driver.findElement(locator); 
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;  
		// set the text
		jsExecutor.executeScript("arguments[0].value=text" ,element);  
	}
	
	
	public static void waitForElementToBeVisibleAndenterTextByJS(WebDriver driver,By locator, String text, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;  
		// set the text
		jsExecutor.executeScript("arguments[0].value=text" ,element);  
	}
	public static void waitForElementToBeVisibleAndEnterTextQuickLaunch(WebDriver driver, By locator,String text, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		element.sendKeys(text);
		element.sendKeys(Keys.ENTER);
	}
	
	
	public static void waitForElementToBeVisibleAndEnterText(WebDriver driver, By locator,String text, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		element.sendKeys(text);
		element.sendKeys(Keys.ENTER);
	}
	
	public static void enterTextByJS(WebDriver driver,WebElement element, String text) {
		
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;  
		// set the text
		jsExecutor.executeScript("arguments[0].value=text" ,element);  
	}
	public void enterText(WebDriver driver,WebElement e, String text) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;  
		// set the text
		jsExecutor.executeScript("arguments[0].value=text" ,e);  
	}

	
	//====================================================================================================
	
	//FLUENT WAIT UTILITY METHODS=======================================
	
	
	public static WebElement waitForElementPrsentWithFluentWait(WebDriver driver, By locator, int timeOut, int pollingTime) {
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(timeOut))
				.pollingEvery(Duration.ofSeconds(pollingTime))
				.ignoring(NoSuchElementException.class, ElementNotInteractableException.class);

		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	public WebElement waitForElementVisibleWithFluentWait(WebDriver driver,By locator, int timeOut, int pollingTime) {
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(timeOut))
				.pollingEvery(Duration.ofSeconds(pollingTime)).ignoring(NoSuchElementException.class);

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	//===============================================================================================
	
	
	
	//ACTIONS CLASSMETHODS
	public static void  clickByAction(WebDriver driver) {
	WebElement menu= driver.findElement(By.xpath("//button[@title='Global Navigation']"));
    Actions actions = new Actions(driver);
    actions.click(menu).build().perform();
    System.out.println("Clicked 'Add to Cart' button.");

    // Explicit wait for cart badge to be visible
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement cartBadge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@data-automation-id='globalNavHomeItemLink']")));
    System.out.println("Cart items: " + cartBadge.getText());
    
	}
	public static void clickByActionOne(WebDriver driver, By locator) {
		WebElement element= driver.findElement(locator);
	    Actions actions = new Actions(driver);
	    actions.click(element).build().perform();
	    System.out.println(element.getText());
	}
	
	
	public static void clickByActionElement(WebDriver driver,WebElement element) {
		
	    Actions actions = new Actions(driver);
	    actions.click(element).build().perform();
	    System.out.println(element.getText());
	}
	

  public static void sendKeysByAction(WebDriver driver, By locator, String value) {
	  
	  WebElement element= driver.findElement(locator);
	    Actions actions = new Actions(driver);
	    actions.click(element).sendKeys(value, Keys.ENTER ).perform();
	    //+"\n"
	  
  }
  
 
  
  public static void waitForVisibilityClickAction(WebDriver driver, By locator, int timeOut, int pollingTime) {
	  
	  Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(timeOut))
				.pollingEvery(Duration.ofSeconds(pollingTime)).ignoring(NoSuchElementException.class);
	  
	  WebElement element =wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		
	    Actions actions = new Actions(driver);
	    actions.click(element).build().perform();
	    
	    System.out.println(element.getText());
	}
	

	public static void logintoWD(WebDriver driver, String uname, String pswd) {
		
		sendKeysWithWait(driver,userNameBy,5,uname);
		sendKeysWithWait(driver,passwordBy,10,pswd);
		clickWithWait(driver,signInBy,20);
		
		
		
		
	}
	public static void clickDayOnEnterTimePage(WebDriver driver,By locator  ) {
		List<WebElement> rowList = driver.findElements(dateListBy);
		int size = rowList.size();
		System.out.println("list size is"+size);
		for(int i=0;i<size;i++){
			String name = rowList.get(i).getText();
			System.out.println(name);
			/*if(name.equals(value)){
				System.out.println("value match");
				
				dropDownList.get(i).click();
				break;
			}*/
		}		
		
		
	}
	
	
	public static void navigateWD(WebDriver driver,int timeOut, int pollingTime, String searchValue) {
		
		
		System.out.println("Closed the Pop up Window");
		
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		((JavascriptExecutor) driver).executeScript("location.reload()");
		
		System.out.println("Page is reloading");
		
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		sendKeysByAction(driver,searchBy,searchValue);
		
		//clickByActionOne(driver, searchResultBy);
		
		waitForVisibilityClickAction(driver,searchResultBy,timeOut,pollingTime );
		
		
		waitForVisibilityClickAction(driver,actionsButtonBy,timeOut,pollingTime );
		
		
		waitForVisibilityClickAction(driver,timeAndAbsenceLink,timeOut,pollingTime );
		
		waitForVisibilityClickAction(driver,okButtonBy,timeOut,pollingTime );
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//((JavascriptExecutor) driver).executeScript("location.reload()");
		try {
			Thread.sleep(15000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		waitForVisibilityClickAction(driver,banner,timeOut,pollingTime );
		
		try {
			Thread.sleep(8000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		clickByActionOne(driver, actionsDropDown);
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		clickByActionOne(driver,quickAddBy);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
			
		waitForVisibilityClickAction(driver,nextButtonBy,timeOut,pollingTime );
		
        waitForElementToBeVisibleAndEnterText(driver,inTime,"07:00 AM",5);
		
		
		waitForElementToBeVisibleAndEnterText(driver,outTime,"11:00 AM",5);
		
		clickByActionOne(driver,mondayCheckBox);
		
		
		try {
			Thread.sleep(15000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		WebElement element = getElement(driver, submitTimeBtnBy);
		
		System.out.println(element.isDisplayed());
		waitForVisibilityClickAction(driver,submitTimeBtnBy,timeOut,pollingTime );
		//clickByActionOne(driver,finalOk);
		//waitAndClickByJS(driver,finalOk,timeOut);
		
}
	
	
public static void navigateWDTwo(WebDriver driver,int timeOut, int pollingTime, String searchValue) {
		
		
		System.out.println("Closed the Pop up Window");
		
		try {
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		((JavascriptExecutor) driver).executeScript("location.reload()");
		
		System.out.println("Page is reloading");
		
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		sendKeysByAction(driver,searchBy,searchValue);
		
		//clickByActionOne(driver, searchResultBy);
		
		waitForVisibilityClickAction(driver,searchResultBy,timeOut,pollingTime );
		
		
		waitForVisibilityClickAction(driver,actionsButtonBy,timeOut,pollingTime );
		
		
		waitForVisibilityClickAction(driver,timeAndAbsenceLink,timeOut,pollingTime );
		
		waitForVisibilityClickAction(driver,okButtonBy,timeOut,pollingTime );
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//((JavascriptExecutor) driver).executeScript("location.reload()");
		try {
			Thread.sleep(15000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		waitForVisibilityClickAction(driver,banner,timeOut,pollingTime );
		
		try {
			Thread.sleep(8000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		waitForVisibilityClickAction(driver,calenderBy,timeOut,pollingTime );
	    
		
		/* Set<String> allWindowHandles1 = driver.getWindowHandles();
	        Iterator<String> iterator1 = allWindowHandles1.iterator();
	        String parentvueWindowID =iterator1.next();
	        System.out.println(parentvueWindowID);
	        String childparentVueID = iterator1.next();
	        System.out.println(childparentVueID);
	        try {
				Thread.sleep(12000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	        
	        driver.switchTo().window(childparentVueID); */
		try {
			Thread.sleep(8000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	        
	        waitForElementToBeVisibleAndEnterText(driver,inTime,"07:00 AM",5);
			
			
			waitForElementToBeVisibleAndEnterText(driver,outTime,"03:00 PM",5);
			
			
		
}

//********************************************OPTIMIZED ADD TIME WORKFLOW***************************************************
public static void navigateWDThree(WebDriver driver,int timeOut, int pollingTime, String searchValue) {
	
	
	System.out.println("Closed the Pop up Window");
	
	try {
		Thread.sleep(10000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	((JavascriptExecutor) driver).executeScript("location.reload()");
	
	System.out.println("Page is reloading");
	
	
	waitForElementPrsentWithFluentWait(driver,searchBy, timeOut, pollingTime);
	
	sendKeysByAction(driver,searchBy,searchValue);
	
	waitForVisibilityClickAction(driver,searchResultBy,timeOut,pollingTime );
	
	
	waitForVisibilityClickAction(driver,actionsButtonBy,timeOut,pollingTime );
	
	
	waitForVisibilityClickAction(driver,timeAndAbsenceLink,timeOut,pollingTime );
	
	waitForVisibilityClickAction(driver,okButtonBy,timeOut,pollingTime );
	
		
	waitForVisibilityClickAction(driver,banner,timeOut,pollingTime );
	
	
	
	clickByActionOne(driver, actionsDropDown);
	
	try {
		Thread.sleep(2000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	clickByActionOne(driver,quickAddBy);
	try {
		Thread.sleep(2000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
		
	waitForVisibilityClickAction(driver,nextButtonBy,timeOut,pollingTime );
	
    waitForElementToBeVisibleAndEnterText(driver,inTime,"08:00 AM",5);
	
	
	waitForElementToBeVisibleAndEnterText(driver,outTime,"12:00 PM",5);
	
	clickByActionOne(driver,thursdayCheckBoxBy);
	
	
	/*try {
		Thread.sleep(15000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}*/
	
	WebElement element = getElement(driver, submitTimeBtnBy);
	
	System.out.println(element.isDisplayed());
	waitForVisibilityClickAction(driver,submitTimeBtnBy,timeOut,pollingTime );
	
	
	
}


public static List<WebElement> getList(WebDriver driver,By locator){
	try {
		Thread.sleep(4000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	List<WebElement> dropDownList = driver.findElements(locator);
	return dropDownList;
	 
}
public static void requestLeaveWeekDay(WebDriver driver, 
		String day, int month, int date,int timeOut, int pollingTime) {
	int dayAfter = date+1;
	int dayBefore = date-1;
	int finalMonth = month-1;
	StringBuilder sb = new StringBuilder();
	sb.append("");
	sb.append(finalMonth);
	String strI = sb.toString();
	System.out.println("MONTH in Xpath is"+strI);
	StringBuilder sb1 = new StringBuilder();
	sb1.append("");
	sb1.append(dayAfter);
	String strDayafter = sb1.toString();
	System.out.println("Day after is"+strDayafter);
	StringBuilder sb2 = new StringBuilder();
	sb2.append("");
	sb2.append(dayBefore);
	String strDayBefore = sb2.toString();
	System.out.println("Day before is"+strDayBefore);
	
	String xpathStringOne ="//div[@data-automation-id='calendarDateCell-";
	System.out.println(xpathStringOne);
	String xpathTwoString = strI+"-"+date+"']/div";
	
	System.out.println("2nd half of holiday xpath"+xpathTwoString);
	String finalXpath =xpathStringOne+xpathTwoString;
	System.out.println("Final xpath of Holiday cell"+finalXpath);
	
	WebElement element = driver.findElement(By.xpath(finalXpath));
	System.out.println("Holiday in the month is "+element.getText());
	
	String xpathDayAfter = strI+"-"+strDayafter+"']/div";
	System.out.println("part of xpath for the after day"+xpathDayAfter);
	String finalXpathDayAfter =xpathStringOne+xpathDayAfter;
	
	System.out.println("final xpath for the after day"+finalXpathDayAfter);
	
	WebElement dateAfterElement = driver.findElement(By.xpath(finalXpathDayAfter));
	try {
		Thread.sleep(2000);
	} catch (InterruptedException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}	
	
	
	clickByActionElement(driver,dateAfterElement);
	
	String xpathDayBefore= strI+"-"+strDayBefore+"']/div";
	
	System.out.println("part of xpath for the before day"+xpathDayBefore);
	String finalXpathDayBefore =xpathStringOne+xpathDayBefore;
	System.out.println("Final xpath for the before day"+finalXpathDayBefore);
	WebElement dateBeforeElement = driver.findElement(By.xpath(finalXpathDayBefore));
	
	try {
		Thread.sleep(1000);
	} catch (InterruptedException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}	
	clickByActionElement(driver,dateBeforeElement);
	
	waitForVisibilityClickAction(driver,requestAbsenceOKButton,timeOut,pollingTime );
	
	
	/*Set<String> allWindowHandles = driver.getWindowHandles();
    Iterator<String> iterator = allWindowHandles.iterator();
    String parentWindowID =iterator.next();
    System.out.println(parentWindowID);
    String childWindowID = iterator.next();
    System.out.println(childWindowID);*/
	
	
	waitAndClickByJS(driver,typeOfAbsenceDropdown,timeOut);
	
	waitAndClickByJS(driver,personalLeaveRadioBtnBy,timeOut);
	
	waitAndClickByJS(driver,instructionalInfoBtnBy,timeOut);
	
    System.out.println("Clicked the info button");
	try {
		Thread.sleep(2000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	 WebElement element2 =driver.findElement(reasonDropDown);
	 JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", element2);

	waitAndClickByJS(driver,reasonDropDown,timeOut);
	
	  System.out.println("Clicked the Reason text box");
	
	waitAndClickByJS(driver,personalIllnessBy,timeOut);
	
	  System.out.println("Clicked the personal illness radio button");
	
    sendKeysWithWait(driver,inputHoursBy,timeOut,"8");
	
	waitForElementToBeVisibleAndEnterText(driver, commentBy, "THIS IS A TEST", timeOut);
	
	waitForElementToBeVisibleAndEnterText(driver, commentToApproverBy, "THIS IS A TEST for approver comment", timeOut);
	
	
	 File uploadFile = new File("C:\\Users\\cntdtangirala\\OneDrive - Howard County Public School System\\Desktop\\testFile.txt");
	 
	 WebElement fileInput = driver.findElement(By.xpath("//input[@data-automation-id='file-upload-input-ref']"));
	 
	 fileInput.sendKeys(uploadFile.getAbsolutePath());
	 
	 //clickByActionElement(driver,fileInput);
	 try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	 waitAndClickByJS(driver,categoryBy,timeOut);
	 System.out.println("Category is clicked");
	 
	 try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	/* WebElement element3 =driver.findElement(categorySelected);
	 JavascriptExecutor js2 = (JavascriptExecutor)driver;
		js2.executeScript("arguments[0].scrollIntoView();", element3);

		//clickByActionOne(driver,categorySelected);*/
	 
	 waitForElementToBeVisibleAndEnterText(driver, categorySearchBoxTwoBy, "Time Off", timeOut);
	 //waitAndClickByJS(driver,categorySelected,timeOut);
		
		
	 
	 waitForElementToBeVisibleAndEnterText(driver, uploadDescBy, "THIS IS A TEST for Upload description", timeOut);
	 
	
	WebElement element4 =driver.findElement(submitRequestBy);
	 JavascriptExecutor js1 = (JavascriptExecutor)driver;
		js1.executeScript("arguments[0].scrollIntoView();", element4);

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	waitAndClickByJS(driver,submitRequestBy,timeOut);
	
	//waitForVisibilityClickAction(driver,submitRequestBy, timeOut, pollingTime);
	
	
	/*waitForVisibilityClickAction(driver, typeOfAbsenceDropdownBy, timeOut, pollingTime);
	
	//waitForVisibilityClickAction(driver, typeOfAbsenceDropdownBy, timeOut, pollingTime);
	
	//waitForVisibilityClickAction(driver, personalLeaveRadioBtnBy, timeOut, pollingTime);
	
	waitForVisibilityClickAction(driver, typeOfAbsenceDropdownBy, timeOut, pollingTime);
	
	sendKeysWithWait(driver,inputHoursBy,timeOut,"8");
	
	waitForElementToBeVisibleAndEnterText(driver, commentBy, "THIS IS A TEST", timeOut);
	
	waitForElementToBeVisibleAndEnterText(driver, commentToApproverBy, "THIS IS A TEST for approver comment", timeOut);
	
	waitForVisibilityClickAction(driver,submitRequestBy, timeOut, pollingTime);*/
	
	
	
}

public static void requestLeaveHolidayMonday(WebDriver driver, 
		String day, int month, int date,int timeOut, int pollingTime) {
	int dayAfter = date+1;
	int dayBefore = date-3;
	int finalMonth = month-1;
	StringBuilder sb = new StringBuilder();
	sb.append("");
	sb.append(finalMonth);
	String strI = sb.toString();
	System.out.println("MONTH in Xpath is"+strI);
	StringBuilder sb1 = new StringBuilder();
	sb1.append("");
	sb1.append(dayAfter);
	String strDayafter = sb1.toString();
	System.out.println("Day after is"+strDayafter);
	StringBuilder sb2 = new StringBuilder();
	sb2.append("");
	sb2.append(dayBefore);
	String strDayBefore = sb2.toString();
	System.out.println("Day before is"+strDayBefore);
	
	String xpathStringOne ="//div[@data-automation-id='calendarDateCell-";
	System.out.println(xpathStringOne);
	String xpathTwoString = strI+"-"+date+"']/div";
	
	System.out.println("2nd half of holiday xpath"+xpathTwoString);
	String finalXpath =xpathStringOne+xpathTwoString;
	System.out.println("Final xpath of Holiday cell"+finalXpath);
	
	WebElement element = driver.findElement(By.xpath(finalXpath));
	System.out.println("Holiday in the month is "+element.getText());
	
	//String xpathDayAfter = strI+"-"+strDayafter+"']/div";
	String xpathDayAfter = strI+"-"+strDayafter+"']";
	System.out.println("part of xpath for the after day"+xpathDayAfter);
	String finalXpathDayAfter =xpathStringOne+xpathDayAfter;
	
	System.out.println("final xpath for the after day"+finalXpathDayAfter);
	
	/*// By afterByLocatorBy = By.xpath(finalXpathDayAfter);
	//WebElement dateAfterElement = driver.findElement(By.xpath(finalXpathDayAfter));
	try {
		Thread.sleep(4000);
	} catch (InterruptedException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}	
	//clickByActionElement(driver,dateAfterElement);
	
	//waitForVisibilityClickAction(driver,afterByLocatorBy,timeOut,pollingTime );
	
	waitAndClickByJS(driver,todayCellInByTheCalendarBy,timeOut);
	try {
		Thread.sleep(5000);
	} catch (InterruptedException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}	
	*/
	
	
	String xpathDayBefore= strI+"-"+strDayBefore+"']/div";
	
	System.out.println("part of xpath for the before day"+xpathDayBefore);
	String finalXpathDayBefore =xpathStringOne+xpathDayBefore;
	System.out.println("Final xpath for the before day"+finalXpathDayBefore);
	
	//By beforeByLocatorBy = By.xpath(finalXpathDayBefore);
	WebElement dateBeforeElement = driver.findElement(By.xpath(finalXpathDayBefore));
	
	try {
		Thread.sleep(3000);
	} catch (InterruptedException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}	
	clickByActionElement(driver,dateBeforeElement);
	//waitForVisibilityClickAction(driver,beforeByLocatorBy,timeOut,pollingTime );
	
	//waitAndClickByJS(driver,requestAbsenceOKButton,timeOut);
	waitForVisibilityClickAction(driver,requestAbsenceOKButton,timeOut,pollingTime );
	
	
	/*Set<String> allWindowHandles = driver.getWindowHandles();
    Iterator<String> iterator = allWindowHandles.iterator();
    String parentWindowID =iterator.next();
    System.out.println(parentWindowID);
    String childWindowID = iterator.next();
    System.out.println(childWindowID);*/
	
	
	waitAndClickByJS(driver,typeOfAbsenceDropdown,timeOut);
	
	waitAndClickByJS(driver,personalLeaveRadioBtnBy,timeOut);
	
	waitAndClickByJS(driver,instructionalInfoBtnBy,timeOut);
	
    System.out.println("Clicked the info button");
	try {
		Thread.sleep(2000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	 WebElement element2 =driver.findElement(reasonDropDown);
	 JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", element2);

	waitAndClickByJS(driver,reasonDropDown,timeOut);
	
	  System.out.println("Clicked the Reason text box");
	
	waitAndClickByJS(driver,personalIllnessBy,timeOut);
	
	  System.out.println("Clicked the personal illness radio button");
	
    sendKeysWithWait(driver,inputHoursBy,timeOut,"8");
	
	waitForElementToBeVisibleAndEnterText(driver, commentBy, "THIS IS A TEST", timeOut);
	
	waitForElementToBeVisibleAndEnterText(driver, commentToApproverBy, "THIS IS A TEST for approver comment", timeOut);
	
	
	 File uploadFile = new File("C:\\Users\\cntdtangirala\\OneDrive - Howard County Public School System\\Desktop\\testFile.txt");
	 
	 WebElement fileInput = driver.findElement(By.xpath("//input[@data-automation-id='file-upload-input-ref']"));
	 
	 fileInput.sendKeys(uploadFile.getAbsolutePath());
	 
	 //clickByActionElement(driver,fileInput);
	 try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	 waitAndClickByJS(driver,categoryBy,timeOut);
	 System.out.println("Category is clicked");
	 
	 try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	/* WebElement element3 =driver.findElement(categorySelected);
	 JavascriptExecutor js2 = (JavascriptExecutor)driver;
		js2.executeScript("arguments[0].scrollIntoView();", element3);

		//clickByActionOne(driver,categorySelected);*/
	 
	 waitForElementToBeVisibleAndEnterText(driver, categorySearchBoxTwoBy, "Time Off", timeOut);
	 //waitAndClickByJS(driver,categorySelected,timeOut);
		
		
	 
	 waitForElementToBeVisibleAndEnterText(driver, uploadDescBy, "THIS IS A TEST for Upload description", timeOut);
	 
	
	WebElement element4 =driver.findElement(submitRequestBy);
	 JavascriptExecutor js1 = (JavascriptExecutor)driver;
		js1.executeScript("arguments[0].scrollIntoView();", element4);

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	waitAndClickByJS(driver,submitRequestBy,timeOut);
	
	//waitForVisibilityClickAction(driver,submitRequestBy, timeOut, pollingTime);
	
	
	/*waitForVisibilityClickAction(driver, typeOfAbsenceDropdownBy, timeOut, pollingTime);
	
	//waitForVisibilityClickAction(driver, typeOfAbsenceDropdownBy, timeOut, pollingTime);
	
	//waitForVisibilityClickAction(driver, personalLeaveRadioBtnBy, timeOut, pollingTime);
	
	waitForVisibilityClickAction(driver, typeOfAbsenceDropdownBy, timeOut, pollingTime);
	
	sendKeysWithWait(driver,inputHoursBy,timeOut,"8");
	
	waitForElementToBeVisibleAndEnterText(driver, commentBy, "THIS IS A TEST", timeOut);
	
	waitForElementToBeVisibleAndEnterText(driver, commentToApproverBy, "THIS IS A TEST for approver comment", timeOut);
	
	waitForVisibilityClickAction(driver,submitRequestBy, timeOut, pollingTime);*/
	
	
	
}

public static void requestLeaveHolidayMondayS(WebDriver driver, 
		String day, int month, int date,int timeOut, int pollingTime) {
	int dayAfter = date+1;
	int dayBefore = date-3;
	int finalMonth = month-1;
	StringBuilder sb = new StringBuilder();
	sb.append("");
	sb.append(finalMonth);
	String strI = sb.toString();
	System.out.println("MONTH in Xpath is"+strI);
	StringBuilder sb1 = new StringBuilder();
	sb1.append("");
	sb1.append(dayAfter);
	String strDayafter = sb1.toString();
	System.out.println("Day after is"+strDayafter);
	StringBuilder sb2 = new StringBuilder();
	sb2.append("");
	sb2.append(dayBefore);
	String strDayBefore = sb2.toString();
	System.out.println("Day before is"+strDayBefore);
	
	String xpathStringOne ="//div[@data-automation-id='calendarDateCell-";
	System.out.println(xpathStringOne);
	String xpathTwoString = strI+"-"+date+"']/div";
	
	System.out.println("2nd half of holiday xpath"+xpathTwoString);
	String finalXpath =xpathStringOne+xpathTwoString;
	System.out.println("Final xpath of Holiday cell"+finalXpath);
	
	WebElement element = driver.findElement(By.xpath(finalXpath));
	System.out.println("Holiday in the month is "+element.getText());
	
	//String xpathDayAfter = strI+"-"+strDayafter+"']/div";
	String xpathDayAfter = strI+"-"+strDayafter+"']";
	System.out.println("part of xpath for the after day"+xpathDayAfter);
	String finalXpathDayAfter =xpathStringOne+xpathDayAfter;
	
	System.out.println("final xpath for the after day"+finalXpathDayAfter);
	
	WebElement dateAfterElement = driver.findElement(By.xpath(finalXpathDayAfter));
	try {
		Thread.sleep(2000);
	} catch (InterruptedException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}	
	
	
	clickByActionElement(driver,dateAfterElement);
	
	String xpathDayBefore= strI+"-"+strDayBefore+"']/div";
	
	System.out.println("part of xpath for the before day"+xpathDayBefore);
	String finalXpathDayBefore =xpathStringOne+xpathDayBefore;
	System.out.println("Final xpath for the before day"+finalXpathDayBefore);
	WebElement dateBeforeElement = driver.findElement(By.xpath(finalXpathDayBefore));
	
	try {
		Thread.sleep(1000);
	} catch (InterruptedException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}	
	clickByActionElement(driver,dateBeforeElement);
	
	waitForVisibilityClickAction(driver,requestAbsenceOKButton,timeOut,pollingTime );
	
	
	
	waitAndClickByJS(driver,typeOfAbsenceDropdown,timeOut);
	
	waitAndClickByJS(driver,personalLeaveRadioBtnBy,timeOut);
	
	waitAndClickByJS(driver,instructionalInfoBtnBy,timeOut);
	
    System.out.println("Clicked the info button");
	try {
		Thread.sleep(2000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	 WebElement element2 =driver.findElement(reasonDropDown);
	 JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", element2);

	waitAndClickByJS(driver,reasonDropDown,timeOut);
	
	  System.out.println("Clicked the Reason text box");
	
	waitAndClickByJS(driver,personalIllnessBy,timeOut);
	
	  System.out.println("Clicked the personal illness radio button");
	
    sendKeysWithWait(driver,inputHoursBy,timeOut,"8");
	
	waitForElementToBeVisibleAndEnterText(driver, commentBy, "THIS IS A TEST", timeOut);
	
	waitForElementToBeVisibleAndEnterText(driver, commentToApproverBy, "THIS IS A TEST for approver comment", timeOut);
	
	
	 File uploadFile = new File("C:\\Users\\cntdtangirala\\OneDrive - Howard County Public School System\\Desktop\\testFile.txt");
	 
	 WebElement fileInput = driver.findElement(By.xpath("//input[@data-automation-id='file-upload-input-ref']"));
	 
	 fileInput.sendKeys(uploadFile.getAbsolutePath());
	 
	 //clickByActionElement(driver,fileInput);
	 try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	 waitAndClickByJS(driver,categoryBy,timeOut);
	 System.out.println("Category is clicked");
	 
	 try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	/* WebElement element3 =driver.findElement(categorySelected);
	 JavascriptExecutor js2 = (JavascriptExecutor)driver;
		js2.executeScript("arguments[0].scrollIntoView();", element3);

		//clickByActionOne(driver,categorySelected);*/
	 
	 waitForElementToBeVisibleAndEnterText(driver, categorySearchBoxTwoBy, "Time Off", timeOut);
	 //waitAndClickByJS(driver,categorySelected,timeOut);
		
		
	 
	 waitForElementToBeVisibleAndEnterText(driver, uploadDescBy, "THIS IS A TEST for Upload description", timeOut);
	 
	
	WebElement element4 =driver.findElement(submitRequestBy);
	 JavascriptExecutor js1 = (JavascriptExecutor)driver;
		js1.executeScript("arguments[0].scrollIntoView();", element4);

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	waitAndClickByJS(driver,submitRequestBy,timeOut);
	
	//waitForVisibilityClickAction(driver,submitRequestBy, timeOut, pollingTime);
	
	
	/*waitForVisibilityClickAction(driver, typeOfAbsenceDropdownBy, timeOut, pollingTime);
	
	//waitForVisibilityClickAction(driver, typeOfAbsenceDropdownBy, timeOut, pollingTime);
	
	//waitForVisibilityClickAction(driver, personalLeaveRadioBtnBy, timeOut, pollingTime);
	
	waitForVisibilityClickAction(driver, typeOfAbsenceDropdownBy, timeOut, pollingTime);
	
	sendKeysWithWait(driver,inputHoursBy,timeOut,"8");
	
	waitForElementToBeVisibleAndEnterText(driver, commentBy, "THIS IS A TEST", timeOut);
	
	waitForElementToBeVisibleAndEnterText(driver, commentToApproverBy, "THIS IS A TEST for approver comment", timeOut);
	
	waitForVisibilityClickAction(driver,submitRequestBy, timeOut, pollingTime);*/
	
	
	
	
}
public static void requestLeaveHolidayFriday(WebDriver driver, 
		String day, int month, int date,int timeOut, int pollingTime) {
	int dayAfter = date+3;
	int dayBefore = date-1;
	int finalMonth = month-1;
	StringBuilder sb = new StringBuilder();
	sb.append("");
	sb.append(finalMonth);
	String strI = sb.toString();
	System.out.println("MONTH in Xpath is"+strI);
	StringBuilder sb1 = new StringBuilder();
	sb1.append("");
	sb1.append(dayAfter);
	String strDayafter = sb1.toString();
	System.out.println("Day after is"+strDayafter);
	StringBuilder sb2 = new StringBuilder();
	sb2.append("");
	sb2.append(dayBefore);
	String strDayBefore = sb2.toString();
	System.out.println("Day before is"+strDayBefore);
	
	String xpathStringOne ="//div[@data-automation-id='calendarDateCell-";
	System.out.println(xpathStringOne);
	String xpathTwoString = strI+"-"+date+"']/div";
	
	System.out.println("2nd half of holiday xpath"+xpathTwoString);
	String finalXpath =xpathStringOne+xpathTwoString;
	System.out.println("Final xpath of Holiday cell"+finalXpath);
	
	WebElement element = driver.findElement(By.xpath(finalXpath));
	try {
		Thread.sleep(3000);
	} catch (InterruptedException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}
	System.out.println("Holiday in the month is "+element.getText());
	
	String xpathDayAfter = strI+"-"+strDayafter+"']/div";
	System.out.println("part of xpath for the after day"+xpathDayAfter);
	String finalXpathDayAfter =xpathStringOne+xpathDayAfter;
	
	System.out.println("final xpath for the after day"+finalXpathDayAfter);
	
	WebElement dateAfterElement = driver.findElement(By.xpath(finalXpathDayAfter));
	
	 JavascriptExecutor js4 = (JavascriptExecutor)driver;
		js4.executeScript("arguments[0].scrollIntoView();", dateAfterElement);

	
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}	
		clickByActionElement(driver,dateAfterElement);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}	
	//String xpathDayBefore= strI+"-"+strDayBefore+"']/div";
	
	/*System.out.println("part of xpath for the before day"+xpathDayBefore);
	String finalXpathDayBefore =xpathStringOne+xpathDayBefore;
	System.out.println("Final xpath for the before day"+finalXpathDayBefore);
	WebElement dateBeforeElement = driver.findElement(By.xpath(finalXpathDayBefore));
	
	try {
		Thread.sleep(3000);
	} catch (InterruptedException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}	
	clickByActionElement(driver,dateBeforeElement);
	try {
		Thread.sleep(3000);
	} catch (InterruptedException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}	*/
	//clickByActionElement(driver,dateAfterElement);
	
	waitForVisibilityClickAction(driver,requestAbsenceOKButton,timeOut,pollingTime );
	
	
	/*Set<String> allWindowHandles = driver.getWindowHandles();
    Iterator<String> iterator = allWindowHandles.iterator();
    String parentWindowID =iterator.next();
    System.out.println(parentWindowID);
    String childWindowID = iterator.next();
    System.out.println(childWindowID);*/
	
	
	waitAndClickByJS(driver,typeOfAbsenceDropdown,timeOut);
	
	waitAndClickByJS(driver,personalLeaveRadioBtnBy,timeOut);
	
	waitAndClickByJS(driver,instructionalInfoBtnBy,timeOut);
	
    System.out.println("Clicked the info button");
	try {
		Thread.sleep(2000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	 WebElement element2 =driver.findElement(reasonDropDown);
	 JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", element2);

	waitAndClickByJS(driver,reasonDropDown,timeOut);
	
	  System.out.println("Clicked the Reason text box");
	
	waitAndClickByJS(driver,personalIllnessBy,timeOut);
	
	  System.out.println("Clicked the personal illness radio button");
	
    sendKeysWithWait(driver,inputHoursBy,timeOut,"8");
	
	waitForElementToBeVisibleAndEnterText(driver, commentBy, "THIS IS A TEST", timeOut);
	
	waitForElementToBeVisibleAndEnterText(driver, commentToApproverBy, "THIS IS A TEST for approver comment", timeOut);
	
	
	 File uploadFile = new File("C:\\Users\\cntdtangirala\\OneDrive - Howard County Public School System\\Desktop\\testFile.txt");
	 
	 WebElement fileInput = driver.findElement(By.xpath("//input[@data-automation-id='file-upload-input-ref']"));
	 
	 fileInput.sendKeys(uploadFile.getAbsolutePath());
	 
	 //clickByActionElement(driver,fileInput);
	 try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	 waitAndClickByJS(driver,categoryBy,timeOut);
	 System.out.println("Category is clicked");
	 
	 try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	/* WebElement element3 =driver.findElement(categorySelected);
	 JavascriptExecutor js2 = (JavascriptExecutor)driver;
		js2.executeScript("arguments[0].scrollIntoView();", element3);

		//clickByActionOne(driver,categorySelected);*/
	 
	 waitForElementToBeVisibleAndEnterText(driver, categorySearchBoxTwoBy, "Time Off", timeOut);
	 //waitAndClickByJS(driver,categorySelected,timeOut);
		
		
	 
	 waitForElementToBeVisibleAndEnterText(driver, uploadDescBy, "THIS IS A TEST for Upload description", timeOut);
	 
	
	WebElement element4 =driver.findElement(submitRequestBy);
	 JavascriptExecutor js1 = (JavascriptExecutor)driver;
		js1.executeScript("arguments[0].scrollIntoView();", element4);

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	waitAndClickByJS(driver,submitRequestBy,timeOut);
	
	//waitForVisibilityClickAction(driver,submitRequestBy, timeOut, pollingTime);
	
	
	/*waitForVisibilityClickAction(driver, typeOfAbsenceDropdownBy, timeOut, pollingTime);
	
	//waitForVisibilityClickAction(driver, typeOfAbsenceDropdownBy, timeOut, pollingTime);
	
	//waitForVisibilityClickAction(driver, personalLeaveRadioBtnBy, timeOut, pollingTime);
	
	waitForVisibilityClickAction(driver, typeOfAbsenceDropdownBy, timeOut, pollingTime);
	
	sendKeysWithWait(driver,inputHoursBy,timeOut,"8");
	
	waitForElementToBeVisibleAndEnterText(driver, commentBy, "THIS IS A TEST", timeOut);
	
	waitForElementToBeVisibleAndEnterText(driver, commentToApproverBy, "THIS IS A TEST for approver comment", timeOut);
	
	waitForVisibilityClickAction(driver,submitRequestBy, timeOut, pollingTime);*/
	
	
	
}


public static String getMonth(WebDriver driver) {
	WebElement monthElement = driver.findElement(By.xpath("//h2[@data-automation-id='dateRangeTitle'][contains(text(),'2025')]"));
	String monthString= monthElement.getText();
	
	    String monthCode = "";

	    if (monthString.contains("January")) {
	        monthCode = "0";
	    } else if (monthString.contains("February")) {
	        monthCode = "1";
	    } else if (monthString.contains("March")) {
	        monthCode = "2";
	    } else if (monthString.contains("April")) {
	        monthCode = "3";
	    } else if (monthString.contains("May")) {
	        monthCode = "4";
	    } else if (monthString.contains("June")) {
	        monthCode = "5";
	    } else if (monthString.contains("July")) {
	        monthCode = "6";
	    } else if (monthString.contains("August")) {
	        monthCode = "7";
	    } else if (monthString.contains("September")) {
	        monthCode = "8";
	    } else if (monthString.contains("October")) {
	        monthCode = "9";
	    } else if (monthString.contains("November")) {
	        monthCode = "10";
	    } else if (monthString.contains("December")) {
	        monthCode = "11";
	    } else {
	        monthCode = "Unknown";
	    }

	    return monthCode;
	}

public static void getWeek() {
	
	
	
	
	}

//*****************************************************REQUEST ABSENCE TEST SCENARIO METHOD *************************************************

   public static void requestAbsenceSteps(WebDriver driver,int timeOut, int pollingTime, String searchValue,String proxyUser,String day) {
	   try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		((JavascriptExecutor) driver).executeScript("location.reload()");
		
		System.out.println("Page is reloading");
		
		
		waitForElementPrsentWithFluentWait(driver,searchBy, timeOut, pollingTime);
		
		sendKeysByAction(driver,searchBy,searchValue);
		
		waitForVisibilityClickAction(driver,startProxyLinkBy,timeOut,pollingTime );
		
		waitForElementPrsentWithFluentWait(driver,proxySearchBy, timeOut, pollingTime);
		
		sendKeysByAction(driver,proxySearchBy,proxyUser);
		
		try {
			Thread.sleep(8000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		WebElement element = getElement(driver, proxyOkButtonBy);
		
		System.out.println(element.isDisplayed());
		waitForElementToBeVisibleAndClickJS(driver,proxyOkButtonBy,timeOut);
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		getTextWithFluentWait(driver,proxyGreetingBy, timeOut, pollingTime);
		
		getTextWithFluentWait(driver,onBehalf, timeOut, pollingTime);
		
		//waitForVisibilityClickAction(driver,menuButtonBy,timeOut,pollingTime );
		
		//waitForVisibilityClickAction(driver,manageAbsenceLink,timeOut,pollingTime );
		waitForVisibilityClickAction(driver,manageAbsenceLinktwo,timeOut,pollingTime );
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//waitForElementToBeVisibleAndClickJS(driver,manageAbsenceLink,timeOut );
		try {
			Thread.sleep(12000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		//waitForElementToBeVisibleAndClickJS(driver,todayCellInByTheCalendarBy,timeOut); ----	For clicking the today cell in the calendar
        
       /* waitForElementPrsentWithFluentWait(driver, holidayCellInTheCalendarBy, timeOut, pollingTime);
		
         List<WebElement> holidayList = getList(driver,holidayCellInTheCalendarBy);
		
		int holidays = holidayList.size();
		System.out.println("Total number of Holidays :"+holidays);
		for(int i=0;i<holidays; i++) {
			
			String name = holidayList.get(i).getText();
			System.out.println(name);
		} */
		
		if(day.equalsIgnoreCase("monday")) {
			requestLeaveHolidayMondayS(driver,day,10,20,10,2);
		}
		if(day.equalsIgnoreCase("friday")) {
			requestLeaveHolidayFriday(driver,day,10,2,10,2);
		}
		if(day.equalsIgnoreCase("tuesday")) {
			requestLeaveWeekDay(driver,day,10,2,10,2);
		}
		if(day.equalsIgnoreCase("wednesday")) {
			requestLeaveWeekDay(driver,day,10,2,10,2);
		}
		if(day.equalsIgnoreCase("thursday")) {
			requestLeaveWeekDay(driver,day,10,2,10,2);
		}
   }


public static List<String> getHolidayDate(WebDriver driver, int timeOut, int pollingTime) {
	/*try {
		Thread.sleep(1000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	driver.findElement(By.xpath("//button[@data-automation-id='nextMonthButton']")).click();
	
	try {
		Thread.sleep(3000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}*/
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
	List<String>dateStrings= new ArrayList<String>();
	List<WebElement>holidayList = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//button[@data-automation-id='calendarMoreLink']")));
	
 // List<WebElement> holidayList = getList(driver,holidayCellInTheCalendarBy);
	System.out.println("waited for 3 seconds");
	int holidays = holidayList.size();
	System.out.println("Total number of Holidays :"+holidays);
	
	for(int i=0;i<holidays;i++) {
	  System.out.println("THE VALUE OF I IS "+ i);
	  try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	  WebElement element = holidayList.get(i);
	  waitAndClickElementByJS(driver,element,timeOut);
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//WebElement popupDateText = driver.findElement(By.xpath("//div[@data-automation-widget='wd-popup']//h3"));
		
		String dateString = returnTextWithFluentWait(driver,holidayPopUpText, timeOut, pollingTime);
		//System.out.println("Date is "+dateString);
		
		//System.out.println("It is a HOLIDAY");
		
		dateStrings.add(dateString);
		//System.out.println(dateString);	
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement holiday = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='WLSD']//span[@data-automation-id='calendarEntryLabel']")));
	    
	    String holidayValueString = holiday.getText();
		// leaveValue = returnTextWithFluentWait(driver,leaveValueBy,timeOut, pollingTime);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Value is "+holidayValueString);
		
		waitAndClickByJS(driver,closePopUpButton,timeOut);
		dateString =null;
		holidayValueString=null;
		}
	     

	return dateStrings;
		
	
  }

 public static void getLeave(WebDriver driver, String dateOfHoliday, String monthValue,int timeOut, int pollingTime ) {
	 
 }
//***************************************************REQUEST ABSENCE METHOD TWO FOR THE TEST SCENARIO ACCESSING THE HOLIDAY LIST***********************************************************

public static void requestAbsenceStepsTwo(WebDriver driver,int timeOut, int pollingTime, String searchValue,String proxyUser) {
	   try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		((JavascriptExecutor) driver).executeScript("location.reload()");
		
		System.out.println("Page is reloading");
		
		
		waitForElementPrsentWithFluentWait(driver,searchBy, timeOut, pollingTime);
		
		sendKeysByAction(driver,searchBy,searchValue);
		
		waitForVisibilityClickAction(driver,startProxyLinkBy,timeOut,pollingTime );
		
		waitForElementPrsentWithFluentWait(driver,proxySearchBy, timeOut, pollingTime);
		
		sendKeysByAction(driver,proxySearchBy,proxyUser);
		
		try {
			Thread.sleep(8000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		WebElement element = getElement(driver, proxyOkButtonBy);
		
		System.out.println(element.isDisplayed());
		waitForElementToBeVisibleAndClickJS(driver,proxyOkButtonBy,timeOut);
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		getTextWithFluentWait(driver,proxyGreetingBy, timeOut, pollingTime);
		
		getTextWithFluentWait(driver,onBehalf, timeOut, pollingTime);
		
		waitForVisibilityClickAction(driver,menuButtonBy,timeOut,pollingTime );
		
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		waitForElementToBeVisibleAndClickJS(driver,manageAbsenceLink,timeOut );
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		//waitForElementToBeVisibleAndClickJS(driver,todayCellInByTheCalendarBy,timeOut);-----to click the Today cell on the calendar---------------
     
		
	 List<String> valueStrings = getHolidayDate(driver, timeOut, pollingTime);
	 String monthString = getMonth(driver);
	 System.out.println("Month value for testing the scenario is ="+monthString);
	 int totalHolidays =valueStrings.size();
	 System.out.println("Total Holidays in this Month ="+totalHolidays);
		
			
		
			
			
		}
		
       public static void calendarMethodForLeaveRequest(WebDriver driver) {
    	   
    	  
    		   String text = "This is a test string.";
    		   String[] words = text.split("\\s+"); // Splits on one or more spaces
    		   for (String word : words) {
    		   System.out.println(word);
    		   }
    		   }
    	
    	   
       }


