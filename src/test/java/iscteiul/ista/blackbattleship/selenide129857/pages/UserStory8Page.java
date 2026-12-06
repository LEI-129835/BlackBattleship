package iscteiul.ista.blackbattleship.selenide129857.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

/**
 * Page Object Class (Selenide) para a User Story 8:
 * Verificar se o temporizador de turno é apresentado ao jogador durante a partida.
 */
public class UserStory8Page extends BaseBattleshipPage {

    private final SelenideElement turnTimerElement = $("app-timer, .text-white > .ng-star-inserted > span:nth-child(1)");

    /**
     * Valida que o temporizador de turno está visível no ecrã.
     */
    @Step("Verificar que o temporizador de turno está visível")
    public void verifyTurnTimerIsVisible() {
        turnTimerElement.shouldBe(visible, Duration.ofSeconds(15));
    }
}