Feature: Compra de producto 

Scenario: Login exitoso
    Given el usuario accede al sitio SauceDemo
    When ingresa el usuario "standard_user" y password "secret_sauce"
    Then visualiza el dashboard

