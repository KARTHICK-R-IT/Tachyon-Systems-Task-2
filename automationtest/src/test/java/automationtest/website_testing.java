package automationtest;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class website_testing {

    public static void main(String[] args) throws IOException, InterruptedException {

        // Launch Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open Amazon
        driver.get("https://www.amazon.in/");
        System.out.println("Amazon website opened");

        // Locators and Selenium methods
        System.out.println(" Locator Demonstrations ");
        driver.findElement(By.id("nav-logo-sprites"));
        System.out.println("Located by ID");
        driver.findElement(By.className("nav-line-1-container"));
        System.out.println("Located by Class Name");
        driver.findElement(By.linkText("Today's Deals"));
        System.out.println("Located by LinkText");
        driver.findElement(By.partialLinkText("Deals"));
        System.out.println("Located by Partial LinkText");

        // CSS Selectors
        System.out.println(" CSS Selector Demonstrations ");
        driver.findElement(By.cssSelector("#twotabsearchtextbox"));
        driver.findElement(By.cssSelector(".nav-logo-link"));
        driver.findElement(By.cssSelector("input[type='text']"));
        driver.findElement(By.cssSelector(".nav-a.nav-a-2"));
        driver.findElement(By.cssSelector("[id^='nav-']"));
        driver.findElement(By.cssSelector("[href*='bestsellers']"));
        System.out.println("CSS selectors demonstrated successfully.");

        // XPath examples
        System.out.println(" XPath Demonstrations ");
        driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
        driver.findElement(By.xpath("//a[text()='Mobiles']"));
        driver.findElement(By.xpath("//a[contains(@href,'bestsellers')]"));
        driver.findElement(By.xpath("//a[starts-with(@href,'/gp/bestsellers')]"));
        driver.findElement(By.xpath("//div[@id='nav-main']/descendant::a"));
        driver.findElement(By.xpath("//div[@id='nav-main']//ancestor::div"));
        driver.findElement(By.xpath("//div[@id='nav-main']//following::a"));
        driver.findElement(By.xpath("//div[@id='nav-main']//preceding::div"));
        System.out.println("XPath locators & axes demonstrated successfully");

        // Search for a product
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.clear();
        searchBox.sendKeys("wireless earphones");
        searchBox.sendKeys(Keys.ENTER);
        System.out.println("Searched for wireless earphones");

        // Wait for results
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("span.a-size-medium")));
        System.out.println("Search results loaded");

        // Switch to new tab
        Set<String> windowHandles = driver.getWindowHandles();
        List<String> tabs = new ArrayList<>(windowHandles);
        driver.switchTo().window(tabs.get(tabs.size() - 1));
        System.out.println("Switched to new product tab");

        // Scroll and add to cart
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 600);");
        Thread.sleep(2000);

        try {
            WebElement addToCartButton = driver.findElement(By.id("add-to-cart-button"));
            addToCartButton.click();
            System.out.println("Added to cart successfully");
        } catch (Exception e) {
            System.out.println("Add to cart not available for this product.");
        }

        // Navigate to cart
        driver.navigate().to("https://www.amazon.in/gp/cart/view.html");
        System.out.println("Navigated to Cart Page");

        // Check if Proceed to Buy is visible
        try {
            WebElement proceedBtn = driver.findElement(By.name("proceedToRetailCheckout"));
            if (proceedBtn.isDisplayed()) {
                System.out.println("Proceed to Buy button visible");
            }
        } catch (Exception e) {
            System.out.println("Proceed button not found (might require login).");
        }

        // Perform Actions demo (hover)
        System.out.println("Actions Class Demo");
        driver.navigate().back();
        Actions actions = new Actions(driver);
        WebElement accounts = driver.findElement(By.id("nav-link-accountList"));
        actions.moveToElement(accounts).perform();
        System.out.println("Hovered over Account & Lists menu");

        // Cookies demo
        System.out.println("Cookies Demo");
        Cookie cookie = new Cookie("TestCookie", "SeleniumDemo");
        driver.manage().addCookie(cookie);
        System.out.println("Cookie added: " + cookie);
        System.out.println("Total cookies: " + driver.manage().getCookies().size());

        // Navigate commands
        driver.navigate().back();
        driver.navigate().refresh();
        System.out.println("Navigation commands executed successfully");

        // JavaScript Executor examples
        js.executeScript("alert('Automation Test Running Successfully!');");
        Thread.sleep(2000);
        Alert alert = driver.switchTo().alert();
        alert.accept();
        System.out.println("JavaScript alert handled");

        // Open new window using Selenium 4 feature
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://www.selenium.dev/");
        System.out.println("Opened Selenium official website in new window");
        driver.close();

        // Switch back to main tab
        driver.switchTo().window(tabs.get(0));
        System.out.println("Switched back to Amazon tab");

        // Dropdown (Select class demo)
        driver.get("https://www.amazon.in/gp/css/homepage.html");
        System.out.println(" Select & Form Demo");
        try {
            WebElement dropdown = driver.findElement(By.id("searchDropdownBox"));
            Select select = new Select(dropdown);
            select.selectByIndex(2);
            System.out.println("Dropdown handled using Select class");
        } catch (Exception e) {
            System.out.println("Dropdown not available on this page.");
        }

        // Print page details
        System.out.println("Page Details");
        System.out.println("Title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Source Length: " + driver.getPageSource().length());

        // Example of multiple element handling
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        System.out.println("Total Links Found: " + allLinks.size());

        for (int i = 0; i < Math.min(allLinks.size(), 5); i++) {
            System.out.println("Link " + (i + 1) + ": " + allLinks.get(i).getAttribute("href"));
        }

        // End test
        System.out.println("Test Completed");
        System.out.println("Amazon Automation Test Finished Successfully");

        // Close browser
        driver.quit();
        System.out.println(" Browser closed. Test finished cleanly.");
    }
}
