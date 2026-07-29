package saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import saucedemo.models.CheckoutDates;
import static saucedemo.userinterfaces.CheckoutInformation.*;

import java.util.List;

public class CompleteCheckoutInformation implements Task {
    private List<CheckoutDates> dates;

    public CompleteCheckoutInformation(List<CheckoutDates> dates) {
        this.dates = dates;
    }
    public static CompleteCheckoutInformation completeCheckoutInformation(List<CheckoutDates> dates){
        return Tasks.instrumented(CompleteCheckoutInformation.class,dates);
    }
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(dates.get(0).getFirstNameField()).into(FIRST_NAME_FIELD),
                Enter.theValue(dates.get(0).getLastNameField()).into(LAST_NAME_FIELD),
                Enter.theValue(dates.get(0).getPostalCodeField()).into(POSTAL_CODE_FIELD),
                Click.on(CONTINUE_BUTTON),
                Click.on(FINISH_BUTTON)
        );
    }
}
