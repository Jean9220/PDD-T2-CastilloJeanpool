package com.testing.steps;

import com.testing.pages.PracticeFormPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.annotations.Managed;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PracticeFormSteps {

    @Managed
    WebDriver driver;

    PracticeFormPage formPage;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
    }

    @Given("el usuario navega al formulario de practica")
    public void navegarAlFormulario() {
        formPage.openForm();
    }

    @When("ingresa el nombre {string}")
    public void ingresaElNombre(String nombre) {
        formPage.enterFirstName(nombre);
    }

    @When("ingresa el apellido {string}")
    public void ingresaElApellido(String apellido) {
        formPage.enterLastName(apellido);
    }

    @When("ingresa el email {string}")
    public void ingresaElEmail(String correo) {
        formPage.enterEmail(correo);
    }

    @When("selecciona el genero masculino")
    public void seleccionaGenero() {
        formPage.selectGenderMale();
    }

    @When("ingresa el numero movil {string}")
    public void ingresaElNumeroMovil(String numero) {
        formPage.enterMobile(numero);
    }

    @When("selecciona un hobby")
    public void seleccionaUnHobby() {
        formPage.clickHobby();
    }

    @When("ingresa la direccion {string}")
    public void ingresaLaDireccion(String direccion) {
        formPage.enterAddress(direccion);
    }

    @When("hace clic en el boton Submit")
    public void haceClicEnSubmit() {
        formPage.clickSubmit();
    }

    @Then("debe aparecer el modal de confirmacion")
    public void debeAparecerModal() {
        assertTrue(formPage.isModalDisplayed());
    }

    @Then("el titulo del modal debe ser {string}")
    public void validarTituloModal(String titulo) {
        assertEquals(titulo, formPage.getModalTitle());
    }

    @Then("el nombre completo en el modal debe ser {string}")
    public void validarNombreCompleto(String nombre) {
        assertEquals(nombre, formPage.getStudentName());
    }

    @Then("los campos obligatorios deben mostrar borde rojo")
    public void validarCamposObligatorios() {
        assertEquals("rgb(220, 53, 69)", formPage.getBorderColorFirstName());
    }

    @After
    public void cerrar() {
        driver.quit();
    }
}
