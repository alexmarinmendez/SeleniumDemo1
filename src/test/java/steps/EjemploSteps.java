package steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class EjemploSteps {
    private final WebDriver driver;
    private String urlActual;
    private String urlEsperada;

    public EjemploSteps(GlobalSteps global) {
        this.driver = global.driver;
    }

    @Given("Se navega a la pagina {string}")
    public void navegarPagina(String url) {
        driver.get(url);
        urlEsperada = url;
    }

    @When("Se obtiene la url con el driver")
    public void obtenerUrl() {
        urlActual = driver.getCurrentUrl();
    }

    @Then("Se verifica que la url obtenida es igual a la url a la que se navego")
    public void verificarUrl() {
        Assertions.assertEquals(urlActual, urlEsperada);
    }
}
