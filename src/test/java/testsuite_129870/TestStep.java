package testsuite_129870;

import com.codeborne.selenide.SelenideDriver;
import io.qameta.allure.Allure;

public final class TestStep {
    private static final String DELAY_PROPERTY = "papergames.step.delay.ms";
    private static final long DEFAULT_DELAY_MS = 2_000L;

    private TestStep() {
    }

    public static void showCaption(SelenideDriver browser, String caption) {
        Allure.step(caption);
        browser.executeJavaScript(
                "let label = document.getElementById('papergames-test-caption');"
                        + "if (!label) {"
                        + "  label = document.createElement('div');"
                        + "  label.id = 'papergames-test-caption';"
                        + "  label.style.cssText = 'position:fixed;top:16px;left:50%;transform:translateX(-50%);"
                        + "z-index:2147483647;background:#17212b;color:#fff;padding:12px 18px;border-radius:8px;"
                        + "font:600 16px/1.4 Arial,sans-serif;max-width:90vw;box-shadow:0 2px 12px #0006;"
                        + "pointer-events:none;text-align:center';"
                        + "  document.body.appendChild(label);"
                        + "}"
                        + "label.textContent = arguments[0];",
                caption);
    }

    public static void pauseForViewing() {
        long delay = Long.getLong(DELAY_PROPERTY, DEFAULT_DELAY_MS);
        if (delay < 0) {
            throw new IllegalArgumentException(DELAY_PROPERTY + " must not be negative");
        }
        try {
            Thread.sleep(delay);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while pausing between test steps", exception);
        }
    }
}
