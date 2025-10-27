package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import managers.DriverManager;

import java.time.Duration;

public class BasePage {
    public Object closeBrowser;
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void openDemoQAPage() {
        driver.get("https://demoqa.com");
        System.out.println("Открыта главная страница DemoQA");
        DriverManager.sleep(2000);
    }

    public void closeBrowser() {
        DriverManager.closeDriver();
        System.out.println("Браузер закрыт");
    }

    public void openNewTab(String url) {
        ((JavascriptExecutor) driver).executeScript("window.open('" + url + "', '_blank');");
        System.out.println("Открыта новая вкладка: " + url);
        DriverManager.sleep(1000);
    }

    public void fillField(WebElement element, String text) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.clear();
        element.sendKeys(text);
        System.out.println("Заполнено поле: " + text);
        DriverManager.sleep(1000);
    }

    public void clickElement(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        System.out.println("Клик по элементу");
        DriverManager.sleep(1000);
    }

    public void safeClick(WebElement element) {
        try {
            System.out.println("Пробуем обычный клик...");
            clickElement(element);
        } catch (Exception e) {
            System.out.println("Обычный клик не сработал, пробуем JavaScript клик...");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
            System.out.println("JavaScript клик выполнен");
            DriverManager.sleep(1000);
        }
    }

    public void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
        System.out.println("Прокрутили к элементу");
        DriverManager.sleep(1000);
    }

    public void clickWithScroll(WebElement element) {
        scrollToElement(element);
        safeClick(element);
    }

    public void waitForVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getElementText(WebElement element) {
        waitForVisibility(element);
        return element.getText();
    }

    public boolean isElementEnabled(WebElement element) {
        try {
            return element.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public String getFieldValue(WebElement element) {
        return element.getAttribute("value");
    }

    public boolean isCheckboxSelected(WebElement element) {
        return element.isSelected();
    }

    public boolean isFieldEmpty(WebElement element) {
        return getFieldValue(element).isEmpty();
    }
    public void close() {
        closeBrowser();  // Просто вызывает closeBrowser()
    }
}