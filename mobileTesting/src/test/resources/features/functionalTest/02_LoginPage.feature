#@RegressionTest
@LoginPageTest
Feature: LOGIN PAGE TEST

  Background:
    Given verify activated app is open

    @Login
    Scenario: LOGIN IN
      Then click ENTER YOUR ACCOUNT button
      Then verify ENTER PIN title
      Then enter PIN number
      Then verify HOME page
