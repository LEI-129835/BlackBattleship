package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit 5) para a User Story 7.
 */
public class UserStory7Test {

    private WebDriver driver;
    private UserStory7 userStory7Page;

    /**
     * Inicializa o navegador Chrome, configura a dimensão da janela e instancia a Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1024, 923));
        userStory7Page = new UserStory7(driver);
    }

    /**
     * Testa se o disparo no tabuleiro adversário produz feedback visual (água ou navio atingido).
     *
     * @throws InterruptedException Caso a pausa de simulação humana seja interrompida.
     */
    @Test
    public void testShotFeedbackDisplayed() throws InterruptedException {
        userStory7Page.openBattleshipPage();
        userStory7Page.acceptCookiesIfPresent();
        Thread.sleep(1000);

        userStory7Page.startRobotMatch();
        userStory7Page.enterNicknameIfPrompted("Player129857");
        Thread.sleep(2000);

        userStory7Page.fireShotAtOpponentBoard();
        Thread.sleep(1000);

        assertTrue(userStory7Page.isShotFeedbackDisplayed(),
                "O marcador visual do disparo (acerto ou água) deveria estar visível após disparar.");
    }

    /**
     * Encerra a sessão do WebDriver após a execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}