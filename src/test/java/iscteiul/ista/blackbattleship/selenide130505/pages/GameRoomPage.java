package iscteiul.ista.blackbattleship.selenide130505.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object da sala de jogo (endereços com "/en/r/").
 * Permite esperar que a sala seja aberta e disparar
 * no tabuleiro do adversário.
 */
public class GameRoomPage {

    /** Parte do endereço que identifica uma sala de jogo. */
    private static final String ROOM_PATH = "/en/r/";

    @FindBy(css = ".hover")
    private SelenideElement opponentBoardCell;

    /**
     * Espera até 20 segundos que o browser entre numa sala de jogo.
     */
    public void waitUntilRoomIsOpen() {
        Wait().withTimeout(Duration.ofSeconds(20))
                .until(d -> url().contains(ROOM_PATH));
    }

    /**
     * Indica se o browser está numa sala de jogo.
     *
     * @return {@code true} se o endereço atual for de uma sala
     */
    public boolean isRoomOpen() {
        return url().contains(ROOM_PATH);
    }

    /**
     * Devolve o endereço atual da sala.
     *
     * @return endereço da sala
     */
    public String roomUrl() {
        return url();
    }

    /**
     * Espera que o tabuleiro do adversário esteja visível.
     */
    public void waitForOpponentBoard() {
        opponentBoardCell.shouldBe(visible);
    }

    /**
     * Dispara numa posição disponível do tabuleiro do adversário.
     */
    public void shoot() {
        opponentBoardCell.shouldBe(visible).click();
    }
}
