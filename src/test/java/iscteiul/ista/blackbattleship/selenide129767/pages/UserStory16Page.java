package iscteiul.ista.blackbattleship.selenide129767.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.SetValueOptions;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import io.qameta.allure.model.Parameter;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object (Selenide + Page Factory) da User Story 16: fazer login.
 * <p>
 * Numa janela pequena (550x691) as opções de conta ficam dentro do menu lateral.
 */
public class UserStory16Page {

    /** Endereço da página do Battleship. */
    public static final String URL = "https://papergames.io/en/battleship";

    private static final Duration SHORT_TIMEOUT = Duration.ofSeconds(5);

    @FindBy(xpath = "//button[contains(., 'Do not consent')]")
    private SelenideElement noConsentButton;

    @FindBy(xpath = "//button[contains(., 'Login')]")
    private SelenideElement loginButton;

    @FindBy(css = "app-login-form input:not([type='password'])")
    private SelenideElement emailInput;

    @FindBy(css = "app-login-form input[type='password']")
    private SelenideElement passwordInput;

    @FindBy(css = ".ms-2 > .text-truncate")
    private SelenideElement userNameLabel;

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

    @Step("Abrir o menu lateral (três barras)")
    public void openSideMenu() {
        ElementsCollection candidates = $$x("//button[.//mat-icon[normalize-space()='menu']]"
                + " | //span/button/span[3]/..");
        candidates.findBy(visible).click();
    }

    @Step("Clicar em Login")
    public void clickLogin() {
        loginButton.click();
    }

    /**
     * Escreve as credenciais sem as expor: os parâmetros ficam escondidos no
     * Allure e o Selenide regista os valores como sensíveis (aparecem mascarados).
     *
     * @param email    email da conta
     * @param password password da conta
     */
    @Step("Escrever o email e a password e submeter")
    public void enterCredentials(@Param(mode = Parameter.Mode.HIDDEN) String email,
                                 @Param(mode = Parameter.Mode.HIDDEN) String password) {
        emailInput.setValue(SetValueOptions.withText(email).sensitive());
        passwordInput.setValue(SetValueOptions.withText(password).sensitive()).pressEnter();
    }

    @Step("Verificar que o nome {username} aparece no topo")
    public void userNameShouldBe(String username) {
        userNameLabel.shouldBe(visible).shouldHave(exactText(username));
    }
}
