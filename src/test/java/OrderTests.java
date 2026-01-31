import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTests {

    private WebDriver driver;
    private OrderPage orderPage;

    private static final String URL = "https://qa-scooter.praktikum-services.ru/";

    private final By orderButtonHeader =
            By.xpath("//div[contains(@class,'Header_Nav')]//button[text()='Заказать']");

    private final By orderButtonOnPage =
            By.xpath("//div[contains(@class,'Home_FinishButton')]//button[text()='Заказать']");

    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        driver.get(URL);

        orderPage = new OrderPage(driver);
        orderPage.acceptCookies();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    static Stream<Arguments> userData() {
        return Stream.of(
                Arguments.of("Алекс", "Винокуров", "Москва", "Черкизовская", "+79987478936",
                        "29.01.2026", "сутки", "black", "Комментарий"),
                Arguments.of("Николай", "Карпенко", "Кукуя 79", "Лубянка", "+74397648903",
                        "30.01.2026", "двое суток", "grey", "Комментарий")
        );
    }

    @ParameterizedTest
    @MethodSource("userData")
    public void orderScooterFromHeaderTest(String firstName, String lastName, String address, String metro, String phone,
                                           String date, String rentPeriod, String color, String comment) {

        driver.findElement(orderButtonHeader).click();

        orderPage.fillFirstStep(firstName, lastName, address, metro, phone);
        orderPage.clickNext();

        orderPage.fillSecondStep(date, rentPeriod, color, comment);
        orderPage.clickOrder();
        orderPage.confirmOrder();

        String message = orderPage.getMessageAboutSuccessfulOrder();

        assertTrue(message.contains("Номер заказа"),
                "Нет фразы 'Номер заказа'. Сообщение: " + message);

        assertTrue(message.matches("(?s).*\\d+.*"),
                "Нет цифр (номера заказа). Сообщение: " + message);
    }

    @ParameterizedTest
    @MethodSource("userData")
    public void orderScooterFromPageTest(String firstName, String lastName, String address, String metro, String phone,
                                         String date, String rentPeriod, String color, String comment) {

        driver.findElement(orderButtonOnPage).click();

        orderPage.fillFirstStep(firstName, lastName, address, metro, phone);
        orderPage.clickNext();

        orderPage.fillSecondStep(date, rentPeriod, color, comment);
        orderPage.clickOrder();
        orderPage.confirmOrder();

        assertTrue(orderPage.getTitleOrderCompleted().startsWith("Заказ оформлен"),
                "Заголовок не начинается с 'Заказ оформлен'");
    }
}
