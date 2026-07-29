package saucedemo.questions;

import net.serenitybdd.screenplay.Question;
import saucedemo.userinterfaces.CartPage;

public class CarItems {
    public static Question<Integer> count() {
        return actor -> CartPage.PRODUCTS.resolveAllFor(actor).size();
    }
}
