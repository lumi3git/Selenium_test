# Selenium Automation Project

This project contains Selenium automation scripts for automating the [https://automationexercise.com](https://automationexercise.com) website.

## 📋 Prerequisites

- Java (JDK 17 or above)
- Eclipse IDE (or any Java IDE)
- Chrome browser installed
- [ChromeDriver](https://chromedriver.chromium.org/downloads) (version compatible with your Chrome browser)
- Selenium Java libraries (added to project build path)

## 📁 Project Structure

selenium/
├── src/
│ └── selenium/
│ ├── UserRegistration.java
│ ├── UserLogin.java
│ ├── ProductSearch.java
│ └── OpenWebsite.java
└── README.md

## ▶️ How to Run the Scripts

1. Open the project in Eclipse.
2. Ensure `chromedriver.exe` path is correctly set in each Java file:

```java
        System.setProperty("webdriver.chrome.driver","C:\\Users\\DELL\\Desktop\\selenium\\chromedriver-win64\\chromedriver.exe");

Right-click on the file (e.g., UserRegistration.java) → Run As → Java Application.


```
