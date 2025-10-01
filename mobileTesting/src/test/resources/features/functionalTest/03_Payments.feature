@RegressionTest
@LoginPageTest
Feature: LOGIN PAGE TEST

  Background:
    Given verify activated app is open
    Then click ENTER YOUR ACCOUNT button
    Then verify ENTER PIN title
    Then enter PIN number
    #Then enter 010617 number
    #Then verify HOME page

      @DomesticPayment
    Scenario: DOMESTIC PAYMENT
      Then go to PAYMENTS page
      Then verify PAYMENTS page
      Then click CANCEL button
      Then go to PAYMENTS page
      Then click PAYMENT DOMESTIC INFO button
      Then click HINT OK button
      Then click INSTANT PAYMENT INFO button
      Then click HINT OK button
      Then click SOURCE ACCOUNT field
      Then select ACCOUNT_ONE as source account
      Then enter BENEFICIARY_ONE in beneficiary account field
      Then verify BENEFICIARY_ONE in beneficiary account field
      Then enter BENEFICIARY_ONE_NAME in beneficiary name field
      Then verify BENEFICIARY_ONE_NAME in beneficiary name field
      #Then click BENEFICIARY SEARCH button
      #Then select BENEFICIARY_ONE as beneficiary
      #Then verify BENEFICIARY_TWO in beneficiary account field
      #Then verify BENEFICIARY_TWO_NAME in beneficiary account field
      Then click SOURCE ACCOUNT button
      Then enter BENEFICIARY_ONE_NAME in search field
      Then click FIRST TEMPLATE field
      Then click CONTINUE button
      Then click BACK button
      Then click CONTINUE button
      Then enter AMOUNT in amount field
      Then click DOMESTIC URGENT INFO button
      Then click HINT OK button
      #Then verify AMOUNT in amount field
      Then click URGENT toggle button
      Then click CANCEL urgent button
      Then click URGENT toggle button
      Then click CONTINUE WITH URGENT button
      Then click URGENT toggle button
      Then enter DESCRIPTION in description field
      #Then verify DESCRIPTION in description field
      Then click CONTINUE button
      Then click BACK button
      Then click CONTINUE button
      Then click PAY button
      Then enter PIN number
      Then click OK button
      Then click OK button on info message screen
      Then verify INFORMATION screen
      Then click DOWNLOAD PDF button2
      Then click LEFT ARROW button2
      Then click SAVE TEMPLATE button
      Then click CANCEL button1
      Then click SAVE TEMPLATE button
      Then enter TEMPLATE_NAME_ONE in template name field
      Then click SAVE button
      Then go to DASHBOARD

      @TransferBetweenOwnAccounts
  Scenario: TRANSFER BETWEEN OWN ACCOUNTS
    Then go to DASHBOARD
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open TRANSFER BETWEEN OWN ACCOUNTS page
    #Then verify TRANSFER BETWEEN OWN ACCOUNTS page
    Then click CANCEL button
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open TRANSFER BETWEEN OWN ACCOUNTS page
    Then click PAYMENT OWN ACCOUNT INFO button
    Then click HINT OK button
    Then click SOURCE ACCOUNT field
    Then select ACCOUNT_ONE as source account
    Then click DESTINATION ACCOUNT field
    Then select ACCOUNT_TWO as destination account
    Then enter AMOUNT in amount field
    Then click CONTINUE button
    Then click BACK button
    Then click CONTINUE button
    Then click PAY button
    Then click OK button on info message screen
    Then verify INFORMATION screen
    Then click DOWNLOAD PDF button2
    Then click LEFT ARROW button2
    Then go to DASHBOARD

    @TreasuryPayment
  Scenario: TREASURY PAYMENT
    Then go to DASHBOARD
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open TREASURY PAYMENT page
    Then click CANCEL button
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open TREASURY PAYMENT page
    Then click PAYMENT TREASURY INFO button
    Then click HINT OK button
    Then click INSTANT PAYMENT INFO button
    Then click HINT OK button
    Then click SOURCE ACCOUNT field
    Then select ACCOUNT_ONE as source account
    Then enter BENEFICIARY_TWO in beneficiary account field1
    Then verify BENEFICIARY_TWO in beneficiary account field1
    Then enter BENEFICIARY_TWO_NAME in beneficiary name field1
    Then verify BENEFICIARY_TWO_NAME in beneficiary name field1
    #Then click BENEFICIARY SEARCH button1
    #Then enter BENEFICIARY_THREE_NAME in search field
    #Then click FIRST BENEFICIARY field
    Then click SOURCE ACCOUNT button
    Then enter TEMPLATE_NAME_ONE in search field
    Then click FIRST TEMPLATE field
    Then click CONTINUE button
    Then click BACK button
    Then click CONTINUE button
    Then enter AMOUNT in amount field
    Then click DOMESTIC URGENT INFO button
    Then click HINT OK button
    Then click URGENT toggle button
    Then click CANCEL urgent button
    Then click URGENT toggle button
    Then click CONTINUE WITH URGENT button
    Then click URGENT toggle button
    Then enter DESCRIPTION in description field
    Then enter CNP in cnp field
    Then click CONTINUE button
    Then click BACK button
    Then click CONTINUE button
    Then click PAY button
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen
    Then verify INFORMATION screen
    Then click DOWNLOAD PDF button2
    Then click LEFT ARROW button2
    Then click SAVE TEMPLATE button
    Then click CANCEL button1
    Then click SAVE TEMPLATE button
    Then enter TEMPLATE_NAME_ONE in template name field
    Then click SAVE button
      Then click OK button on info message screen1
    Then go to DASHBOARD

    @ForeignPayment
  Scenario: FOREIGN PAYMENT
    Then go to DASHBOARD
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open FOREIGN PAYMENT page
    Then click CANCEL button
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open FOREIGN PAYMENT page
    Then click LIMIT HOURS INFO button
    Then click HINT OK button1
    Then click SOURCE ACCOUNT field
    Then select ACCOUNT_EUR as source account
    Then enter AMOUNT in amount field
    Then click URGENT INFO button
    Then click HINT OK button1
    Then click URGENT toggle button
    Then click CANCEL urgent button
    Then click URGENT toggle button
    Then click CONTINUE WITH URGENT button
    Then click URGENT toggle button
    Then enter DESCRIPTION in description field
    Then click SOURCE ACCOUNT button
    Then enter TEMPLATE_NAME_TWO in search field
    Then click FIRST TEMPLATE field
    Then click CONTINUE button
    Then click BACK button
    Then click CONTINUE button
    Then enter BENEFICIARY_EUR_NAME in beneficiary name field2
    #Then click BENEFICIARY SEARCH button
    #Then enter BENEFICIARY_THREE_NAME in search field
    #Then click FIRST BENEFICIARY field
    Then enter BENEFICIARY_EUR_ACCOUNT in beneficiary account field2
    Then enter BENEFICIARY_ADDRESS in beneficiary address field
    Then click BENEFICIARY COUNTRY field
    Then enter COUNTRY_NAME in search field1
    Then click FIRST COUNTRY field
    Then enter SWIFT_CODE in swift code field
    Then click SWIFT CODE SEARCH button
    Then click BENEFICIARY COUNTRY field1
    Then enter COUNTRY_NAME in search field1
    Then click FIRST COUNTRY field
    Then enter SWIFT_CODE in swift code field
    Then enter BANK_NAME in bank name field
    Then enter CITY in city field
    Then click SEARCH button
    Then click FIRST BANK field
    Then enter BANK_NAME in bank name field
    Then enter BANK_ADDRESS in bank address field
    Then click BANK COUNTRY field
    Then enter COUNTRY_NAME in search field1
    Then click FIRST COUNTRY field
    Then click COMMISSION INFO button
    Then click HINT OK button1
    Then click COMMISSION TYPE field
    Then click SHA field
    Then click ABA INFO button
    Then click HINT OK button1
    Then click CONTINUE button
    Then click BACK button
    Then click CONTINUE button
    Then click PAY button
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen
    Then verify INFORMATION screen
    Then click DOWNLOAD PDF button2
    Then click LEFT ARROW button2
    Then click SAVE TEMPLATE button
    Then click CANCEL button1
    Then click SAVE TEMPLATE button
    Then enter TEMPLATE_NAME_ONE in template name field
    Then click SAVE button
    Then go to DASHBOARD

    @UtilitiesPayment
  Scenario: UTILITIES PAYMENT
    Then go to DASHBOARD
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open UTILITIES PAYMENT page
    Then click CANCEL button
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open UTILITIES PAYMENT page
    Then click ACTIVATION INFO button
    Then click HINT OK button
    Then click SOURCE ACCOUNT field
    Then select ACCOUNT_ONE as source account
    Then click BENEFICIARY NAME field
    Then select BENEFICIARY_NAME_ONE as beneficiary name
    Then click CONTINUE button
    Then click BACK button1
    Then click SOURCE ACCOUNT field
    Then select ACCOUNT_ONE as source account
    Then click CONTINUE button
    Then enter AMOUNT in amount field
    Then enter COD_CLIENT in cod client field
    Then enter NR_FACTURA in nr factura field
    Then enter NR_TELEFON_ABONAT in nr telefon abonat field
    Then click CONTINUE button
    Then click BACK button1
    Then click CONTINUE button
    Then click PAY button
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen
    Then verify INFORMATION screen
    Then click DOWNLOAD PDF button2
    Then click LEFT ARROW button2
      Then click OK button on info message screen
    Then go to DASHBOARD

    @PaymentByBarcodeScanning
  Scenario: PAYMENT BY BARCODE SCANNING
    Then go to DASHBOARD
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open PAYMENT BY BARCODE SCANNING page
    Then click CANCEL button
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open PAYMENT BY BARCODE SCANNING page
    Then click ACTIVATION INFO button
    Then click HINT OK button
    Then click SOURCE ACCOUNT field
    Then select ACCOUNT_ONE as source account
    Then click BENEFICIARY NAME field
    Then select BENEFICIARY_NAME_TWO as beneficiary name
    Then click SCAN button
    Then scan barcode
    Then click CONTINUE button
    Then click BACK button1
    Then click CONTINUE button
    Then click PAY button
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen
    Then verify INFORMATION screen
    Then click DOWNLOAD PDF button2
    Then click LEFT ARROW button2
    Then go to DASHBOARD

    @VignettesAndFetestiBridgeFee
  Scenario: VIGNETTES AND FETESTI BRIDGE FEE
    Then go to DASHBOARD
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open VIGNETTES AND FETESTI BRIDGE FEE page
    #Then click BUY button
    #Then click ROMANIAN EVIGNETTE button
    Then click SEE HISTORY button
    Then click BACK button
    Then click SEE HISTORY button
    Then click SELECT THE PRODUCT field
    Then click BRIDGE TOLL field
    Then click SELECT THE PRODUCT field
    Then click HU-VIGNETTE field
    Then click SELECT THE PRODUCT field
    Then click RO-VIGNETTE field
    Then click REGISTRATION NUMBER field
    Then click DOWNLOAD PDF button
    Then click LEFT ARROW button
    Then go to DASHBOARD

    @DirectDebit
  Scenario: DIRECT DEBIT
    #Then go to DASHBOARD
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open DIRECT DEBIT page
    Then click ADD MANDATE button
    Then click BACK button
    Then click ADD MANDATE button
    Then click SOURCE ACCOUNT field
    Then select ACCOUNT_ONE as source account
    Then click BENEFICIARY NAME field1
    Then select BENEFICIARY_NAME_TWO as beneficiary name
    Then enter CUSTOMER_CODE_AT_SUPPLIER in customer code at supplier field
    Then click START DATE field
    Then click CANCEL button2
    Then click START DATE field
    Then click OK button1
    Then click EXPIRE DATE field
    Then click CANCEL button2
    Then click EXPIRE DATE field
    Then click OK button1
    Then click UNLIMITED toggle button
    Then click UNLIMITED toggle button
    Then enter AMOUNT in maximum amount field
    Then click I AGREE WITH TERMS AND CONDITIONS toggle button
    Then click CONTINUE button1
    Then click BACK button
    Then click CONTINUE button1
    Then click CONFIRM button
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen1
    #Then verify INFORMATION screen1
    Then go to DASHBOARD
    Then click BURGER MENU button
    Then click PAYMENTS button
    Then open DIRECT DEBIT page
    Then click FIRST MANDATE field
    Then click DOWNLOAD PDF button1
    Then click LEFT ARROW button1
      #need to check
    Then click FIRST MANDATE field
    Then click DEACTIVATE button
    Then click NO button on info message deactivate mandate
    Then click DEACTIVATE button
    Then click YES button on info message deactivate mandate
    Then click OK button on info message successfully deactivate mandate
    Then go to DASHBOARD