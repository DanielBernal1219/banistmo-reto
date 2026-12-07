package co.com.banistmo.tasks;

import co.com.banistmo.utils.Timeouts;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.banistmo.userinterfaces.HomePage.MAIN_MENU_OPTION;
import static co.com.banistmo.userinterfaces.HomePage.SUB_MENU_OPTION;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class SelectFromMenu implements Task {

    private final Target menuLevel;
    private final String option;

    public SelectFromMenu(Target menuLevel, String option) {
        this.menuLevel = menuLevel;
        this.option = option;
    }

    @Override
    @Step("{0} selects '#option' from the menu")
    public <T extends Actor> void performAs(T actor) {
        Target menuOption = menuLevel.of(option);
        actor.attemptsTo(
                WaitUntil.the(menuOption, isClickable()).forNoMoreThan(Timeouts.element()),
                Click.on(menuOption)
        );
    }

    public static SelectFromMenu mainOption(String option) {
        return Tasks.instrumented(SelectFromMenu.class, MAIN_MENU_OPTION, option);
    }

    public static SelectFromMenu subOption(String option) {
        return Tasks.instrumented(SelectFromMenu.class, SUB_MENU_OPTION, option);
    }
}
