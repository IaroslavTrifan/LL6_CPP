package steps;

import io.cucumber.java.en.Then;
import org.junit.Assert;

public class GenericValidationSteps {

    @Then("textul {string} este afisat pe pagina")
    public void textul_este_afisat_pe_pagina(String expectedText) {
        String pageSource = Hooks.driver.getPageSource();
        boolean contains = pageSource.contains(expectedText);
        Assert.assertTrue(
                "Textul asteptat nu a fost gasit in pagina: " + expectedText,
                contains
        );
    }
}
