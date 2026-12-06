package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * Page Test Class da User Story 16 (login).
 * <p>
 * As credenciais não ficam no código: são lidas das variáveis de ambiente
 * {@code PAPERGAMES_EMAIL}, {@code PAPERGAMES_PASSWORD} e
 * {@code PAPERGAMES_USERNAME}. Se não estiverem definidas, o teste é ignorado.
 */
public class UserStory16Test {

    private WebDriver driver;
    private UserStory16 page;

    private String email;
    private String password;
    private String username;

    /** Lê as credenciais, abre o browser em tamanho reduzido e a página do jogo. */
    @BeforeEach
    public void setUp() {
        email = System.getenv("PAPERGAMES_EMAIL");
        password = System.getenv("PAPERGAMES_PASSWORD");
        username = System.getenv("PAPERGAMES_USERNAME");
        assumeTrue(email != null && password != null && username != null,
                "Defina PAPERGAMES_EMAIL, PAPERGAMES_PASSWORD e PAPERGAMES_USERNAME para correr este teste.");

        driver = new ChromeDriver();
        // Janela pequena, como na gravação: o login fica no menu lateral.
        driver.manage().window().setSize(new Dimension(550, 691));

        page = new UserStory16(driver);
        page.open();
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Faz login e verifica que o nome do utilizador aparece no topo. */
    @Test
    @DisplayName("US16 - Login com email e password mostra o nome do utilizador")
    public void loginShowsUserName() throws InterruptedException {
        page.login(email, password);

        Thread.sleep(2000); // pausa para se ver o resultado, como faria um humano

        assertTrue(page.isUserNameVisible(), "O nome do utilizador não apareceu: o login falhou.");
        assertEquals(username, page.getUserName(), "O nome mostrado não é o do utilizador autenticado.");
    }
}
