// package SeleniumSpecific;

// import org.openqa.selenium.*;
// import org.openqa.selenium.chrome.ChromeDriver;
// import java.util.*;

// public class SeleniumCollectionsDemo {
//     public static void main(String[] args) {
//         // Set up WebDriver (Example: Chrome)
//         WebDriver driver = new ChromeDriver();
//         driver.get("https://example.com");

//         // ====== 1. List - Store browser names (ordered, allows duplicates) ======
//         List<String> browsers = new ArrayList<>();
//         browsers.add("Chrome");
//         browsers.add("Firefox");
//         browsers.add("Chrome"); // duplicate allowed
//         System.out.println("Browser List: " + browsers);

//         // ====== 2. Set - Store unique locators (no duplicates) ======
//         Set<By> uniqueLocators = new HashSet<>();
//         uniqueLocators.add(By.id("username"));
//         uniqueLocators.add(By.id("password"));
//         uniqueLocators.add(By.id("username")); // ignored (duplicate)
//         System.out.println("Unique Locators Count: " + uniqueLocators.size());

//         // ====== 3. Map - Store element names with their locators ======
//         Map<String, By> pageElements = new HashMap<>();
//         pageElements.put("Username Field", By.id("username"));
//         pageElements.put("Password Field", By.id("password"));
//         pageElements.put("Login Button", By.id("loginBtn"));

//         // Fetch element and interact
//         driver.findElement(pageElements.get("Username Field")).sendKeys("admin");
//         driver.findElement(pageElements.get("Password Field")).sendKeys("pass123");
//         driver.findElement(pageElements.get("Login Button")).click();

//         // ====== 4. Queue - Test execution order ======
//         Queue<String> testCases = new LinkedList<>();
//         testCases.add("Login Test");
//         testCases.add("Search Test");
//         testCases.add("Logout Test");

//         System.out.println("Test Execution Order:");
//         while (!testCases.isEmpty()) {
//             System.out.println("Executing: " + testCases.poll());
//         }

//         // ====== 5. List of WebElements - Capture dynamic list ======
//         List<WebElement> links = driver.findElements(By.tagName("a"));
//         System.out.println("Total Links Found: " + links.size());
//         for (WebElement link : links) {
//             System.out.println("Link Text: " + link.getText());
//         }

//         driver.quit();
//     }
// }
