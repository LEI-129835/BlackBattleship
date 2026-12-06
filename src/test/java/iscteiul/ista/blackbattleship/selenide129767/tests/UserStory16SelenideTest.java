package iscteiul.ista.blackbattleship.selenide129767.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide129767.pages.UserStory16Page;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * Teste de aceitação da User Story 16 ("Como utilizador, quero fazer login para
 * guardar o meu progresso e perfil"). As credenciais vêm das variáveis de
 * ambiente PAPERGAMES_EMAIL, PAPERGAMES_PASSWORD e PAPERGAMES_USERNAME.
 */
@Feature("Conta")
public class UserStory16SelenideTest extends BaseSelenideTest {

    @Test
    @Story("US16")
    @DisplayName("US16: login com email e password mostra o nome do utilizador")
    void userStory16() {
        String email = System.getenv("PAPERGAMES_EMAIL");
        String password = System.getenv("PAPERGAMES_PASSWORD");
        String username = System.getenv("PAPERGAMES_USERNAME");
        assumeTrue(email != null && password != null && username != null,
                "Defina PAPERGAMES_EMAIL, PAPERGAMES_PASSWORD e PAPERGAMES_USERNAME.");

        UserStory16Page home = page(UserStory16Page.class);
        home.openPage();
        home.refuseConsentIfPresent();
        home.openSideMenu();
        home.clickLogin();
        home.enterCredentials(email, password);

        home.userNameShouldBe(username);
    }
}
