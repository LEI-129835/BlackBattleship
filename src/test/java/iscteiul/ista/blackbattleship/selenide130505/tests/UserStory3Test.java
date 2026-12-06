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
@Feature("Jogar com um amigo")
public class UserStory3Test {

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
    @Story("US3 - Criar uma sala para jogar com um amigo")
    @DisplayName("US3: o jogador cria uma sala e obtém o endereço para partilhar")
    @Description("Abre o site, recusa o consentimento, escolhe jogar com um amigo, "
            + "escolhe o nickname se for pedido e verifica o endereço da sala criada.")
    void criarSalaComAmigo() {
        open("/en/battleship");
        ConsentDialog consent = page(ConsentDialog.class);
        HomePage home = page(HomePage.class);
        NicknameDialog nickname = page(NicknameDialog.class);
        GameRoomPage room = page(GameRoomPage.class);

        consent.declineIfShown();
        home.startGameWithFriend();
        nickname.chooseNicknameIfAsked("Pedra");
        room.waitUntilRoomIsOpen();

        assertTrue(room.roomUrl().contains("/en/r/"),
                "O endereço da sala devia conter /en/r/ mas era " + room.roomUrl());
    }
}
