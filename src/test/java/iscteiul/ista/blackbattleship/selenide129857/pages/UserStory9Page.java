package iscteiul.ista.blackbattleship.selenide129857.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

/**
 * Page Object Class (Selenide) para a User Story 9:
 * Verificar a apresentação do vencedor e do resultado no fim da partida.
 */
public class UserStory9Page extends BaseBattleshipPage {

    private final SelenideElement matchResultContainer = $("app-game-over, .scrollable-flex, app-experience-meter");

    /**
     * Aguarda pelo término da partida por tempo e valida que o painel de resultado está visível.
     */
    @Step("Aguardar fim da partida e verificar painel de vencedor/resultado")
    public void verifyMatchResultIsDisplayed() {
        matchResultContainer.shouldBe(visible, Duration.ofSeconds(60));
    }
}