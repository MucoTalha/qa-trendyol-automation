package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.time.Duration;

@Listeners({io.qameta.allure.testng.AllureTestNg.class, listeners.AllureScreenshotListener.class})
@Epic("Trendyol Automation")
@Feature("Arama")
@Story("Geçersiz Anahtar Kelime")
@Severity(SeverityLevel.MINOR)
public class InvalidSearchTest extends BaseTest {

    @Test
    @Description("Anlamsız bir kelime ile arama yapılır, sonuçsuz sayfa kontrol edilir.")
    public void testInvalidSearchResult() {
        driver.get("https://www.trendyol.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Çerez bildirimi
        try {
            WebElement cookieReject = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Tümünü Reddet')]")));
            cookieReject.click();
        } catch (Exception ignored) {}

        // Arama kutusuna anlamsız kelime yaz
        WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[data-testid='suggestion']")));
        searchInput.sendKeys("xxyyzz!@#", Keys.ENTER);

        // "ürün bulunamadı" mesajını kontrol et
        try {
            WebElement noResultMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'ürün bulunamadı')]")));
            Assert.assertTrue(noResultMessage.isDisplayed(), "❌ Beklenen 'ürün bulunamadı' mesajı çıkmadı.");
            System.out.println("✅ Geçersiz arama sonucu doğru şekilde gösterildi.");
        } catch (Exception e) {
            Assert.fail("❌ 'Ürün bulunamadı' mesajı görünmedi. " + e.getMessage());
        }
    }
}
