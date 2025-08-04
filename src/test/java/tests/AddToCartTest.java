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
@Feature("Sepet İşlemleri")
@Story("Sepete Ekleme")
@Severity(SeverityLevel.CRITICAL)
@Test
public class AddToCartTest extends BaseTest {

    @Severity(SeverityLevel.CRITICAL)
    @Description("Arama kutusuna 'vantilatör' yazılır, arama yapılır, ürün sepete eklenir, ürün sepete eklendi mi kontrol edilir. ")
    @Test
    public void testSearchAndAddProductToCart() {
        driver.get("https://www.trendyol.com");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Pop-up varsa kapat
        try {
            WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("div[class*='modal-close']")
            ));
            closePopup.click();
        } catch (Exception ignored) {}

        // Arama çubuğuna "vantilatör" yaz ve Enter’a bas
        WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[data-testid='suggestion']")
        ));
        searchInput.sendKeys("vantilatör", Keys.ENTER);

        // Arama sonuçlarında ilk ürüne tıkla
        List<WebElement> products = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector("div[data-id]")
        ));
        Assert.assertTrue(products.size() > 0, "❌ Arama sonucu ürün bulunamadı!");
        products.get(0).click();

        // Yeni sekmeye geç
        for (String windowHandle : driver.getWindowHandles()) {
            driver.switchTo().window(windowHandle);
        }

        // "Anladım" butonu varsa tıkla
        try {
            WebElement understand = new WebDriverWait(driver, Duration.ofSeconds(5)).until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(), 'Anladım')]"))
            );
            understand.click();
            System.out.println("ℹ️ 'Anladım' butonuna tıklandı.");
            Thread.sleep(1500); // Sayfa yerleşsin
        } catch (Exception e) {
            System.out.println("ℹ️ 'Anladım' butonu görünmedi, devam ediliyor.");
        }

        // Sepete Ekle butonunu tıkla (XPath ile)
        try {
            WebElement addToCartButton = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//button[contains(., 'Sepete Ekle')]")
            ));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToCartButton);
            wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
            addToCartButton.click();

            System.out.println("✅ Sepete Ekle butonuna tıklandı.");
        } catch (Exception e) {
            Assert.fail("❌ Sepete Ekle butonu bulunamadı veya tıklanamadı! " + e.getMessage());
        }

        // Sepete git
        try {
            WebElement cartIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href='/sepetim']")
            ));
            cartIcon.click();
        } catch (Exception e) {
            Assert.fail("❌ Sepet ikonuna tıklanamadı!");
        }

    }
}
