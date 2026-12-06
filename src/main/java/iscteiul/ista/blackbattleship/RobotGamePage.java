package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object base para as user stories jogadas contra o robot (US17 a US20).
 * <p>
 * Junta as operações comuns: abrir a página, recusar os cookies, começar uma
 * partida contra o robot como convidado e aceder à barra de armas e ao
 * tabuleiro do adversário.
 */
public class RobotGamePage {

    /** Endereço da página do Battleship. */
    public static final String URL = "https://papergames.io/en/battleship";

    /*
     * Cada arma é identificada pelo texto alternativo (alt) da sua imagem.
     * No HTML a barra está pela ordem inversa à que se vê no ecrã, por isso
     * não se usa a posição dos botões.
     */
    /** Explosão em cogumelo. */
    public static final String MUSHROOM = "nuclear-bomb";
    /** Salva de mísseis. */
    public static final String MISSILE_SALVO = "fragment-bomb";
    /** Bomba com radiação. */
    public static final String RADIATION_BOMB = "missile";
    /** Míssil normal. */
    public static final String NORMAL_MISSILE = "default";

    private static final By NO_CONSENT_BUTTON = By.xpath("//button[contains(., 'Do not consent')]");
    private static final By PLAY_VS_ROBOT_BUTTON = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private static final By NICKNAME_FIELD = By.cssSelector(".input-xl");
    private static final By CONTINUE_BUTTON = By.cssSelector(".p-3 > .btn");
    private static final By WEAPONS_BAR = By.id("player_weapons");
    private static final By MY_TURN_BANNER = By.xpath("//*[contains(text(), 'Attack your opponent')]");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * Cria o Page Object.
     *
     * @param driver controlador do browser
     */
    public RobotGamePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    /** Abre a página do Battleship. */
    public void open() {
        driver.get(URL);
    }

    /** Recusa os cookies, caso a janela de consentimento apareça. */
    public void refuseConsentIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(NO_CONSENT_BUTTON))
                    .click();
        } catch (TimeoutException e) {
            // A janela de consentimento não apareceu.
        }
    }

    /**
     * Começa uma partida contra o robot como convidado e espera pela barra de armas.
     *
     * @param nickname nickname do jogador convidado
     */
    public void startGameVsRobot(String nickname) {
        refuseConsentIfPresent();
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_VS_ROBOT_BUTTON)).click();
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_FIELD));
        field.clear();
        field.sendKeys(nickname);
        driver.findElement(CONTINUE_BUTTON).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(WEAPONS_BAR));
    }

    /**
     * Devolve o botão de uma arma da barra de armas.
     *
     * @param weapon arma (uma das constantes desta classe)
     * @return botão da arma
     */
    protected WebElement weaponButton(String weapon) {
        return driver.findElement(By.xpath("//div[@id='player_weapons']/button[img[@alt='" + weapon + "']]"));
    }

    /**
     * Escolhe uma arma na barra de armas.
     *
     * @param weapon arma (uma das constantes desta classe)
     */
    public void selectWeapon(String weapon) {
        wait.until(ExpectedConditions.elementToBeClickable(weaponButton(weapon))).click();
    }

    /**
     * Indica se uma arma está selecionada.
     *
     * @param weapon arma (uma das constantes desta classe)
     * @return {@code true} se a arma tem a marca de selecionada
     */
    public boolean isWeaponSelected(String weapon) {
        String classes = weaponButton(weapon).getAttribute("class");
        return classes != null && classes.contains("is-selected");
    }

    /**
     * Devolve o número de unidades que restam de uma arma especial.
     *
     * @param weapon arma especial (uma das constantes desta classe)
     * @return unidades restantes
     */
    public int getWeaponCount(String weapon) {
        WebElement badge = weaponButton(weapon).findElement(By.cssSelector(".badge"));
        String text = (String) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].textContent;", badge);
        return Integer.parseInt(text.trim());
    }

    /** Espera que seja a vez do jogador (aparece "Attack your opponent!"). */
    public void waitForMyTurn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(MY_TURN_BANNER));
    }

    /**
     * Devolve uma casa do tabuleiro do adversário (o robot), cujo id começa por "board_ai".
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return casa do tabuleiro do adversário
     */
    protected WebElement opponentCell(int row, int column) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("table[id^='board_ai'] .cell-" + row + "-" + column)));
    }

    /**
     * Devolve o conteúdo HTML de uma casa do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return HTML interior da casa
     */
    public String getCellHtml(int row, int column) {
        return opponentCell(row, column).getAttribute("innerHTML");
    }

    /**
     * Dispara a arma selecionada sobre uma casa do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     */
    public void shootAt(int row, int column) {
        waitForMyTurn();
        // Passa o rato por cima da casa (é aí que o site cria o alvo) e clica.
        new org.openqa.selenium.interactions.Actions(driver)
                .moveToElement(opponentCell(row, column))
                .pause(Duration.ofMillis(300))
                .click()
                .perform();
    }

    /**
     * Espera até que o conteúdo de uma casa deixe de ser igual ao indicado.
     *
     * @param row        linha (0 a 9)
     * @param column     coluna (0 a 9)
     * @param htmlBefore conteúdo da casa antes do tiro
     * @return {@code true} se a casa mudou em menos de 5 segundos
     */
    public boolean waitForCellToChange(int row, int column, String htmlBefore) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(d -> !getCellHtml(row, column).equals(htmlBefore));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
