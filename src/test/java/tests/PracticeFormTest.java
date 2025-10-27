package tests;

import pages.*;
import managers.DriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PracticeFormTest {
    private MainPage mainPage;
    private FormsPage formsPage;
    private PracticeFormPage practiceFormPage;

    @BeforeEach
    void setUp() {
        System.out.println("НАЧАЛО ТЕСТА");
        mainPage = new MainPage();
        DriverManager.sleep(2000);
    }

    @Test
    void testPracticeFormSubmissionAndReset() {
        try {
            // 1. Переход на Forms
            System.out.println("1.Переход на страницу Forms...");
            mainPage.clickFormsCard();
            formsPage = new FormsPage();
            DriverManager.sleep(2000);

            // 2. Открытие Practice Form
            System.out.println("2. Открытие Practice Form...");
            formsPage.clickPracticeForm();
            practiceFormPage = new PracticeFormPage();
            DriverManager.sleep(2000);

            // 3. Заполнение формы
            System.out.println("3. Заполнение формы...");
            practiceFormPage.fillFirstName("Вика");
            practiceFormPage.fillLastName("Падаван");
            practiceFormPage.fillEmail("scp@yahoo.com");
            practiceFormPage.selectGender("Female");
            practiceFormPage.fillMobileNumber("1234567890");
            practiceFormPage.fillCurrentAddress("Симферополь, ул. Тестовая, д. 123");
            practiceFormPage.selectHobby("Sports");
            DriverManager.sleep(2000);

            // 4. Проверка заполнения полей перед отправкой
            System.out.println("4. Проверка заполнения полей...");
            assertEquals("Вика", practiceFormPage.getFirstNameValue(), "Имя должно быть заполнено");
            assertEquals("Падаван", practiceFormPage.getLastNameValue(), "Фамилия должна быть заполнена");
            assertEquals("scp@yahoo.com", practiceFormPage.getEmailValue(), "Email должен быть заполнен");
            assertEquals("1234567890", practiceFormPage.getMobileValue(), "Телефон должен быть заполнен");
            assertEquals("Симферополь, ул. Тестовая, д. 123", practiceFormPage.getAddressValue(), "Адрес должен быть заполнен");
            System.out.println("Все поля заполнены корректно!");

            // 5. Отправка формы
            System.out.println("5. Отправка формы...");
            practiceFormPage.clickSubmit();

            // 6. Проверка успешной отправки
            System.out.println("6. Проверка успешной отправки...");
            assertTrue(practiceFormPage.isSuccessModalDisplayed(),
                    "Модальное окно успеха должно отображаться");

            String modalTitle = practiceFormPage.getSuccessModalTitle();
            assertEquals("Thanks for submitting the form", modalTitle,
                    "Заголовок модального окна должен быть корректным");
            System.out.println("Форма успешно отправлена! Заголовок: " + modalTitle);

            // 7. Закрытие модального окна
            System.out.println("7. Закрытие модального окна...");
            practiceFormPage.clickCloseModal();

            // 8. Проверка сброса формы
            System.out.println("8. Проверка сброса формы...");
            DriverManager.sleep(2000);

            assertTrue(practiceFormPage.isFormReset(),
                    "Форма должна быть полностью сброшена после закрытия модального окна");

            System.out.println("Форма полностью сброшена! Все проверки пройдены.");

        } catch (Exception e) {
            System.out.println("Ошибка в тесте: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    @AfterEach
    void tearDown() {
        System.out.println("ЗАВЕРШЕНИЕ ТЕСТА");
        if (practiceFormPage != null) {
            Object closeBrowser = practiceFormPage.closeBrowser;
            System.out.println("ТЕСТ ЗАВЕРШЕН!");
        }
    }
}