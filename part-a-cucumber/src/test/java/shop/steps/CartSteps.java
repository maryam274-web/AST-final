package shop.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import shop.Cart;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @ParameterType("\\$\\d+(?:\\.\\d{1,2})?")
    public Double money(String value) {
        return Double.parseDouble(value.replace("$", ""));
    }

    @Given("an empty cart")
    public void an_empty_cart() {
        world.cart = new Cart();
    }

    @Given("the customer has added {int} {string} to the cart")
    @When("the customer adds {int} {string} to the cart")
    public void the_customer_adds_to_the_cart(Integer qty, String itemName) {
        world.cart.addItem(itemName, qty);
    }

    @When("the customer removes {string} from the cart")
    public void the_customer_removes_from_the_cart(String itemName) {
        world.cart.removeItem(itemName);
    }

    @When("the customer tries to add {int} {string} to the cart")
    public void the_customer_tries_to_add_to_the_cart(Integer qty, String itemName) {
        try {
            world.cart.addItem(itemName, qty);
        } catch (RuntimeException e) {
            world.caughtException = e;
        }
    }

    @When("the customer applies discount code {string}")
    public void the_customer_applies_discount_code(String code) {
        world.cart.applyDiscountCode(code);
    }

    @When("the customer tries to apply discount code {string}")
    public void the_customer_tries_to_apply_discount_code(String code) {
        try {
            world.cart.applyDiscountCode(code);
        } catch (RuntimeException e) {
            world.caughtException = e;
        }
    }

    @When("the customer adds these items:")
    public void the_customer_adds_these_items(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        for (Map<String, String> row : rows) {
            String item = row.get("item");
            int qty = Integer.parseInt(row.get("quantity"));
            world.cart.addItem(item, qty);
        }
    }

    @Then("the cart should contain {int} {string}")
    public void the_cart_should_contain(Integer qty, String itemName) {
        assertEquals(qty, world.cart.getQuantity(itemName));
    }

    @Then("the cart should not contain {string}")
    public void the_cart_should_not_contain(String itemName) {
        assertFalse(world.cart.contains(itemName));
    }

    @Then("the subtotal should be ${int}")
    public void the_subtotal_should_be(Integer expected) {
        assertEquals(expected, (int) world.cart.getSubtotal());
    }

    @Then("the total should be ${int}")
    public void the_total_should_be(Integer expected) {
        assertEquals(expected, (int) world.cart.getTotal());
    }

    @Then("the shipping fee should be ${int}")
    public void the_shipping_fee_should_be(Integer expected) {
        assertEquals(expected, (int) world.cart.getShippingFee());
    }

    @Then("the subtotal amount should equal {money}")
    public void the_subtotal_amount_should_equal(Double expected) {
        assertEquals(expected, world.cart.getSubtotal(), 0.001);
    }

    @Then("an error {string} should be shown")
    public void an_error_should_be_shown(String expectedMessage) {
        assertNotNull(world.caughtException, "Expected an exception to have been thrown");
        assertEquals(expectedMessage, world.caughtException.getMessage());
    }

    @Then("an error should be shown")
    public void an_error_should_be_shown() {
        assertNotNull(world.caughtException, "Expected an exception to have been thrown");
    }
}