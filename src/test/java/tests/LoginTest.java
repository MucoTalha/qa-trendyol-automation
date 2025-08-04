package tests;

import base.BaseTest;

import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.time.Duration;

@Listeners({io.qameta.allure.testng.AllureTestNg.class, listeners.AllureScreenshotListener.class})
@Epic("Trendyol Automation")
@Feature("Sepet İşlemleri")
@Story("Login")
@Severity(SeverityLevel.CRITICAL)
@Test
public class LoginTest extends BaseTest {

    @Severity(SeverityLevel.CRITICAL)
    @Description("Giriş yapma işlemi kontrol edilir. ")
    @Test
    public void testLoginWithEmailAndPassword() {
        driver.get("https://www.trendyol.com/giris");

        WebElement emailInput = driver.findElement(By.id("login-email"));
        emailInput.sendKeys("muratsinmez06@gmail.com");

        WebElement passwordInput = driver.findElement(By.id("login-password-input"));
        passwordInput.sendKeys("Sehermurat1");

        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        // Giriş sonrası "account-navigation" yapısının gelmesini bekle
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement accountSection = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("div#accountNavigation") // login sonrası görünür
            ));

            System.out.println("✅ Giriş başarılı, kullanıcı menüsü bulundu.");
            Assert.assertTrue(accountSection.isDisplayed());
        } catch (Exception e) {
            System.out.println("❌ Giriş başarısız. 'accountNavigation' div'i görünmedi.");
            System.out.println("📄 Sayfa kaynağı:");
            System.out.println(driver.getPageSource());
            Assert.fail("Login işlemi görünür şekilde sonuçlanmadı.");
        }
    }
}
