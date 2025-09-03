package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Random;

public class OpenSiteTest {

    @Test
    void registrationFlow() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.manage().window().maximize();
            driver.get("https://1xbet-com.asia/ru");

            // 1. Закрыть модальное окно
            WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button.modal__control.modal-control")));
            closeBtn.click();
            Thread.sleep(1000);

            // 2. Нажать "Пополнить"
            WebElement depositBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a.user-control-panel-payment")));
            depositBtn.click();
            Thread.sleep(1000);

            // 3. Нажать "Регистрация"
            WebElement regBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a.ui-button--theme-accent")));
            regBtn.click();
            Thread.sleep(1000);

            // 4. Выбрать "В 1 клик"
            WebElement oneClickTab = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("label.ui-tabs__tab input[value='fast_reg']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", oneClickTab);
            Thread.sleep(1000);

            // 5. Отказаться от бонусов
            WebElement noBonus = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("input[name='bonus'][value='-1']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", noBonus);
            Thread.sleep(1000);

            // 6. Выбрать бонус на спорт
            WebElement sportBonus = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("input[name='bonus'][value='0']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", sportBonus);
            Thread.sleep(1000);

            // 7. Ввести случайный промокод
            WebElement promoInput = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("input.ui-field__input")));
            String promoCode = String.valueOf(new Random().nextInt(90000000) + 10000000);
            promoInput.sendKeys(promoCode);
            Thread.sleep(1000);

            // 8. Нажать "Зарегистрироваться"
            WebElement regSubmit = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button.registration-field-submit")));
            regSubmit.click();
            Thread.sleep(3000);

            // 9. Нажать "Копировать"
            WebElement copyBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button.registration-success-copy-fields__button")));
            copyBtn.click();
            Thread.sleep(1000);

            // 10. Нажать "Сохранить в файл"
            WebElement saveFileBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(.,'Сохранить в файл')]")));
            saveFileBtn.click();
            Thread.sleep(1000);

            // 11. Нажать "Сохранить картинкой"
            WebElement saveImgBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'Сохранить картинкой')]")));
            saveImgBtn.click();
            Thread.sleep(1000);

            // 12. Ввести email
            WebElement emailInput = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("input[type='email']")));
            emailInput.sendKeys("bagdatjante11@mail.ru");
            Thread.sleep(1000);

            // 13. Нажать "Выслать на E-mail" (если кнопка активна)
            try {
                WebElement sendEmailBtn = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(.,'Выслать на E-mail')]")));
                if (sendEmailBtn.isEnabled()) {
                    sendEmailBtn.click();
                    Thread.sleep(1000);
                } else {
                    System.out.println("⚠️ Кнопка 'Выслать на E-mail' не активна");
                }
            } catch (Exception ignored) {
                System.out.println("⚠️ Кнопка 'Выслать на E-mail' не найдена");
            }

            // 14. Нажать "Пополнить счет"
            WebElement depositFinalBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'Пополнить счет')]")));
            depositFinalBtn.click();
            Thread.sleep(2000);

            // 15. Закрыть всплывающее окно
            WebElement closePopupBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button.modal__control.modal-control")));
            closePopupBtn.click();
            Thread.sleep(1000);

            // 16. Нажать "Выход"
            WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button.logout-button")));
            logoutBtn.click();
            Thread.sleep(1000);

            // 17. Подтвердить выход
            WebElement confirmLogoutBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'Выйти')]")));
            confirmLogoutBtn.click();
            Thread.sleep(2000);

            System.out.println("✅ Сценарий завершен. Промокод: " + promoCode);

            Thread.sleep(8000); // оставить браузер открытым для ручной проверки

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
