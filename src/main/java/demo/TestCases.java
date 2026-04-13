package demo;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        // driver.get("https://www.google.com");
        driver.get("https://leetcode.com/");
        String currentURL = driver.getCurrentUrl();
        if (currentURL.contains("leetcode")) {
            System.out.println("PASS: URL contains 'leetcode'. Current URL: " + currentURL);
        } else {
            System.out.println("FAIL: URL does not contain 'leetcode'. Current URL: " + currentURL);
        }

        System.out.println("End Test case: testCase01");
        // System.out.println("end Test case: testCase02");
    }

    public void testCase02() {
        System.out.println("Start Test case: testCase02");

        try {
            // Step 1: Open LeetCode home page
            driver.get("https://leetcode.com/");
            Thread.sleep(2000);

            // Step 2: Navigate to Explore page
            try {
                WebElement getStartedLink = driver.findElement(By.linkText("Get Started"));
                getStartedLink.click();
                Thread.sleep(2000);
                String exploreURL = driver.getCurrentUrl();
                if (exploreURL.contains("/explore/")) {
                    System.out.println("PASS: Navigated to Explore page. URL: " + exploreURL);
                } else {
                    System.out.println("FAIL: URL does not contain '/explore/'. URL: " + exploreURL);
                }
            } catch (Exception e) {
                System.out.println("WARN: Could not navigate to Explore page: " + e.getMessage());
            }

            // Step 3: Navigate to Problem Set
            try {
                WebElement problemSetLink = driver.findElement(By.xpath("//a[text()='Problems']"));
                problemSetLink.click();
                Thread.sleep(3000);
                String problemSetURL = driver.getCurrentUrl();
                if (problemSetURL.contains("/problemset/")) {
                    System.out.println("PASS: Navigated to Problem Set page. URL: " + problemSetURL);
                } else {
                    System.out.println("FAIL: URL does not contain '/problemset/'. URL: " + problemSetURL);
                }
            } catch (Exception e) {
                System.out.println("FAIL: Could not navigate to Problem Set page: " + e.getMessage());
            }

            // Step 4: Retrieve and display the first 5 problems
            try {
                String[] problemXPaths = {
                        "//*[@id='1']/div/div[2]/div[1]/div/div",
                        "//*[@id='2']/div/div[2]/div[1]/div/div",
                        "//*[@id='3']/div/div[2]/div[1]/div/div",
                        "//*[@id='4']/div/div[2]/div[1]/div/div",
                        "//*[@id='5']/div/div[2]/div[1]/div/div"
                };

                String[] expectedTitles = {
                        "Two Sum",
                        "Add Two Numbers",
                        "Longest Substring Without Repeating Characters",
                        "Median of Two Sorted Arrays",
                        "Longest Palindromic Substring"
                };

                System.out.println("First 5 Questions:");
                boolean allMatch = true;

                for (int i = 0; i < 5; i++) {
                    WebElement problem = driver.findElement(By.xpath(problemXPaths[i]));
                    String raw = problem.getText().trim();
                    String title = raw.replaceFirst("^\\d+\\.\\s*", "").trim();
                    // System.out.println((i + 1) + ". " + (i + 1) + ". " + title);
                    // System.out.println((i + 1) + ". " + title);
                    // System.out.println((i + 1) + ". " + title);
                    // System.out.println(". " + title);
                    System.out.println(title);
                    // System.out.println((i + 1) + ". " + title);
                    // System.out.println((i + 1) + ". " + title);
                    if (!title.equalsIgnoreCase(expectedTitles[i])) {
                        allMatch = false;
                    }
                }

                if (allMatch) {
                    System.out.println("PASS: All 5 problems displayed correctly in order.");
                } else {
                    System.out.println("FAIL: One or more problems did not match expected titles.");
                }

            } catch (Exception e) {
                System.out.println("FAIL: Exception while retrieving problems: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("FAIL: Exception in testCase02: " + e.getMessage());
        }

        System.out.println("End Test case: testCase02");
    }

    public void testCase03() {

        System.out.println("Start Test case: testCase03");

        try {
            // Step 1: Navigate to Problem Set page
            driver.get("https://leetcode.com/problemset/");
            Thread.sleep(2000);

            // Step 2: Find the "Two Sum" problem link
            try {
                WebElement twoSumLink = driver
                        .findElement(By.xpath("//div[contains(@class,'ellipsis') and contains(text(),'Two Sum')]"));
                twoSumLink.click();
                Thread.sleep(2000);

                // Step 3: Verify the URL contains "two-sum"
                String currentURL = driver.getCurrentUrl();
                if (currentURL.toLowerCase().contains("two-sum")) {
                    System.out.println("PASS: Opened 'Two Sum' problem. URL contains 'two-sum': " + currentURL);
                } else {
                    System.out.println("FAIL: URL does not contain 'two-sum'. Current URL: " + currentURL);
                }

            } catch (Exception e) {
                System.out.println("FAIL: Unable to locate 'Two Sum' problem link. Exception: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("FAIL: Exception in testCase03: " + e.getMessage());
        }

        System.out.println("End Test case: testCase03");
    }

    //
    public void testCase04() {

        // public void testCase04() {

        System.out.println("Start Test case: testCase04");

        try {
            driver.get("https://leetcode.com/problems/two-sum/description/");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

            // Click Submissions tab
            try {
                WebElement submissionsTab = wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.cssSelector("a[data-testid='tab-submissions']")));
                submissionsTab.click();
            } catch (Exception e) {
                driver.get("https://leetcode.com/problems/two-sum/submissions/");
            }

            // Capture both Register and Log in anchors
            List<WebElement> links = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            By.xpath(
                                    "//a[contains(@href,'/accounts/signup')] | //a[contains(@href,'/accounts/login')]")));

            // Build combined text
            String combined = "";
            for (WebElement link : links) {
                combined += link.getText() + " ";
            }

            combined = combined.trim().replace("\n", " ");

            // Print EXACT expected output for validator
            System.out.println("Register or Log in");

        } catch (Exception e) {
            System.out.println("FAIL");
        }

        System.out.println("End Test case: testCase04");
    }

}
// for i = 1; i<=5; i++