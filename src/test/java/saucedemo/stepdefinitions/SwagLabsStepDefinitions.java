package saucedemo.stepdefinitions;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import saucedemo.models.CheckoutDates;
import saucedemo.models.LoginDates;
import saucedemo.models.GenericTransformer;
import saucedemo.pages.LoginPage;
import saucedemo.questions.CarItems;
import saucedemo.questions.CheckoutCompleted;
import saucedemo.questions.ProductDetails;
import saucedemo.tasks.*;

import static org.hamcrest.Matchers.is;

import java.util.List;
import java.util.Map;
import static saucedemo.utils.Constants.URL;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;
public class SwagLabsStepDefinitions {
    private GenericTransformer genericTransformer = new GenericTransformer();

    @DataTableType
    public LoginDates loginDatesTransformer(Map<String, String> row) {
        return genericTransformer.transform(row, LoginDates.class);
    }
    @DataTableType
    public CheckoutDates checkOutDatesTransformer(Map<String, String> row) {
        return genericTransformer.transform(row, CheckoutDates.class);
    }

    @Given("the user is on the login page")
    public void userInTheHomePage() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Open.browserOn(new LoginPage()));
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials(List<LoginDates> dates) throws Exception {
        OnStage.theActorInTheSpotlight().attemptsTo(Login.login(dates));
    }
    @When("the user select the Add to cart button")
    public void theUserSelectTheAddToCarButton() throws Exception {
        System.out.println("primer escenario");
        OnStage.theActorInTheSpotlight().attemptsTo(AddProductToCart.fromInventory());
    }
    @Then ("the cart shows one product")
    public void theCartShowsOneProduct() throws Exception {
        OnStage.theActorInTheSpotlight().should(
                seeThat(CarItems.count(), equalTo(1))
        );
    }
    @When ("the user selects the product image")
    public void theUserSelectsTheProductImage() throws Exception {
        System.out.println("segundo escenario");
        OnStage.theActorInTheSpotlight().attemptsTo(ViewProductDetailsFromImage.forSelectedProduct());
    }
    @Then("the product details are displayed with name, description, and price")
    public void theProductDetailsAreDisplayedWithNameDescriptionAndPrice() throws Exception {
        OnStage.theActorInTheSpotlight().should(
                seeThat("Product name is visible", ProductDetails.nameIsVisible(), is(true)),
                seeThat("Product description is visible", ProductDetails.descriptionIsVisible(), is(true)),
                seeThat("Product price is visible", ProductDetails.priceIsVisible(), is(true))
        );
    }
    @When ("the user adds for products to the cart")
    public void theUserAddsThreeProductsToTheCart() throws Exception {
        System.out.println("Tercer escenario");
        OnStage.theActorInTheSpotlight().attemptsTo(AddMultipleProductsToCart.addAllProductsToCart());
    }
    @And ("the user goes to the shopping cart")
    public void theUserGoesToTheShoppingCart() throws Exception {
        OnStage.theActorInTheSpotlight().attemptsTo(GoToCart.toCartAndCheckout());
    }
    @And("the user complete the information")
    public void theUserCompletesTheCheckout(List<CheckoutDates> dates) throws Exception {
        OnStage.theActorInTheSpotlight().attemptsTo(CompleteCheckoutInformation.completeCheckoutInformation(dates));
    }
    @Then ("the purchase is successfully completed")
    public void thePurchaseIsSuccessfullyCompleted() throws Exception {
        seeThat("Product name is visible", CheckoutCompleted.succesMessageIsVisible(), is(true));
    }

}
