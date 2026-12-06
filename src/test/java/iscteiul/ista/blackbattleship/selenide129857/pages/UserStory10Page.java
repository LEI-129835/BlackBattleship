package iscteiul.ista.blackbattleship.selenide129857.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

/**
 * Page Object Class (Selenide) para a User Story 10:
 * Verificar a apresentação do nível e da barra de progresso/recompensa no fim da partida.
 */
public class UserStory10Page extends BaseBattleshipPage {

    private final SelenideElement experienceProgressBar = $("app-experience-meter .progress-bar, .progress-bar");

    /**
     * Aguarda pelo término da partida e valida que a barra de experiência/nível está visível.
     */
    @Step("Aguardar fim da partida e verificar barra de nível e recompensa")
    public void verifyExperienceBarIsPresent() {
        experienceProgressBar.shouldBe(visible, Duration.ofSeconds(60));
    }
}