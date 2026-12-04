package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da User Story 14: "Como jogador, quero consultar o ranking dos
 * melhores jogadores para me comparar com os outros."
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory14}.
 */
public class UserStory14Test {

    private WebDriver driver;
    private UserStory14 page;

    /**
     * Abre o Chrome e prepara a página do jogo antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory14(driver);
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
     * Cenário: abrir o jogo e clicar em "See all" por baixo do ranking. No fim,
     * deve estar aberta a página do ranking (endereço com "/en/t/").
     */
    @Test
    @DisplayName("US14: consultar o ranking completo com See all")
    public void userStory14() {
        page.open();
        page.acceptCookiesIfPresent();
        page.clickSeeAll();

        assertTrue(page.isRankingPageOpen(),
                "O endereço devia passar a conter " + UserStory14.RANKING_URL_PART);
    }
}
