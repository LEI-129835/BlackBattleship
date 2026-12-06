package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class da User Story 16 (login).
 * <p>
 * "Como utilizador, quero fazer login para guardar o meu progresso e perfil."
 * <p>
 * Reúne as operações que usam os localizadores CSS/XPath da página do
 * Battleship no papergames.io, numa janela de tamanho reduzido em que as
 * opções de conta ficam dentro do menu lateral (botão das três barras).
 */
public class UserStory16 {

    /** Endereço da página do Battleship. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Do not consent" da janela de cookies. */
    private static final By NO_CONSENT_BUTTON = By.xpath("//button[contains(., 'Do not consent')]");

    /** Localizadores possíveis do botão do menu lateral (três barras). */
    private static final List<By> MENU_BUTTON_CANDIDATES = List.of(
            By.xpath("//button[.//mat-icon[normalize-space()='menu']]"),
            By.cssSelector("button[aria-label*='menu' i]"),
            By.xpath("//span/button/span[3]/.."));

    /** Botão "Login" do menu lateral, que abre o formulário de login. */
    private static final By LOGIN_BUTTON = By.xpath("//button[contains(., 'Login')]");

    /** Campo do email no formulário de login. */
    private static final By EMAIL_FIELD = By.cssSelector("app-login-form input:not([type='password'])");

    /** Campo da password no formulário de login. */
    private static final By PASSWORD_FIELD = By.cssSelector("app-login-form input[type='password']");

    /** Nome do utilizador mostrado no topo depois do login. */
    private static final By USER_NAME_LABEL = By.cssSelector(".ms-2 > .text-truncate");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object.
     *
     * @param driver controlador do browser
     */
    public UserStory16(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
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
     * Abre o menu lateral (botão das três barras).
     *
     * @throws IllegalStateException se o botão do menu não for encontrado
     */
    public void openSideMenu() {
        for (By candidate : MENU_BUTTON_CANDIDATES) {
            List<WebElement> found = driver.findElements(candidate);
            for (WebElement button : found) {
                if (button.isDisplayed()) {
                    button.click();
                    return;
                }
            }
        }
        throw new IllegalStateException("Botão do menu lateral não encontrado.");
    }

    /** Clica em "Login" para abrir o formulário de login. */
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON)).click();
    }

    /**
     * Escreve o email no formulário de login.
     *
     * @param email email da conta
     */
    public void enterEmail(String email) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_FIELD));
        field.clear();
        field.sendKeys(email);
    }

    /**
     * Escreve a password e submete o formulário com Enter.
     *
     * @param password password da conta
     */
    public void enterPasswordAndSubmit(String password) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD));
        field.clear();
        field.sendKeys(password);
        field.sendKeys(org.openqa.selenium.Keys.ENTER);
    }

    /**
     * Executa o login completo a partir da página inicial.
     *
     * @param email    email da conta
     * @param password password da conta
     */
    public void login(String email, String password) {
        refuseConsentIfPresent();
        openSideMenu();
        clickLogin();
        enterEmail(email);
        enterPasswordAndSubmit(password);
    }

    /**
     * Indica se o nome do utilizador aparece no topo da página.
     *
     * @return {@code true} se a sessão foi iniciada
     */
    public boolean isUserNameVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(USER_NAME_LABEL)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Devolve o nome do utilizador mostrado no topo da página.
     *
     * @return nome mostrado
     */
    public String getUserName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(USER_NAME_LABEL)).getText().trim();
    }
}
