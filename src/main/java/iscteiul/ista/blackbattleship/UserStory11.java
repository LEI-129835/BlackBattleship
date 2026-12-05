package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a User Story 11:
 * Verificar a possibilidade de iniciar uma nova partida de seguida através da opção "Play again".
 */
public class UserStory11 {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final WebDriverWait matchEndWait;

    // Localizadores CSS/XPath
    private final By consentCookiesButton = By.cssSelector(".fc-cta-consent, button[aria-label='Consent'], button[aria-label='Autorizar']");
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By nicknameInput = By.cssSelector("ngb-modal-window input, .modal input, input[type='text']");
    private final By nicknameContinueButton = By.xpath("//ngb-modal-window//app-juicy-button//button | //div[contains(@class,'modal')]//app-juicy-button//button | //button[contains(normalize-space(.), 'Continue')]");
    private final By playAgainButton = By.xpath("//app-juicy-button//button[contains(normalize-space(.), 'Play again') or contains(normalize-space(.), 'Rematch')] | //app-game-over//app-juicy-button[1]//button");
    private final By gameBoardTable = By.cssSelector("table[id^='board_']");

    /**
     * Construtor da classe Page Object UserStory11.
     *
     * @param driver Instância ativa do WebDriver.
     */
    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // Espera prolongada (60s) para o turno expirar por timeout e surgir o botão Play again
        this.matchEndWait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    /**
     * Acede diretamente à página do jogo Battleship na plataforma Papergames.
     */
    public void openBattleshipPage() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Aceita o modal de consentimento de cookies (GDPR), caso seja apresentado.
     */
    public void acceptCookiesIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(4));
            WebElement consentBtn = shortWait.until(ExpectedConditions.elementToBeClickable(consentCookiesButton));
            consentBtn.click();
        } catch (Exception ignored) {
            // O modal de cookies não apareceu
        }
    }

    /**
     * Inicia a partida inicial contra o robot.
     */
    public void startRobotMatch() {
        WebElement robotBtn = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        robotBtn.click();
    }

    /**
     * Introduz um nickname e clica em Continue no modal de identificação.
     *
     * @param nickname Nome de jogador a utilizar.
     */
    public void enterNickname(String nickname) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));
        input.click();
        input.clear();
        input.sendKeys(nickname);

        WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(nicknameContinueButton));
        continueBtn.click();
    }

    /**
     * Aguarda pelo fim da partida e clica no botão "Play again" para iniciar novo jogo.
     */
    public void clickPlayAgainAfterMatchEnds() {
        WebElement againBtn = matchEndWait.until(ExpectedConditions.elementToBeClickable(playAgainButton));
        againBtn.click();
    }

    /**
     * Verifica se um novo tabuleiro de jogo está visível após clicar em "Play again".
     *
     * @return {@code true} se o tabuleiro da nova partida estiver visível; {@code false} caso contrário.
     */
    public boolean isNewMatchBoardReady() {
        WebElement board = wait.until(ExpectedConditions.visibilityOfElementLocated(gameBoardTable));
        return board.isDisplayed();
    }
}