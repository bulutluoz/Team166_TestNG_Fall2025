package tests.day04_TestNG_Framework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class C01_IlkTest {

    /*
        JUnit'de test method'larinin calisma sirasi ongorulemez ve belirlenemez
        TestNG'de ikisi de mumkun

        - Eger hic bir oncelik belirlenmezse
          TestNG method'lari isim sirasina gore calistirir

        - Eger onceligi kendiniz belirlemek isterseniz
          her method'a oncelik(priority) degeri atayabilirsiniz
          TestNG priority degerlerine bakip, kucukten buyuge dogru calistiracaktir
          * Eger priority degeri esit olan varsa
            esit olanlari isim sirasina gore duzenler
          * eger priority degeri yazilmazsa
            default deger olan 0 kabul edilir
            ve 0 degerine uygun siralamada calisir
     */

    @Test (priority = 5)
    public void testotomasyonuTesti() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // 1.method testotomasyonu anasayfaya gidin
        driver.get("https://www.testotomasyonu.com");
        Thread.sleep(2000);
        // title'in Test Otomasyonu icerdigini test edin
        String expectedTitleIcerik = "Test Otomasyonu";
        String actualTitle = driver.getTitle();

        Assert.assertTrue(actualTitle.contains(expectedTitleIcerik));

        driver.close();
    }

    @Test
    public void wisequarterTesti(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // 2.method wisequarter anasayfaya gidin
        driver.get("https://www.wisequarter.com");

        //  url'in wisequarter icerdigini test edin
        String expectedUrlIcerik = "wisequarter";
        String actualUrl = driver.getCurrentUrl();

        Assert.assertTrue(actualUrl.contains(expectedUrlIcerik));

        driver.quit();
    }

    @Test (priority = 49)
    public void jUnitTesti(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // 3.method junit.org adresine gidin
        driver.get("https://www.junit.org");

        //   url'in "https://junit.org/junit5/" oldugunu test edin
        String expectedUrl = "https://junit.org/";
        String actualUrl = driver.getCurrentUrl();

        Assert.assertEquals(actualUrl,expectedUrl);

        driver.quit();

    }
}
