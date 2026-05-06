package com.fandom.eldenring;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EldenRing {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://eldenring.fandom.com/ru/wiki/Elden_Ring");
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String xpathResultMassage = "//*[@id=\"firstHeading\"]/span";
        WebElement resultMassage = driver.findElement(By.xpath(xpathResultMassage));
        String actualResultMassageText = resultMassage.getText();

        System.out.println(actualResultMassageText);
    }
}
