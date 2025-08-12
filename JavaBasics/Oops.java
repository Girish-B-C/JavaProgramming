package JavaBasics;
// Access specifiers

// They might ask how these affect your automation framework.

// public — accessible everywhere

// private — accessible only in the same class

// protected — accessible in same package + subclasses

// default — package-private


// 1. Encapsulation -Wrapping data & methods together in a class, restricting access via getters/setters
class User {
    private String username; // private variables
    private String password;

    // public getters/setters control access
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}

// 2. Abstraction - Hiding implementation details (abstract classes & interfaces).
abstract class Browser {
    abstract void launchBrowser();
    public void closeBrowser() {
        System.out.println("Closing browser...");
    }
}

// 3. Inheritance -One class acquiring properties & behaviors of another (extends keyword).
class ChromeBrowser extends Browser {
    // 4. Polymorphism: Method overriding
    @Override
    void launchBrowser() {
        System.out.println("Launching Chrome...");
    }
    
    // Compile-time Polymorphism (overloading) -Method overloading (compile-time) & method overriding (runtime).
    public void navigate(String url) {
        System.out.println("Navigating to: " + url);
    }
    public void navigate(String url, boolean incognito) {
        if (incognito) {
            System.out.println("Opening incognito mode and navigating to: " + url);
        } else {
            navigate(url);
        }
    }
}

// Main class to test everything
public class Oops {
    public static void main(String[] args) {
        // Encapsulation
        User user = new User();
        user.setUsername("testUser");
        user.setPassword("pass123");
        System.out.println("Username: " + user.getUsername());

        // Inheritance + Abstraction + Polymorphism
        Browser browser = new ChromeBrowser(); // Upcasting (runtime polymorphism)
        browser.launchBrowser();
        browser.closeBrowser();

        // Method overloading (compile-time polymorphism)
        ChromeBrowser cb = new ChromeBrowser();
        cb.navigate("https://example.com");
        cb.navigate("https://example.com", true);
    }
}
