package saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import saucedemo.models.LoginDates;
import static saucedemo.userinterfaces.Login.*;
import net.serenitybdd.screenplay.Task;
import java.util.List;


public class Login implements Task {
    private List<LoginDates> dates;

    public Login(List<LoginDates> dates) {
        this.dates = dates;
    }
    public static Login login(List<LoginDates> dates){
            return Tasks.instrumented(Login.class,dates);
    }
    @Override
        public <T extends Actor> void performAs(T actor) {
            actor.attemptsTo(
            Enter.theValue(dates.get(0).getUserNameField()).into(USERNAME_FIELD),
            Enter.theValue(dates.get(0).getPasswordField()).into(PASSWORD_FIELD),
            Click.on(LOGIN_BUTTON)
    );
}
}
