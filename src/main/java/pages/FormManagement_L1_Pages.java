package pages;


import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;

public class FormManagement_L1_Pages extends StartupPage 
{
	public SoftAssert softAssert;
	
	
	  // navigation
    By switchTo = By.linkText("SwitchTo");
    By alerts = By.linkText("Alerts");
    By register = By.linkText("Register");

    // alert
    By alertButton = By.xpath("//button[@onclick='alertbox()']");

    // form fields
    By firstName = By.xpath("//input[@placeholder='First Name']");
    By lastName = By.xpath("//input[@placeholder='Last Name']");
    By address = By.xpath("//textarea[@ng-model='Adress']");
    By email = By.xpath("//input[@type='email']");
    By phone = By.xpath("//input[@type='tel']");

    // radio
    By male = By.xpath("//input[@value='Male']");
    By female = By.xpath("//input[@value='FeMale']");

    // checkbox
    By cricket = By.id("checkbox1");
    By movies = By.id("checkbox2");
    By hockey = By.id("checkbox3");

    // dropdowns
    By country = By.id("countries");
    By year = By.id("yearbox");
    By month = By.xpath("//select[@placeholder='Month']");
    By day = By.id("daybox");

	 
	//	Write all the required locators here
	/*
	 * Getting the page name
	 */	
	String pageName = this.getClass().getSimpleName();
	

	/*
	 * constructor Initialization
	 */	
	public FormManagement_L1_Pages(WebDriver driver) 
	{
		super(driver);
	}	
	private String safe(Map<String,String> map,String key){
	    if(map == null) return "";
	    if(map.get(key) == null) return "";
	    return map.get(key).trim();
	}
	 private void typeIfPresent(By locator, Map<String,String> data,String key){
	        String value = safe(data,key).trim();
	        if(!value.isEmpty()){
	            driver.findElement(locator).clear();
	            driver.findElement(locator).sendKeys(value);
	        }
	    }



	/**@Test1
	 * about this method validateTitleOfHomePage() 
	 * @param : null
	 * @description : get the title of the home page and validate
	 * @return : String
	 * @author : Yaksha
	 */
	public String validateTitleOfHomePage() throws Exception {
//		Write your logic here
		return driver.getTitle();
	}
	/**@Test2
	 * about this method clickOnSwitchToAlertandValidateTitlePage() 
	 * @param : null
	 * @description : click on the switch to alert and validate the title of this page
	 * @return : String
	 * @author : Yaksha
	 */
	public String  clickOnSwitchToAlertandValidateTitleOfPage() throws Exception {
//		Write your logic here
		 driver.findElement(switchTo).click();
	        driver.findElement(alerts).click();
	        return driver.getTitle();
		
	} 

	/**@Test3
	 * about this method handleAlertsPopupValidateAnAlertsPopup() 
	 * @param : null
	 * @description : click on the ButtonToDisplayAnAlertBox then control switch in to alert popup and get the alert message and validate
	 * @return : String
	 * @author : Yaksha
	 */

	public String handleAlertsPopupAndValidateTheTextInsideAnAlertsPopup() throws Exception {
//		Write your logic here
		driver.findElement(alertButton).click();

        Alert alert = driver.switchTo().alert();
        String text = alert.getText();
        alert.accept();

        return text;
		
	}

	/**@Test4
	 * about this method clickOnRegisterLinkandFillTheForms() 
	 * @param : Map<String, String>
	 * @description : Click on the register and fill data in all fields
	 * @return : boolean
	 * @author : Yaksha
	 */

	public boolean clickOnRegisterLinkandFillTheForms(Map<String, String> expectedData) throws Exception {

        driver.findElement(register).click();

        driver.findElement(firstName).sendKeys(safe(expectedData,"First Name"));
        driver.findElement(lastName).sendKeys(safe(expectedData,"Last Name"));
        driver.findElement(address).sendKeys(safe(expectedData,"Address"));
        driver.findElement(email).sendKeys(safe(expectedData,"Email address"));
        driver.findElement(phone).sendKeys(safe(expectedData,"Phone"));

        driver.findElement(male).click();
        driver.findElement(cricket).click();
        driver.findElement(movies).click();
        driver.findElement(hockey).click();

        return driver.findElement(hockey).isSelected();
    }

	/**@Test5
	 * about this method clickOnSelectCountryAndSelectEachCountry() 
	 * @param : null
	 * @description : refresh the page and click and country drop down and select all the country from the drop down
	 * @return : boolean
	 * @author : Yaksha
	 */
	
	public boolean clickOnSelectCountryAndSelectEachCountry() throws Exception {

	    driver.navigate().refresh();

	    ((JavascriptExecutor)driver).executeScript("window.scrollBy(0,500)");

	    String[] countries = {"Bangladesh","Denmark","Hong Kong","Australia"};

	    for(String c : countries)
	    {
	        driver.findElement(country).click();
	        driver.findElement(By.xpath("//option[text()='"+c+"']")).click();
	    }

	    return true;
	}

	/**@Test6
	 * about this method selectEachCountryOneByOneFromCountryDrpdownAndValidate() 
	 * @param : null
	 * @description : refresh the page and click on country dropdown then select Australia and get the value and validate it 
	 * @return : String
	 * @author : Yaksha
	 */

	public String selectAustraliaInCountryDrpdownAndValidate() throws Exception {

	    driver.navigate().refresh();
	    ((JavascriptExecutor)driver).executeScript("window.scrollBy(0,500)");

	    // open dropdown
	    WebElement dropdown = driver.findElement(By.xpath("//span[@role='combobox']"));
	    dropdown.click();

	    // type and select
	    WebElement search = driver.findElement(By.xpath("//input[@type='search']"));
	    search.sendKeys("Australia");
	    search.sendKeys(org.openqa.selenium.Keys.ENTER);

	    // get selected value from UI
	    String value = driver.findElement(By.xpath("//span[@role='combobox']//span")).getText();

	    return value.trim();
	}
	
	/**@Test7
	 * about this method checkUncheckCheckBoxAndValidateThatCheckBox() 
	 * @param : null
	 * @description : check all the check boxes and validate hockey check box is selected or not
	 * @return : boolean
	 * @author : Yaksha
	 */
	public boolean checkUncheckCheckBoxAndValidateThatCheckBox() throws Exception {
//		Write your logic here

        WebElement c = driver.findElement(cricket);
        WebElement m = driver.findElement(movies);
        WebElement h = driver.findElement(hockey);

        c.click(); c.click();
        m.click(); m.click();
        h.click(); h.click();

        c.click();
        m.click();
        h.click();

        return h.isSelected();
	}

	/**@Test8
	 * about this method selecteachRadioButtonvalidateEachRadioButtonoptionShouldBeSelectableAttime() 
	 * @param : null
	 * @description :  select each Radio Button validate Each Radio Button option Should Be selectable At time
	 * @return : boolean
	 * @author : Yaksha
	 */
	public boolean selectRadioButtonvalidateRadioButtonOptionIsSelectable() throws Exception {
//		Write your logic here	
		  WebElement m = driver.findElement(male);
	        WebElement f = driver.findElement(female);

	        m.click();
	        boolean first = m.isSelected() && !f.isSelected();

	        f.click();
	        boolean second = f.isSelected() && !m.isSelected();

	        return first && second;
	}
	


	/**@Test9
	 * about this method selectYearMonthDate() 
	 * @param : null
	 * @description : select year,month and date in the dropdown using select class
	 * @return : return true if select year dropdown is present, else false
	 * @author : Yaksha
	 */

	public boolean selectYearMonthDate() throws Exception {
//		Write your logic here

		Select y = new Select(driver.findElement(year));
        Select mo = new Select(driver.findElement(month));
        Select d = new Select(driver.findElement(day));

        y.selectByVisibleText("1996");
        mo.selectByVisibleText("June");
        d.selectByVisibleText("25");

        return driver.findElement(year).isDisplayed();
	}
}