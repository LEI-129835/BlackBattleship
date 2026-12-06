package iscteiul.ista.blackbattleship.selenide129767.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object base (Selenide + Page Factory) para as user stories jogadas contra
 * o robot (US17 a US20).
 * <p>
 * Os elementos fixos são declarados com {@code @FindBy} e inicializados por
 * {@code Selenide.page(...)}. As armas são identificadas pelo texto alternativo
 * da imagem, porque no HTML a barra está pela ordem inversa à do ecrã.
 */
public class RobotGameSelenidePage {

    /** Endereço da página do Battleship. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Explosão em cogumelo. */
    public static final String MUSHROOM = "nuclear-bomb";
    /** Salva de mísseis. */
    public static final String MISSILE_SALVO = "fragment-bomb";
    /** Bomba com radiação. */
    public static final String RADIATION_BOMB = "missile";
    /** Míssil normal. */
    public static final String NORMAL_MISSILE = "default";

    private static final Duration SHORT_TIMEOUT = Duration.ofSeconds(5);

    @FindBy(xpath = "//button[contains(., 'Do not consent')]")
    private SelenideElement noConsentButton;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement playVsRobotButton;

    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    @FindBy(css = ".p-3 > .btn")
    private SelenideElement continueButton;

    @FindBy(id = "player_weapons")
    private SelenideElement weaponsBar;

    @FindBy(xpath = "//*[contains(text(), 'Attack your opponent')]")
    private SelenideElement myTurnBanner;

    @Step("Abrir a página do Battleship")
    public void openPage() {
        open(URL);
    }

    @Step("Recusar os cookies, se a janela aparecer")
    public void refuseConsentIfPresent() {
        try {
            noConsentButton.shouldBe(visible, SHORT_TIMEOUT).click();
        } catch (AssertionError e) {
            // a janela de consentimento não apareceu
        }
    }

    @Step("Começar uma partida contra o robot com o nickname {nickname}")
    public void startGameVsRobot(String nickname) {
        refuseConsentIfPresent();
        playVsRobotButton.click();
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueButton.click();
        weaponsBar.shouldBe(visible);
    }

    /**
     * @param weapon arma (uma das constantes desta classe)
     * @return botão dessa arma na barra de armas
     */
    protected SelenideElement weaponButton(String weapon) {
        return $x("//div[@id='player_weapons']/button[img[@alt='" + weapon + "']]");
    }

    @Step("Escolher a arma {weapon}")
    public void selectWeapon(String weapon) {
        weaponButton(weapon).shouldBe(enabled).click();
    }

    @Step("Verificar que a arma {weapon} está selecionada")
    public void weaponShouldBeSelected(String weapon) {
        weaponButton(weapon).shouldHave(cssClass("is-selected"));
    }

    @Step("Verificar que a arma {weapon} não está selecionada")
    public void weaponShouldNotBeSelected(String weapon) {
        weaponButton(weapon).shouldNotHave(cssClass("is-selected"));
    }

    @Step("Ler as unidades restantes da arma {weapon}")
    public int weaponCount(String weapon) {
        String text = weaponButton(weapon).$(".badge").getAttribute("textContent");
        return Integer.parseInt(text.trim());
    }

    @Step("Verificar que a arma {weapon} fica com {expected} unidades")
    public void weaponCountShouldBe(String weapon, int expected) {
        // O site atualiza o contador uns instantes depois do tiro: o Selenide espera.
        weaponButton(weapon).$(".badge").shouldHave(attribute("textContent", String.valueOf(expected)));
    }

    @Step("Esperar pela vez do jogador")
    public void waitForMyTurn() {
        myTurnBanner.shouldBe(visible);
    }

    /**
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return casa do tabuleiro do robot
     */
    protected SelenideElement opponentCell(int row, int column) {
        return $("table[id^='board_ai'] .cell-" + row + "-" + column);
    }

    /**
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return conteúdo HTML atual da casa do tabuleiro do robot
     */
    public String cellHtml(int row, int column) {
        return opponentCell(row, column).getAttribute("innerHTML");
    }

    @Step("Disparar a arma selecionada sobre a casa ({row},{column})")
    public void shootAt(int row, int column) {
        waitForMyTurn();
        opponentCell(row, column).hover().click();
    }

    @Step("Verificar que a casa ({row},{column}) foi atingida")
    public void cellShouldBeHit(int row, int column, String htmlBefore) {
        opponentCell(row, column).shouldNotHave(attribute("innerHTML", htmlBefore), SHORT_TIMEOUT);
    }

    @Step("Verificar que a casa ({row},{column}) não foi atingida")
    public void cellShouldNotBeHit(int row, int column, String htmlBefore) {
        opponentCell(row, column).shouldHave(attribute("innerHTML", htmlBefore));
    }
}
