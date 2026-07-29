package saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static saucedemo.userinterfaces.InventoryPage.*;

public class AddMultipleProductsToCart implements Task {
    public static Performable addAllProductsToCart() {
        return Tasks.instrumented(AddMultipleProductsToCart.class);
    }

    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ADD_TO_CART_SHIRT_BUTTON, isClickable()).forNoMoreThan(50).seconds(),
                Click.on(ADD_TO_CART_SHIRT_BUTTON),
                Click.on(ADD_TO_CART_SWEATER_BUTTON),
                Click.on(ADD_TO_CART_JACKET_BUTTON),
                Click.on(ADD_TO_CART_LIGHT_BUTTON)
        );
    }
}
