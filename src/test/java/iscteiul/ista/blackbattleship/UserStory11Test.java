package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit 5) para a User Story 11.
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 userStory11Page;

    /**
     * Configura o WebDriver antes de executar o teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1024, 923));
        userStory11Page = new UserStory11(driver);
    }

    /**
     * Verifica que é possível iniciar uma nova partida de seguida usando a opção "Play again".
     *
     * @throws InterruptedException Caso a pausa de simulação humana seja interrompida.
     */
    @Test
    public void testPlayAgainStartsNewMatch() throws InterruptedException {
        userStory11Page.openBattleshipPage();
        userStory11Page.acceptCookiesIfPresent();
        Thread.sleep(1000);

        userStory11Page.startRobotMatch();
        userStory11Page.enterNickname("Player129857");

        // Aguarda o fim da primeira partida por tempo e clica em "Play again"
        userStory11Page.clickPlayAgainAfterMatchEnds();
        Thread.sleep(1500);

        assertTrue(userStory11Page.isNewMatchBoardReady(),
                "O tabuleiro de uma nova partida deveria estar visível após clicar em 'Play again'.");
    }

    /**
     * Encerra o navegador no fim do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}