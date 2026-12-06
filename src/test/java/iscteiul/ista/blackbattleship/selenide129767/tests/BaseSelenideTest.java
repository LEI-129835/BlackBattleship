package iscteiul.ista.blackbattleship.selenide129767.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Configuração comum aos testes Selenide do aluno 129767: Chrome numa janela
 * pequena (como nas gravações) e registo dos passos e screenshots no Allure.
 */
public abstract class BaseSelenideTest {

    /** Nickname usado nas partidas como convidado. */
    protected static final String NICKNAME = "Tester129767";

    @BeforeAll
    static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "550x691";
        Configuration.timeout = 30000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @AfterAll
    static void tearDownAll() {
        SelenideLogger.removeListener("AllureSelenide");
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}
