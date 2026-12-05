package iscteiul.ista.blackbattleship.selenide129835.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object (com Page Factory do Selenide) da User Story 15: criar um torneio.
 */
public class UserStory15Page {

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

    @FindBy(xpath = "//span[contains(@class,'front') and contains(.,'Create tournament')]")
    private SelenideElement createTournamentButton;

    @FindBy(xpath = "//*[normalize-space(text())='Tournament creation']")
    private SelenideElement tournamentCreationTitle;

    @Step("Clicar em Create tournament")
    public void clickCreateTournament() {
        createTournamentButton.click();
    }

    @Step("Verificar que a página Tournament creation abriu")
    public void tournamentCreationPageShouldBeOpen() {
        tournamentCreationTitle.shouldBe(visible);
    }
}