@ActivationPageTest
Feature: ACTIVATION PAGE TEST

  Background:
    Given verify deactivated app is open

  @NonActivated
  @ActivationInformation
  Scenario: ACTIVATION INFORMATION
    Then click ACTIVATION INFO button
    Then verify ACTIVATION INFO screen
    Then click ACTIVATION INFO OK button

  @NonActivated
  @RequestActivationCodePhysicalUser
  Scenario: REQUEST ACTIVATION CODE FOR PHYSICAL USER
    Then click SOLICITA UN COD DE ACTIVARE button
    Then verify SOLICITA UN COD DE ACTIVARE page
    Then click BACK button
    Then click SOLICITA UN COD DE ACTIVARE button
    Then verify SOLICITA UN COD DE ACTIVARE page
    Then click DECLINE button
    Then click SOLICITA UN COD DE ACTIVARE button
    Then verify SOLICITA UN COD DE ACTIVARE page
    Then click SOLICITA UN COD DE ACTIVARE INFO button
    Then click RESEND INFO OK button
    Then click USER TYPE dropdown
    Then select Persoana fizica user type
    Then enter 6_DIGITS in FIRST 6 DIGITS field
    Then enter 4_DIGITS in LAST 4 DIGITS field
    Then enter CNP_DIGITS in CNP field
    Then enter PHONE_NUMBER in PHONE NUMBER field
    #Then click CONTINUA button

  @NonActivated
  @RequestActivationCodeLegalUser
  Scenario: REQUEST ACTIVATION CODE FOR LEGAL USER
    Then click SOLICITA UN COD DE ACTIVARE button
    Then verify SOLICITA UN COD DE ACTIVARE page
    Then click SOLICITA UN COD DE ACTIVARE INFO button
    Then click RESEND INFO OK button
    Then click USER TYPE dropdown
    Then select Persoana juridica user type
    Then enter 6_DIGITS in FIRST 6 DIGITS field
    Then enter 4_DIGITS in LAST 4 DIGITS field
    Then enter CNP_DIGITS in CNP field
    Then enter CUI_DIGITS in CUI field
    Then enter PHONE_NUMBER in PHONE NUMBER field
    #Then click CONTINUA button

  @NonActivated
  @ContactPage
  Scenario: CONTACT PAGE
    Then click CONTACT US button
    Then verify CONTACT page
    Then click BACK button
    Then click CONTACT US button
    Then verify CONTACT page
#    Then verify CALL_CENTER_NUMBER as CEC BANK CALL CENTER PHONE NUMBER
#    Then verify LOST_CARD_NUMBER as CEC BANK LOST CARD PHONE NUMBER
#    Then verify CONTACT_WEB as CEC BANK CONTACT WEBSITE
#    Then verify WEBSITE as CEC BANK WEBSITE
#    Then click LOCATION button
#    Then Then click DISPLAY TYPE dropdown
#    Then select LIST type
#    Then click LOCATION TYPE dropdown
#    Then select ATM-uri type

  @NonActivated
  @Activation
  Scenario: ACTIVATION WITH CODE
    Then enter FIRST_8_DIGITS digits in FIRST ACTIVATION field
    Then enter SECOND_8_DIGITS digits in SECOND ACTIVATION field
    #Then click CONTINUA button

  @NonActivated
  @Activation
  Scenario: ACTIVATION WITH CODE FAIL
    Then enter FIRST_8_DIGITS digits in FIRST ACTIVATION field
    Then enter SECOND_8_DIGITS digits in SECOND ACTIVATION field
    Then click DECLINE button
    Then select Persoana fizica user type
    Then enter 6_DIGITS in FIRST 6 DIGITS field
    Then enter 4_DIGITS in LAST 4 DIGITS field
    Then enter CNP_DIGITS in CNP field
    Then enter PHONE_NUMBER in PHONE NUMBER field

