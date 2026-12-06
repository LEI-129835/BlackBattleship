package iscteiul.ista.blackbattleship.selenide129857.pages;

import com.codeborne.selenide.ElementsCollection;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;

/**
 * Page Object Class (Selenide) para a User Story 11:
 * Verificar a possibilidade de iniciar uma nova partida através da opção "Play again".
 */
public class UserStory11Page extends BaseBattleshipPage {

    private final ElementsCollection playAgainButtons = $$x("//app-juicy-button//button[contains(normalize-space(.), 'Play again') or contains(normalize-space(.), 'Rematch')]");

    /**
     * Aguarda pelo fim da partida e clica no botão visível "Play again".
     */
    @Step("Aguardar fim da partida e clicar em 'Play again'")
    public void clickPlayAgainAfterMatchEnds() {
        playAgainButtons.filter(visible)
                .first()
                .shouldBe(clickable, Duration.ofSeconds(60))
                .click();
    }

    /**
     * Valida que o botão "Play again" desapareceu após iniciar a nova partida.
     */
    @Step("Verificar que a nova partida iniciou e o botão 'Play again' desapareceu")
    public void verifyNewMatchBoardReady() {
        playAgainButtons.filter(visible).shouldHave(size(0), Duration.ofSeconds(15));
    }
}