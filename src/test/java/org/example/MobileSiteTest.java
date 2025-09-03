package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;
import java.util.Random;

public class MobileSiteTest {

    private void clickJS(WebDriver driver, WebElement element) throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true); arguments[0].click();", element);
        Thread.sleep(2000);
    }

    @Test
    public void testMobileRegistration_iPhoneX() throws InterruptedException {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("mobileEmulation", Map.of("deviceName", "iPhone X"));
        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get("https://1xbet-com.asia/ru?platform_type=mobile");
            Thread.sleep(4000);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            Random rnd = new Random();

            // 1. Кнопка ОК
            try {
                WebElement okBtn = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button//span[contains(text(),'Ок')]")));
                clickJS(driver, okBtn);
                System.out.println("✅ Кнопка 'ОК' нажата");
            } catch (Exception ignored) {}

            // 2. Регистрация
            WebElement regBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(@href,'/registration')]")));
            clickJS(driver, regBtn);
            System.out.println("✅ Кнопка 'Регистрация' нажата");

            // 3. В 1 клик
            WebElement fastReg = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("input[name='registration_tabs'][value='fast_reg']")));
            clickJS(driver, fastReg);
            System.out.println("✅ Выбран режим 'В 1 клик'");

            // 4. Ввод промокода
            try {
                WebElement promoInput = driver.findElement(By.cssSelector("input.ui-field__input"));
                String promo = String.format("%08d", rnd.nextInt(100_000_000));
                promoInput.sendKeys(promo);
                Thread.sleep(1500);
                System.out.println("✅ Промокод введён: " + promo);
            } catch (NoSuchElementException e) {
                System.out.println("⚠️ Поле для промокода не найдено!");
            }

            // 5. Открыть выбор бонуса
            try {
                WebElement bonusContainer = wait.until(ExpectedConditions.elementToBeClickable(
                        By.cssSelector("span.registration-bonus-choice__container")));
                clickJS(driver, bonusContainer);
                System.out.println("✅ Открыт выбор бонусов");
            } catch (Exception e) {
                System.out.println("⚠️ Контейнер бонусов не кликается");
            }

            // 6. Отказаться от бонусов (-1)
            try {
                WebElement bonusDecline = wait.until(ExpectedConditions.elementToBeClickable(
                        By.cssSelector("label.ui-bonus-select__label input[value='-1']")));
                clickJS(driver, bonusDecline);
                System.out.println("✅ Нажата кнопка 'Отказаться от бонусов'");
            } catch (Exception e) {
                System.out.println("⚠️ Кнопка 'Отказаться от бонусов' не найдена");
            }

            // 7. Принимать участие (0)
            try {
                WebElement bonusAccept = wait.until(ExpectedConditions.elementToBeClickable(
                        By.cssSelector("label.ui-bonus-select__label input[value='0']")));
                clickJS(driver, bonusAccept);
                System.out.println("✅ Нажата кнопка 'Принять участие'");
            } catch (Exception e) {
                System.out.println("⚠️ Кнопка 'Принять участие' не найдена");
            }

            // 8. Сохранить бонус
            try {
                WebElement saveBonus = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[.//span[contains(text(),'Сохранить')]]")));
                clickJS(driver, saveBonus);
                System.out.println("✅ Кнопка 'Сохранить' нажата");
            } catch (Exception e) {
                System.out.println("⚠️ Кнопка 'Сохранить' не найдена");
            }

            // 9. Зарегистрироваться
            WebElement regFinal = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[.//span[contains(text(),'Зарегистрироваться')]]")));
            clickJS(driver, regFinal);
            System.out.println("✅ Кнопка 'Зарегистрироваться' нажата");

            Thread.sleep(8000);

            // 10. Личный кабинет
            WebElement userPanel = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a.user-control-panel__button")));
            clickJS(driver, userPanel);
            System.out.println("✅ Открыт личный кабинет");

            // 11. Выход из аккаунта
            WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[.//span[contains(@class,'ico--exit')]]")));
            clickJS(driver, logoutBtn);
            System.out.println("✅ Нажата кнопка 'Выход из аккаунта'");

            // 12. Подтверждение выхода
            WebElement confirmLogout = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button//span[contains(text(),'Выйти')]")));
            clickJS(driver, confirmLogout);
            System.out.println("✅ Подтверждён выход из аккаунта");

            Thread.sleep(3000);

        } finally {
            // оставляем браузер открытым для проверки
            // driver.quit();
        }
    }
}
