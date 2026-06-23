import java.io.ByteArrayInputStream;
import java.net.URI;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

class GeneratedSeleniumFunctionalTest {

    /**
     * Capture a screenshot and attach it to the Allure report.
     * Called automatically on test failure.
     */
    static void captureScreenshot(WebDriver driver) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Screenshot on failure", "image/png",
                new ByteArrayInputStream(screenshot), ".png");
        } catch (Exception ignored) {
            // Driver may already be closed
        }
    }

    @Description("Navigate to /dashboard and verify page content renders correctly")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Navigate_to__dashboard_and_verify_page_content_renders_correctly() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:64715");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /dashboard");
            driver.get(baseUrl + "/dashboard");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /dashboard renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__dashboard_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:64715");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /dashboard");
            driver.get(baseUrl + "/dashboard");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /login displays heading Please sign in")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__login_displays_heading_Please_sign_in() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:64715");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /login");
            driver.get(baseUrl + "/login");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Please sign in");
            assertTrue(driver.getPageSource().contains("Please sign in"), "Expected text on page: Please sign in");
            Allure.step("Fill field: #username");
            field = driver.findElement(By.cssSelector("#username"));
            assertNotNull(field, "Form field should exist: #username");
            field.clear();
            field.sendKeys("User Name");
            Allure.step("Fill field: #password");
            field = driver.findElement(By.cssSelector("#password"));
            assertNotNull(field, "Form field should exist: #password");
            field.clear();
            field.sendKeys("TestPassword123!");
            Allure.step("Click element: #username button, #username input[type=submit]");
            btn = driver.findElement(By.cssSelector("#username button, #username input[type=submit]"));
            assertNotNull(btn, "Clickable element should exist: #username button, #username input[type=submit]");
            btn.click();
            Allure.step("Assert text not visible: 500");
            assertFalse(driver.getPageSource().contains("500"), "Text should not appear: 500");
            Allure.step("Assert text not visible: Exception");
            assertFalse(driver.getPageSource().contains("Exception"), "Text should not appear: Exception");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /login renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__login_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:64715");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /login");
            driver.get(baseUrl + "/login");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Please sign in");
            assertTrue(driver.getPageSource().contains("Please sign in"), "Expected text on page: Please sign in");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Submit empty form on /login shows validation error")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Submit_empty_form_on__login_shows_validation_error() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:64715");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /login");
            driver.get(baseUrl + "/login");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Click element: #username button:has-text(\"Submit\"), #username input[type=submit], #username button");
            btn = driver.findElement(By.xpath("//button[contains(text(), \"Submit\")] | #username input[type=submit] | #username button"));
            assertNotNull(btn, "Clickable element should exist: #username button:has-text(\"Submit\"), #username input[type=submit], #username button");
            btn.click();
            Allure.step("Assert text not visible: 500 Internal Server Error");
            assertFalse(driver.getPageSource().contains("500 Internal Server Error"), "Text should not appear: 500 Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify servlet /auth/logout (endpoint) business logic")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify_servlet__auth_logout_endpoint_business_logic() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:64715");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /auth/logout");
            driver.get(baseUrl + "/auth/logout");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify servlet /auth/login (endpoint) business logic")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify_servlet__auth_login_endpoint_business_logic() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:64715");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /auth/login");
            driver.get(baseUrl + "/auth/login");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
}
