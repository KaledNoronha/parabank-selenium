# Pregunta 3: Pago de servicios (Bill Pay)
# La cuenta del beneficiario se omite en la tabla: el modelo genera un número aleatorio por ejecución.

@pagos
Feature: Pago de servicios

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @smoke @regresion
  Scenario Outline: Pagar un servicio desde la cuenta principal a <beneficiario>
    When paga al beneficiario desde su cuenta principal
      | nombre       | <beneficiario>       |
      | direccion    | Av. Javier Prado 456 |
      | ciudad       | Lima                 |
      | estado       | Lima                 |
      | codigoPostal | 15036                |
      | telefono     | 987654321            |
      | monto        | <monto>              |
    Then debería ver el mensaje "Bill Payment Complete"
    And debería ver que el pago de "<monto>" dólares a "<beneficiario>" desde su cuenta principal fue exitoso

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones @regresion
  Scenario: Verificación de cuenta distinta al número de cuenta
    When intenta pagar al beneficiario con una verificación de cuenta distinta
      | nombre       | Luz del Sur          |
      | direccion    | Av. Javier Prado 456 |
      | ciudad       | Lima                 |
      | estado       | Lima                 |
      | codigoPostal | 15036                |
      | telefono     | 987654321            |
      | monto        | 10                   |
    Then debería ver el error de validación "The account numbers do not match."