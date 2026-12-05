package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit 5) para a User Story 10.
 */
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 userStory10Page;

    /**
     * Inicializa o navegador Chrome e a respetiva Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1024, 923));
        userStory10Page = new UserStory10(driver);
    }

    /**
     * Testa a exibição do nível e barra de recompensa no final da partida (após timeout do turno).
     *
     * @throws InterruptedException Caso a pausa de simulação humana seja interrompida.
     */
    @Test
    public void testLevelAndRewardDisplayed() throws InterruptedException {
        userStory10Page.openBattleshipPage();
        userStory10Page.acceptCookiesIfPresent();
        Thread.sleep(1000);

        userStory10Page.startRobotMatch();
        userStory10Page.enterNickname("Player129857");

        // Aguarda automaticamente pelo fim da partida por tempo para validar a barra de XP/nível
        assertTrue(userStory10Page.isExperienceBarPresent(),
                "A barra de progresso de nível e recompensa deveria estar visível no fim da partida.");
    }

    /**
     * Encerra a instância do WebDriver.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}