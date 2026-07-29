package saucedemo.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class ProductDetailsPage {
    public static final Target CART_QUANTITY =Target.the("cart button")
            .locatedBy(".cart_quantity");
    public static final Target NAME_TITLE_PRODUCT =Target.the("cart button")
            .locatedBy((".inventory_details_name"));
    public static final Target DESCRIPTION_PRODUCT =Target.the("cart button")
            .locatedBy((".inventory_details_desc"));
    public static final Target COST_PRODUCT =Target.the("cart button")
            .locatedBy((".inventory_details_price"));
}
