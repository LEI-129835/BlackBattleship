package iscteiul.ista.blackbattleship.selenide129835.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object (com Page Factory do Selenide) da User Story 13: enviar uma mensagem no chat.
 */
public class UserStory13Page {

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

    @FindBy(xpath = "//span[contains(.,'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    @FindBy(xpath = "//form[.//textarea]//textarea")
    private SelenideElement chatInput;

    @FindBy(xpath = "//form[.//textarea]/button")
    private SelenideElement chatSendButton;

    @Step("Iniciar uma partida contra o robot")
    public void startGameAgainstRobot(String nickname) {
        playVsRobotButton.click();
        try {
            nicknameInput.shouldBe(visible, SHORT_TIMEOUT).setValue(nickname).pressEnter();
        } catch (AssertionError e) {
            // o site já conhece o nickname
        }
    }

    @Step("Escrever e enviar a mensagem no chat")
    public void sendChatMessage(String message) {
        chatInput.setValue(message);
        chatSendButton.click();
    }

    @Step("Verificar que a mensagem aparece no chat")
    public void messageShouldBeDisplayed(String message) {
        $x("//*[normalize-space(text())='" + message + "']").shouldBe(visible);
    }
}