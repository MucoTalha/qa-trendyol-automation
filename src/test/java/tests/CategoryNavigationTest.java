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
@Feature("Kategori Gezinme")
@Story("Elektronik Kategorisine Gitme")
@Severity(SeverityLevel.NORMAL)
public class CategoryNavigationTest extends BaseTest {

    @Test
    @Description("Anasayfadaki 'Elektronik' kategorisine tıklanır, yönlendirme kontrol edilir.")
    public void testElektronikKategoriyeGitme() {
        driver.get("https://www.trendyol.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Çerez popup'ı varsa kapat
        try {
            WebElement cookieReject = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Tümünü Reddet')]")));
            cookieReject.click();
            System.out.println("ℹ️ Çerez bildirimi kapatıldı.");
        } catch (Exception e) {
            System.out.println("ℹ️ Çerez bildirimi görünmedi.");
        }

        // Anladım popup'ı varsa kapat
        try {
            WebElement understand = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(), 'Anladım')]")));
            understand.click();
            System.out.println("ℹ️ 'Anladım' butonu tıklandı.");
        } catch (Exception e) {
            System.out.println("ℹ️ 'Anladım' butonu görünmedi.");
        }

        // 'Elektronik' kategorisine tıkla
        try {
            WebElement elektronikLink = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[@class='category-header navbar-first-cap' and normalize-space()='Elektronik']")));
            elektronikLink.click();
            System.out.println("✅ 'Elektronik' kategorisine tıklandı.");
        } catch (Exception e) {
            Assert.fail("❌ 'Elektronik' linki tıklanamadı! " + e.getMessage());
        }

        // Yönlendirme kontrolü
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("elektronik"),
                "❌ Elektronik sayfasına yönlenilemedi.");
        System.out.println("✅ Elektronik sayfası başarıyla açıldı.");
    }
}
