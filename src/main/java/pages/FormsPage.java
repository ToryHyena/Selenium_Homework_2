package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FormsPage extends BasePage {

    @FindBy(xpath = "//span[text()='Practice Form']")
    private WebElement practiceFormMenuItem;

    @FindBy(xpath = "//span[text()='Login Form']")
    private WebElement loginFormMenuItem;

    @FindBy(xpath = "//span[text()='Book Store Application']")
    private WebElement bookStoreMenuItem;

    public FormsPage() {
        super();
    }

    public void clickPracticeForm() {
        System.out.println("Открываем Practice Form...");
        clickWithScroll(practiceFormMenuItem);
    }

    public void clickLoginForm() {
        System.out.println("Открываем Login Form...");
        clickWithScroll(loginFormMenuItem);
    }

    public void clickBookStore() {
        System.out.println("Открываем Book Store...");
        clickWithScroll(bookStoreMenuItem);
    }
}