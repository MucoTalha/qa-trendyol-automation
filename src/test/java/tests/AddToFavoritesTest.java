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
import java.util.List;

@Listeners({io.qameta.allure.testng.AllureTestNg.class, listeners.AllureScreenshotListener.class})
@Epic("Trendyol Automation")
@Feature("Favoriler")
@Story("Login Olmadan Favorilere Ekleme")
@Severity(SeverityLevel.NORMAL)
public class AddToFavoritesTest extends BaseTest {

    @Test
    @Description("Arama sonrası ürün favorilere eklenir, login uyarısı kontrol edilir.")
    public void testAddToFavoritesWithoutLogin() {
        driver.get("https://www.trendyol.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Çerez bildirimi
        try {
            WebElement cookieReject = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Tümünü Reddet')]")));
            cookieReject.click();
        } catch (Exception ignored) {}

        // Arama kutusuna "parfüm" yaz
        WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[data-testid='suggestion']")));
        searchInput.sendKeys("parfüm", Keys.ENTER);

        // Ürünleri bekle
        List<WebElement> products = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector("div[data-id]")));
        Assert.assertFalse(products.isEmpty(), "❌ Arama sonucu ürün bulunamadı!");

        // İlk ürünün favori (kalp) ikonuna tıkla
        try {
            WebElement favoriteButton = products.get(0).findElement(By.cssSelector("i.hearts-icon"));
            favoriteButton.click();
        } catch (Exception e) {
            Assert.fail("❌ Favori butonu tıklanamadı! " + e.getMessage());
        }

        // Giriş yap popup kontrolü
        try {
            WebElement loginPrompt = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'Giriş yap')]")));
            Assert.assertTrue(loginPrompt.isDisplayed(), "❌ Giriş yap popup'ı beklenmediği gibi görünmedi!");
            System.out.println("✅ Favorilere ekleme giriş popup'ı doğru şekilde gösterildi.");
        } catch (Exception e) {
            Assert.fail("❌ Giriş yap uyarısı çıkmadı! " + e.getMessage());
        }
    }
}
