package iscteiul.ista.blackbattleship.selenide129857.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Selenide.$;

/**
 * Page Object Class (Selenide) para a User Story 7:
 * Verificar se cada disparo efetuado no tabuleiro adversário apresenta feedback visual (água ou acerto).
 */
public class UserStory7Page extends BaseBattleshipPage {

    private final SelenideElement opponentTargetCell = $("table[id^='board_ai'] tr:nth-child(6) td:nth-child(5)");
    private final SelenideElement opponentTargetCellCircle = $("table[id^='board_ai'] tr:nth-child(6) td:nth-child(5) .circle");

    /**
     * Efetua um disparo clicando numa célula do tabuleiro adversário.
     */
    @Step("Disparar numa célula do tabuleiro adversário")
    public void fireShotAtOpponentBoard() {
        opponentTargetCell.shouldBe(clickable, Duration.ofSeconds(15)).click();
    }

    /**
     * Valida que o marcador vazio da célula alvo desapareceu após o disparo.
     */
    @Step("Verificar que o feedback visual do disparo foi apresentado")
    public void verifyShotFeedbackDisplayed() {
        opponentTargetCellCircle.should(disappear, Duration.ofSeconds(15));
    }
}