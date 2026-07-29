package saucedemo.questions;

import net.serenitybdd.screenplay.Question;
import saucedemo.userinterfaces.ProductDetailsPage;

public class ProductDetails {
    public static Question<Boolean> nameIsVisible() {
        return actor -> ProductDetailsPage.NAME_TITLE_PRODUCT.resolveFor(actor).isVisible();
    }


    public static Question<Boolean> descriptionIsVisible() {
        return actor -> ProductDetailsPage.DESCRIPTION_PRODUCT.resolveFor(actor).isVisible();
    }

    public static Question<Boolean> priceIsVisible() {
        return actor -> ProductDetailsPage.COST_PRODUCT.resolveFor(actor).isVisible();
    }
}
