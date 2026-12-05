package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a User Story 7:
 * Verificar se cada disparo efetuado no tabuleiro adversário apresenta feedback visual (água ou acerto).
 */
public class UserStory7 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores CSS
    private final By consentCookiesButton = By.cssSelector(".fc-cta-consent, button[aria-label='Consent'], button[aria-label='Autorizar']");
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By nicknameInput = By.cssSelector("input[type='text'], input.form-control");
    private final By nicknameConfirmButton = By.cssSelector("button[type='submit'], app-juicy-button button");
    private final By targetCellCircle = By.cssSelector("table[id^='board_ai'] tr:nth-child(6) td:nth-child(5)");
    private final By shotFeedbackMarker = By.cssSelector(".hit, .miss, .particle");

    /**
     * Construtor da classe Page Object UserStory7.
     *
     * @param driver Instância ativa do WebDriver.
     */
    public UserStory7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Acede diretamente à página do jogo Battleship na plataforma Papergames.
     */
    public void openBattleshipPage() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Aceita o modal de consentimento de cookies (GDPR), caso este seja apresentado.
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
     * Inicia uma partida contra o robot.
     */
    public void startRobotMatch() {
        WebElement robotBtn = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        robotBtn.click();
    }

    /**
     * Introduz um nickname e confirma, caso o modal de identificação apareça antes da partida.
     *
     * @param nickname Nome de jogador a utilizar.
     */
    /**
     * Introduz um nickname e clica em Continue, caso o modal de identificação apareça antes da partida.
     *
     * @param nickname Nome de jogador a utilizar.
     */
    /**
     * Introduz um nickname e clica no botão Continue do modal de identificação.
     *
     * @param nickname Nome de jogador a utilizar.
     */
    public void enterNicknameIfPrompted(String nickname) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("ngb-modal-window input, .modal input, input[type='text']")
        ));
        input.click();
        input.clear();
        input.sendKeys(nickname);

        WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//ngb-modal-window//app-juicy-button//button | //div[contains(@class,'modal')]//app-juicy-button//button | //button[contains(normalize-space(.), 'Continue')]")
        ));
        continueBtn.click();
    }

    /**
     * Efetua um disparo clicando numa célula disponível do tabuleiro adversário.
     */
    public void fireShotAtOpponentBoard() {
        WebElement cell = wait.until(ExpectedConditions.elementToBeClickable(targetCellCircle));
        cell.click();
    }

    /**
     * Verifica se o indicador visual de resultado do disparo (acerto ou água) está presente no tabuleiro.
     *
     * @return {@code true} se o marcador de disparo estiver visível; {@code false} caso contrário.
     */
    /**
     * Verifica se a célula alvo mudou de estado após o disparo (deixou de ter o marcador vazio).
     *
     * @return {@code true} se o feedback visual do disparo for apresentado; {@code false} caso contrário.
     */
    /**
     * Verifica se a célula alvo no tabuleiro do adversário mudou de estado após o disparo.
     *
     * @return {@code true} se o feedback visual do disparo for apresentado; {@code false} caso contrário.
     */
    public boolean isShotFeedbackDisplayed() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("table[id^='board_ai'] tr:nth-child(6) td:nth-child(5) .circle")
        ));
    }
}