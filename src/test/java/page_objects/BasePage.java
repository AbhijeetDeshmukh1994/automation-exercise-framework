package page_objects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	
	    protected WebDriver driver;
	    protected WebDriverWait wait;
	    protected JavascriptExecutor js;
	    
	
	public BasePage (WebDriver driver) 
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));  // ✅ FIX: initialize wait
		PageFactory.initElements(driver, this);
	}
	
	public void hoverElement(WebElement element) {
	    Actions action = new Actions(driver);
	    action.moveToElement(element).perform();
	}
	
	public String getPageTitle() {
        return driver.getTitle();
    }
	
    //scroll down by pixcel
	public void scrollBy(int x, int y)
	{
		js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy("+ x +","+ y +")");
	}
	
	//scroll into element
	public void scrollToElement(WebElement element)
	{
		js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	
	
    protected WebElement waitForVisibility(WebElement el) {
        return wait.until(ExpectedConditions.visibilityOf(el));
    }

    protected WebElement waitForClickable(WebElement el) {
        return wait.until(ExpectedConditions.elementToBeClickable(el));
    }

    protected boolean waitForInvisibility(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    protected boolean isElementDisplayedSafe(WebElement el) {
        try {
            return el.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }
 // By locator + waitType ("visible" or "present")
    public String getElementText(By locator, String waitType) {
        WebElement element;
        if ("visible".equalsIgnoreCase(waitType)) {
            element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } 
        else if ("present".equalsIgnoreCase(waitType)) {
            element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } else {
            throw new IllegalArgumentException("Invalid waitType: " + waitType);
        }
        return element.getText().trim();
    }
    
    
    // Convenience: WebElement version using visibility (for stable elements)
    public String getElementText(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).getText().trim();
    }
}


    
    
    
    
    
    
    
    

	
	



