package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit 5) para a User Story 9.
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 userStory9Page;

    /**
     * Configura a sessão do ChromeDriver antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1024, 923));
        userStory9Page = new UserStory9(driver);
    }

    /**
     * Verifica a apresentação do painel de resultado e vencedor após o término da partida por tempo.
     *
     * @throws InterruptedException Caso a pausa de simulação humana seja interrompida.
     */
    @Test
    public void testMatchResultIsDisplayed() throws InterruptedException {
        userStory9Page.openBattleshipPage();
        userStory9Page.acceptCookiesIfPresent();
        userStory9Page.startRobotMatch();
        userStory9Page.enterNickname("Player129857");

        // Não efetua jogadas para forçar o timeout do turno e validar o ecrã de resultado final
        assertTrue(userStory9Page.isMatchResultDisplayed(),
                "O painel com o resultado da partida deveria estar visível após o fim do jogo.");
    }

    /**
     * Fecha o navegador após a execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}