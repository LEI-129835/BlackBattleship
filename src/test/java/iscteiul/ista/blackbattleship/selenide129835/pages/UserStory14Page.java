package iscteiul.ista.blackbattleship.selenide129835.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object (com Page Factory do Selenide) da User Story 14: consultar o ranking completo.
 */
public class UserStory14Page {

    /** Endereço da página inicial do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    private static final Duration SHORT_TIMEOUT = Duration.ofSeconds(5);

    @FindBy(css = ".fc-cta-consent > .fc-button-label")
    private SelenideElement cookieConsentButton;

    @Step("Abrir o jogo Battleship Online")
    public void openPage() {
        open(URL);
    }

    @Step("Aceitar o aviso de cookies, se aparecer")
    public void acceptCookiesIfPresent() {
        try {
            cookieConsentButton.shouldBe(visible, SHORT_TIMEOUT).click();
        } catch (AssertionError e) {
            // o aviso de cookies não apareceu
        }
    }

    @FindBy(linkText = "See all")
    private SelenideElement seeAllLink;

    @Step("Clicar em See all para ver o ranking completo")
    public void clickSeeAll() {
        seeAllLink.click();
    }

    @Step("Verificar que a página do ranking abriu")
    public void rankingPageShouldBeOpen() {
        webdriver().shouldHave(urlContaining("/en/t/"));
    }
}