package iscteiul.ista.blackbattleship.selenide130505.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object da janela de consentimento de dados.
 * A janela só aparece em algumas execuções, por isso
 * o método de recusa não falha quando ela não surge.
 */
public class ConsentDialog {

    @FindBy(xpath = "//button[contains(., 'Do not consent')]")
    private SelenideElement doNotConsentButton;

    /**
     * Recusa o consentimento, caso a janela apareça nos primeiros segundos.
     */
    public void declineIfShown() {
        try {
            doNotConsentButton.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (AssertionError e) {
            // A janela de consentimento não apareceu.
        }
    }
}
