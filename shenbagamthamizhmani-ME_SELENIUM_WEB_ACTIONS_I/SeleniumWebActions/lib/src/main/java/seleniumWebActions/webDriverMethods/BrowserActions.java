package seleniumWebActions.webDriverMethods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class BrowserActions {

	WebDriver driver = null;

	/**
	 * use this method to initialize the browser.
	 * 
	 */
	public void startBrowser() throws MalformedURLException {
		final DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setBrowserName(BrowserType.CHROME);
		driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);
	}

	/**
	 * use this method to open the url of an application
	 */
	public void openURL(String browserURL) {
		// TODO: Maximize the browser window
		System.out.println("Maximize Browser Window");
		driver.manage().window().maximize();
		


		// TODO: Open Web site denoted by "browserUrl"
		System.out.println("Opening URL"+ browserURL);
		driver.get(browserURL);

	}

	/**
	 * use this method to print the current url of web page.
	 */
	public String getCurrentUrl() {
		String currentUrl = driver.getCurrentUrl();

		// TODO : get the current page url
		currentUrl=driver.getCurrentUrl();

		return currentUrl;
	}

	/**
	 * use this method to get the title of a web site
	 * 
	 * @return
	 */
	public String getPageTitle() {
		String title = driver.getCurrentUrl();

		// TODO: get the title of web site
		title=driver.getTitle();

		return title;
	}

	/**
	 * use this method to get page source of current web page
	 * 
	 * @return
	 */
	public void getPageSource() {
		String pageSource = null;
		pageSource = driver.getPageSource();
		String strToMatch = "You need to enable JavaScript to run this app.";
		boolean isPresent = pageSource.contains(strToMatch);
		System.out.println("Text is Present in the Page Source : "+isPresent );
		//String pageSource = driver.getCurrentUrl();

		//if (pageSource.contains("You need to enable JavaScript to run this app.")) {
			//System.out.println("JavaScript warning found in page source.");
		//} else {
			//System.out.println("No JavaScript warning found in page source.");
		//}
	}

	/**
	 * use this method to close the current window of browser
	 */
	public void closeBrowser() {
		// Close the browser window
		System.out.println("Closing Browser Window");
		driver.close();
		//if (driver != null) {
			//driver.quit();
		//}
	}

	public void run() throws MalformedURLException {

		BrowserActions ba = new BrowserActions();
		
		// Call the method startBrowser
		ba.startBrowser();

		// Call the method openURL to open https://crio-qkart-frontend-qa.vercel.app/

		ba.openURL("https://crio-qkart-frontend-qa.vercel.app/");

		// Call the method getCurrentUrl and print the current url
		String currentPageURL = ba.getCurrentUrl();
		System.out.println("Current URL: " + currentPageURL);

		// call the method getPageSource
		ba.getPageSource();

		// Call the method getPageTitle and print the title
		String title = ba.getPageTitle();
		System.out.println("Page Title: " + title);

		// Call the methods closeBrowser
		ba.closeBrowser();
	}
}