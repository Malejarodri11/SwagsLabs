package saucedemo.userinterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class CheckoutInformation {
    public static final Target FIRST_NAME_FIELD =Target.the("cart button")
            .located(By.id("first-name"));
    public static final Target LAST_NAME_FIELD =Target.the("cart button")
            .located(By.id("last-name"));
    public static final Target POSTAL_CODE_FIELD =Target.the("cart button")
            .located(By.id("postal-code"));
    public static final Target CONTINUE_BUTTON =Target.the("cart button")
            .located(By.id("continue"));
    public static final Target FINISH_BUTTON =Target.the("cart button")
            .located(By.id("finish"));
    public static final Target SUCCESS_MESSAGE =Target.the("cart button")
            .located(By.id("checkout_complete_container"));
}
