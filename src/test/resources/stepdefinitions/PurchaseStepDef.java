package demoecommerce.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.waits.WaitUntil;
import demoecommerce.pages.HomePage;
import demoecommerce.tasks.*;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;

public class PurchaseStepDef {

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("el usuario accede al sitio SauceDemo")
    public void elUsuarioAccedeAlSitioSauceDemo() {
        OnStage.setTheStage(new OnlineCast());

        theActorCalled("standard_user").attemptsTo(
                GoToLoginPage.fromHome()
        );
    }

    @When("ingresa el usuario {username} y password {password}")
    public void ingresaelusuarioypassword(string username, string password) {
        OnStage.setTheStage(new OnlineCast());

        theActorCalled("standard_user").attemptsTo(
                GoToLoginPage.fromHome()
        );
    }

    @Then("visualiza el dashboard")
    public void ingresaelusuarioypassword(string username, string password) {
        OnStage.setTheStage(new OnlineCast());

        theActorCalled("standard_user").attemptsTo(
                GoToLoginPage.fromHome()
        );
    }

}
