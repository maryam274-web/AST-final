package shop.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import shop.Cart;

public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @After
    public void tearDown() {
        world.cart = null;
    }

    @AfterStep
    public void logFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("Step failed. Cart state at failure: " + world.cart);
        }
    }
}