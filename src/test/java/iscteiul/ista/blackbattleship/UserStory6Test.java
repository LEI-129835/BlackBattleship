
package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes da User Story 6.
 * Verifica se o jogador consegue disparar numa posição
 * do tabuleiro adversário durante uma partida.
 */
public class UserStory6Test {

    private WebDriver driver;
    private UserStory6 userStory6;

    /**
     * Inicializa o browser e abre a página do Battleship.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();

        driver.manage().window().setSize(
                new org.openqa.selenium.Dimension(816, 816)
        );

        driver.get("https://papergames.io/en/battleship");

        userStory6 = new UserStory6(driver);
    }

    /**
     * Fecha o browser depois da execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa um disparo numa posição do tabuleiro adversário.
     */
    @Test
    public void dispararNoTabuleiroAdversario() {

        userStory6.recusarConsentimentoSeAparecer();

        userStory6.iniciarPartidaContraRobot();

        userStory6.escolherNicknameSeNecessario("Pedra");

        userStory6.esperarTabuleiroAdversario();

        userStory6.disparar();

        assertTrue(
                driver.getCurrentUrl().contains("/en/r/"),
                "Não foi possível efetuar o disparo no tabuleiro adversário."
        );
    }
}
