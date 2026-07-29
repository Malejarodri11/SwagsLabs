package saucedemo.userinterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class CartPage {
    public static final Target SELECT_CAR =Target.the("cart button")
            .located(By.id("shopping_cart_container"));
    public static final Target SELECT_CHECKOUT =Target.the("cart button")
            .located(By.id("checkout"));
    public static final Target PRODUCTS =Target.the("cart button")
            .locatedBy(".shopping_cart_badge");

}
