Feature: Verify Login at Rahul Academy Website

  Background:

    Given I have launched the browser and navigate to rahul academy website

  Scenario Outline: To test login with valid login details

    When  I entered valid <username> and <password> & click on submit
    Then  I should be able to view Dashboard Page on successful login

    Examples:
          | username           | password  |
          | rahulshettyacademy | learning  |