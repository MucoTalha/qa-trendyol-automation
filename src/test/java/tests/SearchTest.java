package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.List;

@Listeners({io.qameta.allure.testng.AllureTestNg.class, listeners.AllureScreenshotListener.class})
@Epic("Trendyol Automation")
@Feature("Sepet İşlemleri")
@Story("Ürün Arama")
public class SearchTest extends BaseTest {

    @Severity(SeverityLevel.CRITICAL)
    @Description("Arama kutusuna 'ayakkabı' yazıp ürün listesi geldi mi kontrol edilir.")
    @Test
    public void testProductSearch() {
        Allure.step("Trendyol ana sayfası açılıyor.");
        driver.get("https://www.trendyol.com");

        Allure.step("Varsa açılış pop-up'ı kapatılıyor.");
        try {
            driver.findElement(By.cssSelector("div[class*='modal-close']")).click();
        } catch (Exception ignored) {}

        Allure.step("Arama kutusuna 'ayakkabı' yazılıyor ve Enter'a basılıyor.");
        WebElement searchBox = driver.findElement(By.cssSelector("input[data-testid='suggestion']"));
        searchBox.sendKeys("ayakkabı", Keys.ENTER);

        Allure.step("Sonuç sayfası yüklenmesi için kısa süre bekleniyor.");
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}

        Allure.step("URL kontrolü ile arama sayfasının açıldığı doğrulanıyor.");
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/sr"), "❌ Arama sonucu sayfası açılmadı!");

        Allure.step("Ürün listesi kontrol ediliyor.");
        List<WebElement> productList = driver.findElements(By.cssSelector("[class*='prdct-cntnr'] [data-id]"));
        Assert.assertTrue(productList.size() > 0, "❌ Hiç ürün bulunamadı!");

        Allure.step("✅ Arama işlemi başarıyla tamamlandı.");
    }
}
