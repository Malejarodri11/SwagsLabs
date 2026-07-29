package saucedemo.userinterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class InventoryPage {
    public static final Target ADD_TO_CART_SHIRT_BUTTON = Target.the("addcart button")
            .located(By.id("add-to-cart-sauce-labs-bolt-t-shirt"));
    public static final Target ADD_TO_CART_SWEATER_BUTTON = Target.the("addcart button")
            .located(By.id("add-to-cart-test.allthethings()-t-shirt-(red)"));
    public static final Target ADD_TO_CART_JACKET_BUTTON = Target.the("addcart button")
            .located(By.id("add-to-cart-sauce-labs-fleece-jacket"));
    public static final Target ADD_TO_CART_LIGHT_BUTTON = Target.the("addcart button")
            .located(By.id("add-to-cart-sauce-labs-bike-light"));
    public static final Target SELECT_IMAGE_PRODUCT =Target.the("cart button")
            .locatedBy((".inventory_item_img"));
}
