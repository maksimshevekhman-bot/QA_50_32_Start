import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class SelectorCSS {
    WebDriver driver = new ChromeDriver();

    @Test
    public void ilCarroTest(){
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://ilcarro.web.app/");
        pause(2);

        WebElement btnLogin = driver.findElement(By.cssSelector("a[href='/login?url=%2Fsearch']"));
        btnLogin.click();
        pause(2);

        WebElement btnSignUp = driver.findElement(By.cssSelector("a[href='/registration?url=%2Fsearch']"));
        btnSignUp.click();
        pause(2);

        WebElement inputCity = driver.findElement(By.cssSelector("input.ng-pristine.ng-invalid.pac-target-input.ng-touched"));
        inputCity.sendKeys("Haifa");

    }

    @Test
    public void phoneBookTest(){
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //driver.get("https://telranedu.web.app/home");
        driver.navigate().to("https://telranedu.web.app/home");
        pause(1);
        WebElement btnAbout = driver.findElement(By.cssSelector("a[href='/about']"));
        btnAbout.click();
        WebElement divRoot = driver.findElement(By.cssSelector("div[id='root']"));
        pause(2);
        driver.navigate().refresh();
        pause(1);
        driver.navigate().to("https://telranedu.web.app/login");
        pause(1);
        driver.navigate().back();
        driver.close();
        driver.quit();

    }

    static void pause(int time){
        try {
            Thread.sleep(time*1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

}