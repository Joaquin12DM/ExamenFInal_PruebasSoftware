package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public ProfilePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    private WebElement getProfileTab() {
        try {
            return driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().text(\"Perfil\").className(\"android.widget.TextView\")"
                    )
            );
        } catch (Exception e) {
            return driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().resourceId(\"*:id/navigation_bar_item_icon_view\").instance(3)"
                    )
            );
        }
    }

    private WebElement getProfileTitle() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Perfil\").className(\"android.widget.TextView\")"
                )
        );
    }

    private WebElement getLogoutButtonInitial() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.Button\").instance(2)"
                )
        );
    }

    private WebElement getLogoutButtonConfirm() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.Button\").instance(1)"
                )
        );
    }

    private WebElement getUserEmail() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.TextView\").textMatches(\".*@.*\")"
                )
        );
    }


    public void clickProfileTab() {
        try {
            WebElement profileTab = wait.until(ExpectedConditions.elementToBeClickable(getProfileTab()));
            profileTab.click();
            Thread.sleep(1000);
        } catch (Exception e) {
            throw new RuntimeException("No se pudo hacer clic en el tab de Perfil", e);
        }
    }

    public void clickLogoutButton() {
        try {
            try {
                driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().className(\"android.widget.Button\").instance(2))"
                        )
                );
            } catch (Exception scrollEx) {
            }

            Thread.sleep(800);

            WebElement initialButton = wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.Button\").instance(2)"
                    )
            ));

            wait.until(ExpectedConditions.elementToBeClickable(initialButton));
            initialButton.click();

            Thread.sleep(1000);

            WebElement confirmButton = wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.Button\").instance(1)"
                    )
            ));

            wait.until(ExpectedConditions.elementToBeClickable(confirmButton));
            confirmButton.click();

            Thread.sleep(1000);

        } catch (Exception e) {
            throw new RuntimeException("No se pudo completar el proceso de cerrar sesión", e);
        }
    }

    // VALIDACIONES

    public boolean isProfilePageDisplayed() {
        try {
            try {
                WebElement emailElement = driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.TextView\").textMatches(\".*@.*\")"
                        )
                );
                return emailElement.isDisplayed();
            } catch (Exception e1) {
                try {
                    WebElement logoutBtn = driver.findElement(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(2)"
                            )
                    );
                    return logoutBtn.isDisplayed();
                } catch (Exception e2) {
                    try {
                        WebElement perfilText = driver.findElement(
                                AppiumBy.androidUIAutomator(
                                        "new UiSelector().className(\"android.widget.TextView\").textMatches(\".*[Pp]erfil.*\")"
                                )
                        );
                        return perfilText.isDisplayed();
                    } catch (Exception e3) {
                        return false;
                    }
                }
            }
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isUserEmailDisplayed() {
        try {
            return getUserEmail().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getUserEmailText() {
        try {
            wait.until(ExpectedConditions.visibilityOf(getUserEmail()));
            return getUserEmail().getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isLogoutButtonDisplayed() {
        try {
            return getLogoutButtonInitial().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

