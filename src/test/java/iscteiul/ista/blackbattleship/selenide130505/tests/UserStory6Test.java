package iscteiul.ista.blackbattleship.selenide130505.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import iscteiul.ista.blackbattleship.selenide130505.pages.ConsentDialog;
import iscteiul.ista.blackbattleship.selenide130505.pages.GameRoomPage;
import iscteiul.ista.blackbattleship.selenide130505.pages.HomePage;
import iscteiul.ista.blackbattleship.selenide130505.pages.NicknameDialog;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Battleship Online")
@Feature("Jogar contra o robot")
public class UserStory6Test {

    private static final String ALLURE_LISTENER = "AllureSelenide";

    @BeforeEach
    void configurar() {
        Configuration.baseUrl = "https://papergames.io";
        Configuration.browser = "chrome";
        Configuration.browserSize = "816x816";
        Configuration.timeout = 20_000;
        SelenideLogger.addListener(ALLURE_LISTENER,
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @AfterEach
    void terminar() {
        SelenideLogger.removeListener(ALLURE_LISTENER);
        closeWebDriver();
    }

    @Test
    @Story("US6 - Disparar no tabuleiro do adversário")
    @DisplayName("US6: o jogador dispara numa posição do tabuleiro do robot")
    @Description("Inicia uma partida contra o robot, espera pelo tabuleiro do adversário, "
            + "dispara e verifica que a partida continua na sala de jogo.")
    void dispararNoAdversario() {
        open("/en/battleship");
        ConsentDialog consent = page(ConsentDialog.class);
        HomePage home = page(HomePage.class);
        NicknameDialog nickname = page(NicknameDialog.class);
        GameRoomPage room = page(GameRoomPage.class);

        consent.declineIfShown();
        home.startGameVsRobot();
        nickname.chooseNicknameIfAsked("Pedra");
        room.waitUntilRoomIsOpen();
        room.waitForOpponentBoard();
        room.shoot();

        assertTrue(room.isRoomOpen(), "Depois de disparar devia continuar na sala de jogo");
    }
}
