package tests.day04_TestNG_Framework;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class C02_DependsOnMethods {
    /*
        dependsOnMethods temel olarak bir siralama yontemi degil
        method'larin calismasini birbirine baglamak icin kullanilan bir parametredir.

        Ornegin asagidaki kullanimla
        urunAramaTesti()'nin calismasi anasayfa testinin calisip passed olmasina baglanmistir
        eger anasayfa testi calismazsa veya calistigi halde failed olursa
        urunAramaTesti() HIC CALISMAZ ignore edilir

        ayni sekilde
        ilkUrunTesti()'nin calismasi urun arama testinin calisip passed olmasina baglanmistir
        eger urun arama testi calismazsa veya calistigi halde failed olursa
        ilkUrunTesti() HIC CALISMAZ ignore edilir

        Her ne kadar dependsOnMethods bir siralama yontemi olmasa da
        dolayli olarak siralama yapmamizi da saglar

        sira bir method'a geldiginde
        eger o method'un bagli oldugu diger test method'u henuz calismadiysa
        dependsOnMethod once bagli olunan method'un calismasini saglar
        ornegin;
        sadece urun arama testini calistirmak istedigimizde
        once onun bagli oldugu anasayfa testinin calismasini sagliyor,
        anasayfa testi calisip[ passed olduktan sonra urun arama testi calisiyor

        ancakkk bu sadece bagli olan testler 2 tane ise gecerlidir
        asagidaki ornekte sadece ilkUrunTesti'ni calistirmak isterseniz
        o urun arama testini,
        urun arama testi de anasayfa testini CALISTIRMAZ

        ve class "Test bulunamadi (no tests were found)" hatasi verir

     */

    WebDriver driver;

    @BeforeClass
    public void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass
    public void teardown(){
        driver.quit();
    }

    @Test
    public void anasayfaTesti(){
        // 1- testotomasyonu anasayfaya gidip
        driver.get("https://www.testotomasyonu.com");

        // url'in testotomasyonu icerdigini test edin

        String expectedUrlIcerik = "testotomasyonu";
        String actualUrl = driver.getCurrentUrl();

        Assert.assertTrue(actualUrl.contains(expectedUrlIcerik));

    }

    @Test (dependsOnMethods = "anasayfaTesti")
    public void urunAramaTesti(){
        // 2- phone icin arama yapip
        WebElement aramaKutusu = driver.findElement(By.id("global-search"));
        aramaKutusu.sendKeys("phone" + Keys.ENTER);

        // urun bulunabildigini test edin

        List<WebElement> bulunanUrunElementleriList =
                driver.findElements(By.xpath("//*[@*='prod-img']"));

        int actualBulunanUrunSayisi = bulunanUrunElementleriList.size();

        Assert.assertTrue(actualBulunanUrunSayisi>0);

    }

    @Test (dependsOnMethods = "urunAramaTesti")
    public void ilkUrunTesti(){
        // 3- ilk urunu tiklayip,
        driver.findElement(By.xpath("(//*[@*='prod-img'])[1]"))
                .click();

        // urun isminde case sensitive olmadan "phone" bulundugunu test edin

        String expectedIsimIcerik = "phone";
        String actualUrunIsmi = driver.findElement(By.xpath("//div[@class=' heading-sm mb-4']"))
                                .getText()
                                .toLowerCase();

        Assert.assertTrue(actualUrunIsmi.contains(expectedIsimIcerik));
    }

}
