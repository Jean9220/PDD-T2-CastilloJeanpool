Feature: Registro en el Practice Form
  Como usuario
  Quiero registrar mis datos en el formulario
  Para validar el funcionamiento del sitio DemoQA

  Scenario: Registro exitoso con campos obligatorios
    Given el usuario navega al formulario de practica
    When ingresa el nombre "Stiven"
    And ingresa el apellido "Castillo"
    And selecciona el genero masculino
    And ingresa el numero movil "9876543210"
    And hace clic en el boton Submit
    Then debe aparecer el modal de confirmacion
    And el titulo del modal debe ser "Thanks for submitting the form"

  Scenario: Registro con campos adicionales
    Given el usuario navega al formulario de practica
    When ingresa el nombre "Mario"
    And ingresa el apellido "Lopez"
    And ingresa el email "mario@test.com"
    And selecciona el genero masculino
    And ingresa el numero movil "9991112222"
    And selecciona un hobby
    And ingresa la direccion "Av. Lima 123"
    And hace clic en el boton Submit
    Then debe aparecer el modal de confirmacion
    And el nombre completo en el modal debe ser "Mario Lopez"

  Scenario: Validación de formulario incompleto
    Given el usuario navega al formulario de practica
    When hace clic en el boton Submit
    Then los campos obligatorios deben mostrar borde rojo
