package pages;

import managers.DriverManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PracticeFormPage extends BasePage {

    // Personal Information
    @FindBy(id = "firstName")
    private WebElement firstNameField;

    @FindBy(id = "lastName")
    private WebElement lastNameField;

    @FindBy(id = "userEmail")
    private WebElement emailField;

    // Gender
    @FindBy(xpath = "//label[text()='Male']")
    private WebElement maleGenderLabel;

    @FindBy(xpath = "//label[text()='Female']")
    private WebElement femaleGenderLabel;

    @FindBy(xpath = "//label[text()='Other']")
    private WebElement otherGenderLabel;

    @FindBy(xpath = "//input[@value='Male']")
    private WebElement maleGenderRadio;

    @FindBy(xpath = "//input[@value='Female']")
    private WebElement femaleGenderRadio;

    @FindBy(xpath = "//input[@value='Other']")
    private WebElement otherGenderRadio;

    // Mobile
    @FindBy(id = "userNumber")
    private WebElement mobileNumberField;

    // Date of Birth
    @FindBy(id = "dateOfBirthInput")
    private WebElement dateOfBirthField;

    // Subjects
    @FindBy(id = "subjectsInput")
    private WebElement subjectsField;

    // Hobbies
    @FindBy(xpath = "//label[text()='Sports']")
    private WebElement sportsHobbyLabel;

    @FindBy(xpath = "//label[text()='Reading']")
    private WebElement readingHobbyLabel;

    @FindBy(xpath = "//label[text()='Music']")
    private WebElement musicHobbyLabel;

    @FindBy(xpath = "//input[@value='1']")
    private WebElement sportsHobbyCheckbox;

    @FindBy(xpath = "//input[@value='2']")
    private WebElement readingHobbyCheckbox;

    @FindBy(xpath = "//input[@value='3']")
    private WebElement musicHobbyCheckbox;

    // Picture
    @FindBy(id = "uploadPicture")
    private WebElement uploadPicture;

    // Address
    @FindBy(id = "currentAddress")
    private WebElement currentAddressField;

    // State and City (упрощенно)
    @FindBy(id = "state")
    private WebElement stateDropdown;

    @FindBy(id = "city")
    private WebElement cityDropdown;

    // Submit button
    @FindBy(id = "submit")
    private WebElement submitButton;

    // Success modal
    @FindBy(id = "example-modal-sizes-title-lg")
    private WebElement successModalTitle;

    @FindBy(id = "closeLargeModal")
    private WebElement closeModalButton;

    public PracticeFormPage() {
        super();
    }

    // Методы заполнения формы
    public void fillFirstName(String firstName) {
        fillField(firstNameField, firstName);
    }

    public void fillLastName(String lastName) {
        fillField(lastNameField, lastName);
    }

    public void fillEmail(String email) {
        fillField(emailField, email);
    }

    public void selectGender(String gender) {
        switch (gender.toLowerCase()) {
            case "male":
                clickElement(maleGenderLabel);
                break;
            case "female":
                clickElement(femaleGenderLabel);
                break;
            case "other":
                clickElement(otherGenderLabel);
                break;
        }
        System.out.println("Выбран пол: " + gender);
        DriverManager.sleep(1000);
    }

    public void fillMobileNumber(String mobile) {
        fillField(mobileNumberField, mobile);
    }

    public void fillDateOfBirth(String date) {
        fillField(dateOfBirthField, date);
    }

    public void fillSubjects(String subjects) {
        fillField(subjectsField, subjects);
    }

    public void fillCurrentAddress(String address) {
        fillField(currentAddressField, address);
    }

    public void selectHobby(String hobby) {
        switch (hobby.toLowerCase()) {
            case "sports":
                clickElement(sportsHobbyLabel);
                break;
            case "reading":
                clickElement(readingHobbyLabel);
                break;
            case "music":
                clickElement(musicHobbyLabel);
                break;
        }
        System.out.println("Выбрано хобби: " + hobby);
        DriverManager.sleep(1000);
    }

    public void uploadPicture(String filePath) {
        uploadPicture.sendKeys(filePath);
        System.out.println("Загружена картинка: " + filePath);
        DriverManager.sleep(1000);
    }

    public void clickSubmit() {
        System.out.println("Пытаемся нажать кнопку Submit...");
        clickWithScroll(submitButton);
        System.out.println("Кнопка Submit нажата");
        DriverManager.sleep(3000);
    }

    public void clickCloseModal() {
        System.out.println("Пытаемся закрыть модальное окно...");
        safeClick(closeModalButton);
        System.out.println("Модальное окно закрыто");
        DriverManager.sleep(2000);
    }

    // Методы проверки успешной отправки
    public boolean isSuccessModalDisplayed() {
        try {
            waitForVisibility(successModalTitle);
            boolean displayed = successModalTitle.isDisplayed();
            System.out.println("Модальное окно успеха отображается: " + displayed);
            return displayed;
        } catch (Exception e) {
            System.out.println("Модальное окно успеха не отображается");
            return false;
        }
    }

    public String getSuccessModalTitle() {
        return getElementText(successModalTitle);
    }

    // Методы проверки сброса формы
    public boolean isFormReset() {
        System.out.println("🔍 Проверяем сброс формы...");

        boolean firstNameEmpty = isFieldEmpty(firstNameField);
        boolean lastNameEmpty = isFieldEmpty(lastNameField);
        boolean emailEmpty = isFieldEmpty(emailField);
        boolean mobileEmpty = isFieldEmpty(mobileNumberField);
        boolean addressEmpty = isFieldEmpty(currentAddressField);
        boolean subjectsEmpty = isFieldEmpty(subjectsField);

        boolean noGenderSelected = !isCheckboxSelected(maleGenderRadio) &&
                !isCheckboxSelected(femaleGenderRadio) &&
                !isCheckboxSelected(otherGenderRadio);

        boolean noHobbiesSelected = !isCheckboxSelected(sportsHobbyCheckbox) &&
                !isCheckboxSelected(readingHobbyCheckbox) &&
                !isCheckboxSelected(musicHobbyCheckbox);

        boolean submitEnabled = isElementEnabled(submitButton);

        System.out.println("   - Имя пустое: " + firstNameEmpty);
        System.out.println("   - Фамилия пустая: " + lastNameEmpty);
        System.out.println("   - Email пустой: " + emailEmpty);
        System.out.println("   - Телефон пустой: " + mobileEmpty);
        System.out.println("   - Адрес пустой: " + addressEmpty);
        System.out.println("   - Предметы пустые: " + subjectsEmpty);
        System.out.println("   - Пол не выбран: " + noGenderSelected);
        System.out.println("   - Хобби не выбраны: " + noHobbiesSelected);
        System.out.println("   - Кнопка Submit доступна: " + submitEnabled);

        boolean formReset = firstNameEmpty && lastNameEmpty && emailEmpty &&
                mobileEmpty && addressEmpty && subjectsEmpty &&
                noGenderSelected && noHobbiesSelected && submitEnabled;

        System.out.println("Форма сброшена: " + formReset);
        return formReset;
    }

    // Геттеры для проверки значений полей
    public String getFirstNameValue() {
        return getFieldValue(firstNameField);
    }

    public String getLastNameValue() {
        return getFieldValue(lastNameField);
    }

    public String getEmailValue() {
        return getFieldValue(emailField);
    }

    public String getMobileValue() {
        return getFieldValue(mobileNumberField);
    }

    public String getAddressValue() {
        return getFieldValue(currentAddressField);
    }

    public String getSubjectsValue() {
        return getFieldValue(subjectsField);
    }

    public boolean isMaleGenderSelected() {
        return isCheckboxSelected(maleGenderRadio);
    }

    public boolean isFemaleGenderSelected() {
        return isCheckboxSelected(femaleGenderRadio);
    }

    public boolean isOtherGenderSelected() {
        return isCheckboxSelected(otherGenderRadio);
    }

    public boolean isSportsHobbySelected() {
        return isCheckboxSelected(sportsHobbyCheckbox);
    }

    public boolean isReadingHobbySelected() {
        return isCheckboxSelected(readingHobbyCheckbox);
    }

    public boolean isMusicHobbySelected() {
        return isCheckboxSelected(musicHobbyCheckbox);
    }

    public boolean isSubmitButtonEnabled() {
        return isElementEnabled(submitButton);
    }
}