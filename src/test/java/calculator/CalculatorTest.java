package calculator;

import io.appium.java_client.windows.WindowsDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class CalculatorTest {
    private static WindowsDriver driver;

    public static void main(String[] args) throws MalformedURLException, InterruptedException {

        // ---- Capabilities ----
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Windows");
        caps.setCapability("deviceName", "WindowsPC"); // sabit bir isim yeterli
        caps.setCapability("app", "Microsoft.WindowsCalculator_8wekyb3d8bbwe!App");

        // ---- Driver Başlat ----
        driver = new WindowsDriver(new URL("http://127.0.0.1:4723"), caps);

        Thread.sleep(2000); // uygulamanın açılması için bekleme
        runTest();
        driver.quit();
    }

    public static void runTest() {
        // 5 + 9 = 14 testi
        driver.findElement(By.name("Beş")).click();
        driver.findElement(By.name("Artı")).click();
        driver.findElement(By.name("Dokuz")).click();
        driver.findElement(By.name("Eşittir")).click();


        // Sonucu al
        WebElement result = driver.findElement(By.name("Ekran değeri 14"));
        String resultText = result.getText();
        System.out.println("Sonuç: " + resultText);

        if (resultText.contains("14")) {
            System.out.println("✅ Test geçti!");
        } else {
            System.out.println("❌ Test başarısız!");
        }
    }
}
