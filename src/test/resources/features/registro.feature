@registro
Feature: Registro de clientes
  Un visitante se registra en ParaBank con el formulario de alta.
  Background:
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse

  @smoke @regresion
  Scenario: Registro exitoso de un cliente nuevo
    When registra sus datos en el formulario
      | nombre       | Ana              |
      | apellido     | Perez            |
      | direccion    | Av. Arequipa 123 |
      | ciudad       | Lima             |
      | estado       | Lima             |
      | codigoPostal | 15001            |
      | telefono     | 987654321        |
      | ssn          | 123-45-6789      |
      | clave        | Clave123         |
      | confirmacion | Clave123         |
    Then ve el título de bienvenida con su usuario
    And ve el mensaje de éxito "Your account was created successfully. You are now logged in."

  @validaciones
  Scenario Outline: Validación del formulario con <caso>
    When registra sus datos en el formulario
      | nombre       | <nombre>         |
      | apellido     | Perez            |
      | direccion    | Av. Arequipa 123 |
      | ciudad       | Lima             |
      | estado       | Lima             |
      | codigoPostal | 15001            |
      | telefono     | 987654321        |
      | ssn          | <ssn>            |
      | clave        | Clave123         |
      | confirmacion | <confirmacion>   |
    Then ve el mensaje de error "<mensaje>"

    Examples:
      | caso                   | nombre | ssn         | confirmacion | mensaje                             |
      | nombre vacío           |        | 123-45-6789 | Clave123     | First name is required.             |
      | SSN vacío              | Ana    |             | Clave123     | Social Security Number is required. |
      | confirmación distinta  | Ana    | 123-45-6789 | Otra1234     | Passwords did not match.            |
