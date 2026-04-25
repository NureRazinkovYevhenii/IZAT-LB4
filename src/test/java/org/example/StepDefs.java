package org.example;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.When;
import cucumber.api.java.en.Then;
import io.cucumber.datatable.DataTable;
import org.junit.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class StepDefs {
    private DeliveryCalculator calculator = new DeliveryCalculator();
    private int x1, y1, x2, y2;
    private int inputDistance;
    private int calculatedDistance;
    private int actualCost;

    @Given("^the following price list:$")
    public void the_following_price_list(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        List<PriceRule> testRules = new ArrayList<>();
        for (Map<String, String> row : rows) {
            testRules.add(new PriceRule(Integer.parseInt(row.get("MaxDistance")), Integer.parseInt(row.get("Price"))));
        }
        calculator.setRules(testRules);
    }

    @Given("^pickup point is X: (-?\\d+), Y: (-?\\d+)$")
    public void pickup_point_is_X_Y(int x, int y) {
        this.x1 = x; this.y1 = y;
    }

    @Given("^drop-off point is X: (-?\\d+), Y: (-?\\d+)$")
    public void drop_off_point_is_X_Y(int x, int y) {
        this.x2 = x; this.y2 = y;
    }

    @When("^I calculate the map distance$")
    public void i_calculate_the_map_distance() {
        double rawDist = calculator.calculateDistance(x1, y1, x2, y2);
        this.calculatedDistance = (int) Math.ceil(rawDist);
    }

    @Then("^the rounded distance should be (\\d+) km$")
    public void the_rounded_distance_should_be_km(int expectedDist) {
        Assert.assertEquals(expectedDist, calculatedDistance);
    }

    @Given("^a delivery distance of (\\d+) km$")
    public void a_delivery_distance_of_km(int dist) {
        this.inputDistance = dist;
    }

    @When("^I calculate cost for this distance$")
    public void i_calculate_cost_for_this_distance() {
        this.actualCost = calculator.calculateCostForDistance(inputDistance);
    }

    @When("^I calculate cost$")
    public void i_calculate_cost() {
        this.actualCost = calculator.calculateCost(x1, y1, x2, y2);
    }

    @Then("^the cost should be (\\d+)$")
    public void the_cost_should_be(int expectedCost) {
        Assert.assertEquals(expectedCost, actualCost);
    }
}