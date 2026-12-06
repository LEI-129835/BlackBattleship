package iscteiul.ista.blackbattleship.selenide129857.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

/**
 * Classe base Page Object em Selenide com as ações comuns de arranque de partida no Papergames.
 */
public abstract class BaseBattleshipPage {

    protected final SelenideElement consentCookiesButton = $(".fc-cta-consent, button[aria-label='Consent'], button[aria-label='Autorizar']");
    protected final SelenideElement playVsRobotButton = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    protected final SelenideElement nicknameInput = $("ngb-modal-window input, .modal input, input[type='text']");
    protected final SelenideElement nicknameContinueButton = $x("//ngb-modal-window//app-juicy-button//button | //div[contains(@class,'modal')]//app-juicy-button//button | //button[contains(normalize-space(.), 'Continue')]");

    /**
     * Acede diretamente à página do jogo Battleship na plataforma Papergames.
     */
    @Step("Abrir a página do jogo Battleship")
    public void openBattleshipPage() {
        open("https://papergames.io/en/battleship");
    }

    /**
     * Aceita o modal de consentimento de cookies (GDPR), caso seja apresentado.
     */
    @Step("Aceitar modal de consentimento de cookies, se visível")
    public void acceptCookiesIfPresent() {
        try {
            consentCookiesButton.shouldBe(clickable, Duration.ofSeconds(4)).click();
        } catch (Throwable ignored) {
            // O modal de cookies não apareceu
        }
    }

    /**
     * Inicia uma nova partida contra o robot.
     */
    @Step("Clicar na opção para jogar contra o robot")
    public void startRobotMatch() {
        playVsRobotButton.shouldBe(clickable, Duration.ofSeconds(15)).click();
    }

    /**
     * Introduz o nickname e confirma no botão Continue do modal de identificação.
     *
     * @param nickname Nome de jogador a utilizar.
     */
    @Step("Introduzir nickname '{nickname}' e clicar em Continue")
    public void enterNickname(String nickname) {
        nicknameInput.shouldBe(visible, Duration.ofSeconds(15)).setValue(nickname);
        nicknameContinueButton.shouldBe(clickable, Duration.ofSeconds(15)).click();
    }
}