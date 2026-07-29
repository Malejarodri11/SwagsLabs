package saucedemo.questions;

import net.serenitybdd.screenplay.Question;
import saucedemo.userinterfaces.CheckoutInformation;

public class CheckoutCompleted {
    public static Question<Boolean> succesMessageIsVisible() {
        return actor -> CheckoutInformation.SUCCESS_MESSAGE.resolveFor(actor).isVisible();
    }
}
