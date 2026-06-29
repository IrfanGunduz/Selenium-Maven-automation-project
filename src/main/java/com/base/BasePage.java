package com.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class BasePage {
    public static WebDriver driver;
    private final int WAIT_SECONDS = 10;

    public void setDriver(WebDriver driver){
        BasePage.driver = driver;
    }
    protected WebDriverWait getWait(){
        return new WebDriverWait(driver, Duration.ofSeconds(WAIT_SECONDS));
    }

    protected WebDriverWait getWait(int seconds){
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    protected WebElement find(By locator){
        return driver.findElement(locator);
    }

    protected WebElement waitForVisibility(By locator){
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForVisibility(By locator, int seconds){
        return getWait(seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickability(By locator, int seconds){
        return getWait(seconds).until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected boolean waitForInvisibility(By locator, int seconds){
        return getWait(seconds).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void waitForPageReady(int seconds){
        getWait(seconds).until(driver ->
                ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .equals("complete"));
    }

    protected WebElement waitForClickability(By locator){
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void set(By locator, String text){
        WebElement element = waitForClickability(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void click(By locator){
        WebElement element = waitForClickability(locator);

        try{
            element.click();
        }catch (org.openqa.selenium.ElementClickInterceptedException e){
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }
    protected void scrollToElement(By locator){
        WebElement element = waitForVisibility(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", element
        );
    }

    public static void delay(int milliseconds){
        try{
            Thread.sleep(milliseconds);
        }catch (InterruptedException exc){
            exc.printStackTrace();
        }
    }




}
