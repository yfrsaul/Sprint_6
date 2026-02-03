import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FaqTests {

    private WebDriver driver;
    private QuestionsAboutImportantPage faqPage;

    private static final String URL = "https://qa-scooter.praktikum-services.ru/";

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.get(URL);
        faqPage = new QuestionsAboutImportantPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    static Stream<Arguments> faqData() {
        return Stream.of(
                Arguments.of(1, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."),
                Arguments.of(2, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."),
                Arguments.of(3, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."),
                Arguments.of(4, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."),
                Arguments.of(5, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."),
                Arguments.of(6, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."),
                Arguments.of(7, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."),
                Arguments.of(8, "Да, обязательно. Всем самокатов! И Москве, и Московской области.")
        );
    }

    @ParameterizedTest
    @MethodSource("faqData")
    public void faqAnswerShouldBeCorrect(int questionNumber, String expectedAnswer) {

        clickQuestion(questionNumber);

        String actualAnswer = getAnswerText(questionNumber);

        assertEquals(expectedAnswer, actualAnswer, "Ответ не совпал у вопроса № " + questionNumber);
    }

    private void clickQuestion(int questionNumber) {
        switch (questionNumber) {
            case 1: faqPage.clickFirstQuestion(); break;
            case 2: faqPage.clickSecondQuestion(); break;
            case 3: faqPage.clickThirdQuestion(); break;
            case 4: faqPage.clickFourthQuestion(); break;
            case 5: faqPage.clickFifthQuestion(); break;
            case 6: faqPage.clickSixthQuestion(); break;
            case 7: faqPage.clickSeventhQuestion(); break;
            case 8: faqPage.clickEighthQuestion(); break;
            default: throw new IllegalArgumentException("Нет вопроса № " + questionNumber);
        }
    }

    private String getAnswerText(int questionNumber) {
        switch (questionNumber) {
            case 1: return faqPage.getFirstAnswerText();
            case 2: return faqPage.getSecondAnswerText();
            case 3: return faqPage.getThirdAnswerText();
            case 4: return faqPage.getFourthAnswerText();
            case 5: return faqPage.getFifthAnswerText();
            case 6: return faqPage.getSixthAnswerText();
            case 7: return faqPage.getSeventhAnswerText();
            case 8: return faqPage.getEighthAnswerText();
            default: throw new IllegalArgumentException("Нет вопроса № " + questionNumber);
        }
    }
}
