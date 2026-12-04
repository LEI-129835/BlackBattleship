package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da User Story 13: "Como jogador, quero enviar mensagens no chat
 * da sala para comunicar com o adversário."
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory13}.
 */
public class UserStory13Test {

    private static final String MESSAGE = "Boa Sorte";

    private WebDriver driver;
    private UserStory13 page;

    /**
     * Abre o Chrome e prepara a página do jogo antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory13(driver);
    }

    /**
     * Fecha o browser depois de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Cenário: abrir o jogo, começar uma partida contra o robot, escrever uma
     * mensagem no chat e enviá-la. No fim, a mensagem deve estar visível no chat.
     */
    @Test
    @DisplayName("US13: enviar uma mensagem no chat da sala")
    public void userStory13() {
        page.open();
        page.acceptCookiesIfPresent();
        page.startGameAgainstRobot("Afonso129835");
        page.sendChatMessage(MESSAGE);

        assertTrue(page.isMessageDisplayed(MESSAGE),
                "A mensagem devia aparecer no chat depois de enviada");
    }
}
