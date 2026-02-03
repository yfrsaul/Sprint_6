import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(7));
    }

    private final By cookieButton = By.id("rcc-confirm-button");

    public void acceptCookies() {
        if (!driver.findElements(cookieButton).isEmpty()) {
            driver.findElement(cookieButton).click();
        }
    }


    private final By firstNameField = By.xpath("//input[@placeholder='* Имя']");
    private final By lastNameField = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroField = By.xpath("//input[@placeholder='* Станция метро']");
    private final By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    private final By nextButton = By.xpath("//button[text()='Далее']");

    private final By titleAboutRent = By.xpath("//div[text()='Про аренду']");


    private final By orderDateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By rentTimeField = By.xpath("//div[contains(@class, 'Dropdown-placeholder') and text()='* Срок аренды']");

    private final By blackColor = By.id("black");
    private final By greyColor = By.id("grey");

    private final By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");

    private final By orderButton = By.xpath("//div[contains(@class,'Order_Buttons')]//button[text()='Заказать']");


    private final By confirmTitle = By.xpath("//div[text()='Хотите оформить заказ?']");
    private final By yesButton = By.xpath("//button[text()='Да']");


    private final By titleOrderCompleted = By.xpath("//div[contains(@class,'Order_ModalHeader')]");
    private final By messageAboutSuccessfulOrder = By.xpath("//div[contains(@class, 'Order_Text__2broi')]");


    private final By datePickerMonth = By.cssSelector(".react-datepicker__current-month");

    private final By orderButtonHeader =
            By.xpath("//div[contains(@class,'Header_Nav')]//button[text()='Заказать']");

    private final By orderButtonOnPage =
            By.xpath("//div[contains(@class,'Home_FinishButton')]//button[text()='Заказать']");


    private By metroOptionByText(String metroName) {
        return By.xpath("//div[contains(@class,'select-search__select')]//div[text()='" + metroName + "']");
    }

    private By rentOptionByText(String optionText) {
        return By.xpath("//div[contains(@class,'Dropdown-option') and text()='" + optionText + "']");
    }

    public void fillFirstStep(String firstName, String lastName, String address, String metro, String phone) {
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(addressField).sendKeys(address);

        chooseMetro(metro);

        driver.findElement(phoneField).sendKeys(phone);
    }

    public void chooseMetro(String metroName) {
        driver.findElement(metroField).click();
        driver.findElement(metroField).sendKeys(metroName);

        wait.until(ExpectedConditions.visibilityOfElementLocated(metroOptionByText(metroName)));
        driver.findElement(metroOptionByText(metroName)).click();
    }

    public void clickNext() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(titleAboutRent));
    }


    public void fillSecondStep(String date, String rentPeriod, String color, String comment) {

        driver.findElement(orderDateField).click();
        driver.findElement(orderDateField).sendKeys(date);

        driver.findElement(orderDateField).sendKeys(Keys.ENTER);
        driver.findElement(titleAboutRent).click();

        if (!driver.findElements(datePickerMonth).isEmpty()) {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(datePickerMonth));
        }

        wait.until(ExpectedConditions.elementToBeClickable(rentTimeField)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(rentOptionByText(rentPeriod)));
        driver.findElement(rentOptionByText(rentPeriod)).click();

        chooseColor(color);

        driver.findElement(commentField).sendKeys(comment);
    }

    public void chooseColor(String color) {
        if ("black".equalsIgnoreCase(color)) {
            driver.findElement(blackColor).click();
        } else if ("grey".equalsIgnoreCase(color)) {
            driver.findElement(greyColor).click();
        }
    }

    public void clickOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(orderButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmTitle));
    }

    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(yesButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(messageAboutSuccessfulOrder));
    }

    public String getTitleOrderCompleted() {
        return driver.findElement(titleOrderCompleted).getText();
    }

    public String getMessageAboutSuccessfulOrder() {
        return driver.findElement(messageAboutSuccessfulOrder).getText();
    }

    public void clickOrderFromHeader() {
        driver.findElement(orderButtonHeader).click();
    }

    public void clickOrderFromPageBottom() {
        driver.findElement(orderButtonOnPage).click();
    }
}
