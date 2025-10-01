@RegressionTest3
@LoginPageTest
Feature: LOGIN PAGE TEST

  Background:
    Given verify activated app is open
    Then click ENTER YOUR ACCOUNT button
    Then verify ENTER PIN title
    Then enter PIN number
    Then verify HOME page

  @Cash_Withdrawal
  Scenario: Cash Withdrawal Without Card
    Then click BURGER MENU button
    Then click CASH WITHDRAWAL button
    Then click CASH WITHDRAWAL WITHOUT CARD button
    Then click CANCEL button
    Then click BURGER MENU button
    Then click CASH WITHDRAWAL button
    Then click CASH WITHDRAWAL WITHOUT CARD button
    Then click CASH WITHDRAWAL WITHOUT CARD INFO button
    Then click HINT OK button
    Then click SELECT THE ACCOUNT field
    Then select ACCOUNT_ONE as source account
    Then click SELECT THE AMOUNT field
    Then click 50 RON field
    Then click CONTINUE button
    Then click I AGREE WITH COMMISSION TARIFF toggle button
    Then click CONTINUE button
    Then click BACK button2
    Then click CONTINUE button
    Then click GENERATE CODE button
    Then enter PIN number
    Then click OK button
    #to be continued


  Scenario: Cash Withdrawal Scheduling
    Then click BURGER MENU button
    Then click CASH WITHDRAWAL button
    Then click CASH WITHDRAWAL SCHEDULING button
    Then click THREE POINTS button
    Then click SCHEDULE AMENDMENT button
    Then click CANCEL button
    Then click BURGER MENU button
    Then click CASH WITHDRAWAL button
    Then click CASH WITHDRAWAL SCHEDULING button
    Then click THREE POINTS button
    Then click SCHEDULE AMENDMENT button
    Then click BACK button
    Then click THREE POINTS button
    Then click SCHEDULE AMENDMENT button
    Then click COUNTY field
    Then click BANK COUNTRY field
    Then enter COUNTY_NAME in search field1
    Then click FIRST COUNTY field
    Then click UNIT TRADE NAME field
    Then enter UNIT_TRADE_NAME in search field1
    Then click FIRST COUNTY field
    Then click CONFIRM button
    Then enter PIN number
    Then click OK button
    Then click THREE POINTS button
    Then click SCHEDULE CANCELLATION button
    Then click CANCEL button on info message screen2
    Then click THREE POINTS button
    Then click SCHEDULE CANCELLATION button
    Then click OK button on info message screen1
    Then click ADDING SCHEDULING button
    Then click CANCEL button
    Then click BURGER MENU button
    Then click CASH WITHDRAWAL button
    Then click CASH WITHDRAWAL SCHEDULING button
    Then click ADDING SCHEDULING button
    Then click BACK button
    Then click ADDING SCHEDULING button
    Then enter ID_NUMBER in series and number field





















