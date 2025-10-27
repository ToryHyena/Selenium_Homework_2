package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MainPage extends BasePage {

    @FindBy(xpath = "//div[@class='card-body']//h5[text()='Elements']")
    private WebElement elementsCard;

    @FindBy(xpath = "//div[@class='card-body']//h5[text()='Forms']")
    private WebElement formsCard;

    @FindBy(xpath = "//div[@class='card-body']//h5[text()='Alerts, Frame & Windows']")
    private WebElement alertsCard;

    @FindBy(xpath = "//div[@class='card-body']//h5[text()='Widgets']")
    private WebElement widgetsCard;

    @FindBy(xpath = "//div[@class='card-body']//h5[text()='Interactions']")
    private WebElement interactionsCard;

    public MainPage() {
        super();
        openDemoQAPage();
    }

    public void clickElementsCard() {
        System.out.println("Кликаем на Elements карточку...");
        clickWithScroll(elementsCard);
    }

    public void clickFormsCard() {
        System.out.println("Кликаем на Forms карточку...");
        clickWithScroll(formsCard);
    }

    public void clickAlertsCard() {
        System.out.println("Кликаем на Alerts карточку...");
        clickWithScroll(alertsCard);
    }

    public void clickWidgetsCard() {
        System.out.println("Кликаем на Widgets карточку...");
        clickWithScroll(widgetsCard);
    }

    public void clickInteractionsCard() {
        System.out.println("Кликаем на Interactions карточку...");
        clickWithScroll(interactionsCard);
    }
}