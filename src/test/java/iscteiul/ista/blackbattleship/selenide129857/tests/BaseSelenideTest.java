package iscteiul.ista.blackbattleship.selenide129857.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

/**
 * Configuração base para a bateria de testes Selenide com integração Allure Report.
 */
public abstract class BaseSelenideTest {

    @BeforeAll
    public static void globalSetup() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1024x923";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false));
    }

    @BeforeEach
    public void cleanState() {
        Selenide.open("about:blank");
    }

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}