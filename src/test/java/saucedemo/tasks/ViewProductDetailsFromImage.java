package saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static saucedemo.userinterfaces.InventoryPage.*;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;


public class ViewProductDetailsFromImage implements Task {
    public static Performable forSelectedProduct() {
        return Tasks.instrumented(ViewProductDetailsFromImage.class);
    }

    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(SELECT_IMAGE_PRODUCT, isClickable()).forNoMoreThan(20).seconds(),
                Click.on(SELECT_IMAGE_PRODUCT));

    }
}
