@RegressionTest1
@LoginPageTest
Feature: LOGIN PAGE TEST

  Background:
    Given verify activated app is open
    Then click ENTER YOUR ACCOUNT button
    Then verify ENTER PIN title
    Then enter PIN number
    Then verify HOME page

  @Current_Accounts
  Scenario: CURRENT ACCOUNT
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open CURRENT page
    Then open CURRENT account
    Then click SHARE button
    Then click COPY button
    Then click SHARE button
    Then click SHARE button1
    Then click COPY
    Then open CURRENT account
    Then click SHARE button
    Then click QR CODE button
    #Then click SHARE button2
    #Then click on CONTENT PANEL screen
    Then click BACK button
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open CURRENT page
    Then open CURRENT account
    Then click PAY button1
    Then click on CONTAINER MENU screen
    Then click HIDE button
    Then click OK button on info message screen2
    Then open OTHER ACCOUNTS field
    Then click SHOW button
    Then click SHOW HIDDEN icon
    Then click OK button on info message screen2
    Then open CURRENT account
    Then click DETAILS button
    Then click BACK button2
    Then open CURRENT account
    Then click DETAILS button
    Then click EDIT ALLIAS button
    Then click CLOSE button
      #-(error account name)
    #Then click EDIT ALLIAS button
    #Then click RESET button
    #Then click CANCEL button on info message screen2
    #Then click RESET button
    #Then click OK button on info message screen2
    #Then click EDIT ALLIAS button
    #Then enter ALLIAS_NAME in allias name field
    #Then click OK button2
    Then click BLOCKED AMOUNT button
    Then click on BLOCKED AMOUNT field
    Then click on BLOCKED AMOUNT field
    Then click BACK button
    Then click SHARE button3
    Then click COPY button
    Then click SHARE button3
    Then click SHARE button1
    Then click COPY
    Then click SHARE button3
    Then click QR CODE button
    #Then click SHARE button2
    #Then click on CONTENT PANEL screen
    Then click BACK button
    Then click PAY button2
    Then click on CONTAINER MENU screen
    #-(error account name)
    Then open CURRENT account
    Then click DETAILS button
    Then click HIDE button2
    Then click OK button on info message screen1
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open CURRENT page
    Then open OTHER ACCOUNTS field
    Then click SHOW button
    Then click SHOW HIDDEN icon
    Then click OK button on info message screen2
    Then open CURRENT account
    Then click DETAILS button
    Then click LAST MONTH button
    Then click 3 MONTH button
    Then click LAST WEEK button
    Then click LIST button
    Then click BACK button2
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open CURRENT page
    Then open CURRENT account
    Then click DETAILS button
    Then click LIST button
    Then click SOURCE ACCOUNT field1
    Then select ACCOUNT_ONE as source account
    Then click FILTER button
    Then click START DATE field1
    Then click CANCEL button2
    #Then click START DATE field1
    #Then click OK button1
    Then click END DATE field
    Then click CANCEL button2
    Then click END DATE field
    Then click OK button1
    Then enter AMOUNT in minimum amount field
    Then enter AMOUNTFIRST in maximum amount field1
    Then click SHOW RESULTS button
    Then click FIRST TRANSACTION field
    Then click DOWNLOAD PDF button3
    Then click LEFT ARROW button2
    Then click BACK button2

  @Cards_Accounts
  Scenario: CARDS ACCOUNT
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open CARDS page
    Then open CARDS account
    Then click SHARE button
    Then click COPY button
    Then click SHARE button
    Then click SHARE button1
    Then click COPY
    Then click SHARE button
    Then click QR CODE button
      #Then click SHARE button2
      #Then click on CONTENT PANEL screen
    Then click BACK button
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open CARDS page
    Then open CARDS account
    Then click PAY button1
    Then click on CONTAINER MENU screen
    Then click HIDE button
    Then click OK button on info message screen2
    Then open OTHER ACCOUNTS field1
    Then click SHOW button
    Then click SHOW HIDDEN icon
    Then click OK button on info message screen2
    Then open CARDS account
    Then click DETAILS button
    Then click BACK button2
    Then click DETAILS button
    Then click EDIT ALLIAS button
    Then click CLOSE button
          #-(error account name)
    #Then click EDIT ALLIAS button
    #Then click RESET button
    #Then click CANCEL button on info message screen2
    #Then click RESET button
    #Then click OK button on info message screen2
    #Then click EDIT ALLIAS button
    #Then enter ALLIAS_NAME in allias name field
    #Then click OK button2
    Then click BLOCKED AMOUNT button
    Then click on BLOCKED AMOUNT field
    Then click on BLOCKED AMOUNT field
    Then click BACK button
    Then click SHARE button3
    Then click COPY button
    Then click SHARE button3
    Then click SHARE button1
    Then click COPY
    Then click SHARE button3
    Then click QR CODE button
    #Then click SHARE button2
    #Then click on CONTENT PANEL screen
    Then click BACK button
    Then click PAY button2
    Then click on CONTAINER MENU screen
    #-(error account name)
    Then click DETAILS button
    Then click HIDE button2
    Then click OK button on info message screen1
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open CARDS page
    Then open OTHER ACCOUNTS field1
    Then click SHOW button
    Then click SHOW HIDDEN icon
    Then click OK button on info message screen2
    Then open CARDS account
    Then click DETAILS button
    Then click LAST MONTH button
    Then click 3 MONTH button
    Then click LAST WEEK button
    Then click LIST button
    Then click BACK button2
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open CARDS page
    Then open CARDS account
    Then click DETAILS button
    Then click LIST button
    #Then click SOURCE ACCOUNT field1
    #Then select ACCOUNT_ONE_CARD as source account
    Then click FILTER button
    #Then click START DATE field1
    #Then click CANCEL button2
    #Then click START DATE field1
    #Then click OK button1
    Then click END DATE field
    Then click CANCEL button2
    Then click END DATE field
    Then click OK button1
    Then enter AMOUNT in minimum amount field
    Then enter AMOUNTFIRST in maximum amount field1
    Then click SHOW RESULTS button
    Then click FIRST TRANSACTION field
    Then click DOWNLOAD PDF button3
    Then click LEFT ARROW button2
    Then click BACK button2

  @Savings_Products_Accounts
  Scenario: SAVINGS PRODUCTS ACCOUNT
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open SAVINGS page
    Then open SAVINGS account
    Then click SHARE button
    Then click COPY button
    Then click SHARE button
    Then click SHARE button1
    Then click COPY
    Then click SHARE button
    Then click QR CODE button
      #Then click SHARE button2
      #Then click on CONTENT PANEL screen
    Then click BACK button
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open SAVINGS page
    Then open SAVINGS account
    Then click LIQUIDATE button
    Then click SOURCE ACCOUNT field
    Then select ACCOUNT_ONE as source account
    Then click LIQUIDATE button1
    Then click CANCEL button on info message screen2
    Then click CANCEL button3
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open SAVINGS page
    Then open SAVINGS account
    Then click HIDE button
    Then click OK button on info message screen2
    Then open OTHER ACCOUNTS field1
    Then click SHOW button
    Then click SHOW HIDDEN icon
    Then click OK button on info message screen2
    Then open SAVINGS account
    Then click DETAILS button
    Then click BACK button
    Then open SAVINGS account
    Then click DETAILS button
    Then click EDIT ALLIAS button
    Then click CLOSE button
          #-(error account name)
    #Then click EDIT ALLIAS button
    #Then click RESET button
    #Then click CANCEL button on info message screen2
    #Then click RESET button
    #Then click OK button on info message screen2
    #Then click EDIT ALLIAS button
    #Then enter ALLIAS_NAME in allias name field
    #Then click OK button2
    Then click LIQUIDATE button2
    Then click SOURCE ACCOUNT field
    Then select ACCOUNT_ONE as source account
    Then click LIQUIDATE button1
    Then click CANCEL button on info message screen2
    Then click CANCEL button3
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open SAVINGS page
    Then open SAVINGS account
    Then click DETAILS button
    Then click HIDE button2
    Then click OK button on info message screen2
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open SAVINGS page
    Then open OTHER ACCOUNTS field1
    Then click SHOW button
    Then click SHOW HIDDEN icon
    Then click OK button on info message screen2
    Then open SAVINGS account
    Then click DETAILS button
    Then click DOWNLOAD PDF button2
    Then click LEFT ARROW button2
    Then click BACK button

  @Loans_Accounts
  Scenario: LOANS ACCOUNT
    Then click BURGER MENU button
    Then click ACCOUNTS button
    Then open LOANS page
    Then open LOANS account
    Then click REPAY SCHEDULE button
    Then click LEFT ARROW button2
    Then click HIDE button
    Then click OK button on info message screen2
    Then open OTHER ACCOUNTS field1
    Then click SHOW button
    Then click SHOW HIDDEN icon1
    Then click OK button on info message screen2
    Then open LOANS account
    Then click REPAY button
    Then click INFO button
    Then click OK button3
    #should be finalized when there's a new loan






