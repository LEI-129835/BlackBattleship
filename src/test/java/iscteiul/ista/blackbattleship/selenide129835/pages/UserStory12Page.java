package iscteiul.ista.blackbattleship.selenide129835.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object (com Page Factory do Selenide) da User Story 12: abortar uma
 * partida em curso.
 * <p>
 * Os elementos são declarados com {@code @FindBy} e inicializados por
 * {@code Selenide.page(UserStory12Page.class)}. O Selenide espera
 * automaticamente por cada elemento, por isso não há WebDriverWait.
 */
public class UserStory12Page {

    /** Endereço da página inicial do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    private static final Duration SHORT_TIMEOUT = Duration.ofSeconds(5);

    @FindBy(css = ".fc-cta-consent > .fc-button-label")
    private SelenideElement cookieConsentButton;

    @FindBy(xpath = "//span[contains(.,'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    @FindBy(xpath = "//button[contains(.,'Abort game')]")
    private SelenideElement abortGameButton;

    @FindBy(css = ".btn-danger")
    private SelenideElement confirmAbortButton;

    @FindBy(css = "mat-dialog-container")
    private SelenideElement confirmDialog;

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

    @Step("Iniciar uma partida contra o robot")
    public void startGameAgainstRobot(String nickname) {
        playVsRobotButton.click();
        try {
            nicknameInput.shouldBe(visible, SHORT_TIMEOUT).setValue(nickname).pressEnter();
        } catch (AssertionError e) {
            // o site já conhece o nickname
        }
    }

    @Step("Esperar que a partida comece (botão Abort game visível)")
    public void waitForGameToStart() {
        abortGameButton.shouldBe(visible);
    }

    @Step("Abortar a partida e confirmar")
    public void abortGame() {
        abortGameButton.click();
        confirmAbortButton.click();
    }

    @Step("Verificar que o aviso de confirmação fechou")
    public void confirmationDialogShouldBeClosed() {
        confirmDialog.shouldNotBe(visible, SHORT_TIMEOUT);
    }
}