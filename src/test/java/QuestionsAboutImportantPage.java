import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class QuestionsAboutImportantPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public QuestionsAboutImportantPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    private final By firstQuestion = By.id("accordion__heading-0");
    private final By firstAnswer   = By.id("accordion__panel-0");

    private final By secondQuestion = By.id("accordion__heading-1");
    private final By secondAnswer   = By.id("accordion__panel-1");

    private final By thirdQuestion = By.id("accordion__heading-2");
    private final By thirdAnswer   = By.id("accordion__panel-2");

    private final By fourthQuestion = By.id("accordion__heading-3");
    private final By fourthAnswer   = By.id("accordion__panel-3");

    private final By fifthQuestion = By.id("accordion__heading-4");
    private final By fifthAnswer   = By.id("accordion__panel-4");

    private final By sixthQuestion = By.id("accordion__heading-5");
    private final By sixthAnswer   = By.id("accordion__panel-5");

    private final By seventhQuestion = By.id("accordion__heading-6");
    private final By seventhAnswer   = By.id("accordion__panel-6");

    private final By eighthQuestion = By.id("accordion__heading-7");
    private final By eighthAnswer   = By.id("accordion__panel-7");

    private void scrollTo(By element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView();",
                driver.findElement(element)
        );
    }

    public void clickFirstQuestion() {
        scrollTo(firstQuestion);
        driver.findElement(firstQuestion).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstAnswer));
    }
    public String getFirstAnswerText() {
        return driver.findElement(firstAnswer).getText();
    }

    public void clickSecondQuestion() {
        scrollTo(secondQuestion);
        driver.findElement(secondQuestion).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(secondAnswer));
    }
    public String getSecondAnswerText() {
        return driver.findElement(secondAnswer).getText();
    }

    public void clickThirdQuestion() {
        scrollTo(thirdQuestion);
        driver.findElement(thirdQuestion).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(thirdAnswer));
    }
    public String getThirdAnswerText() {
        return driver.findElement(thirdAnswer).getText();
    }

    public void clickFourthQuestion() {
        scrollTo(fourthQuestion);
        driver.findElement(fourthQuestion).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(fourthAnswer));
    }
    public String getFourthAnswerText() {
        return driver.findElement(fourthAnswer).getText();
    }

    public void clickFifthQuestion() {
        scrollTo(fifthQuestion);
        driver.findElement(fifthQuestion).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(fifthAnswer));
    }
    public String getFifthAnswerText() {
        return driver.findElement(fifthAnswer).getText();
    }

    public void clickSixthQuestion() {
        scrollTo(sixthQuestion);
        driver.findElement(sixthQuestion).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(sixthAnswer));
    }
    public String getSixthAnswerText() {
        return driver.findElement(sixthAnswer).getText();
    }

    public void clickSeventhQuestion() {
        scrollTo(seventhQuestion);
        driver.findElement(seventhQuestion).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(seventhAnswer));
    }
    public String getSeventhAnswerText() {
        return driver.findElement(seventhAnswer).getText();
    }

    public void clickEighthQuestion() {
        scrollTo(eighthQuestion);
        driver.findElement(eighthQuestion).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(eighthAnswer));
    }
    public String getEighthAnswerText() {
        return driver.findElement(eighthAnswer).getText();
    }
}
