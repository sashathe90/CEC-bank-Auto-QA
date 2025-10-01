@RegressionTest2
@LoginPageTest
Feature: LOGIN PAGE TEST

  Background:
    Given verify activated app is open
    Then click ENTER YOUR ACCOUNT button
    Then verify ENTER PIN title
    Then enter PIN number
    Then verify HOME page

  @Cards_Debit
  Scenario: Card 1 DEBIT (VISA Gold 4234xxxxxxxx0824)
    Then click CARDS button
    Then click VISA GOLD CARD with number 0824
    Then click on BLOCKED AMOUNT field1
    Then open DETAIL field
    Then click BACK button
    #Then click CASHBACK INFO button
    #Then click OK button3
    Then click CARD TRANSACTIONS ON INTERNET button
    Then click CANCEL button4
    Then click CARDS button
    Then click VISA GOLD CARD with number 0824
    Then click CARD TRANSACTIONS ON INTERNET button
    Then click BACK button
    Then click CARD TRANSACTIONS ON INTERNET button
    Then click ACTIVATE toggle button
    Then click CONFIRM button1
    Then enter PIN number
    Then click OK button
    Then click CARD TRANSACTIONS ON INTERNET button
    Then click ACTIVATE toggle button
    Then enter PHONE_NUMBER1 in phone number field
    Then click CARD PAYMENT AUTHORIZATION toggle button
    Then click CONFIRM button1
    Then enter PIN number
    Then click OK button
    Then click REGENERATION OF CARD PIN button
    Then click BACK button
    Then click REGENERATION OF CARD PIN button
    Then click REGENERATION OF CARD PIN button1
    Then click CANCEL button
    Then click CARDS button
    Then click VISA GOLD CARD with number 0824
    Then click REGENERATION OF CARD PIN button
    Then click REGENERATION OF CARD PIN button1
    Then click BACK button
    Then click REGENERATION OF CARD PIN button1
    #Then click CHARGING COMMISSION LIST button
    Then click CONFIRM button2
    Then enter PIN number
    Then click OK button
    Then click RECEIVE CARD PIN button
    Then click CANCEL button
    Then click CARDS button
    Then click VISA GOLD CARD with number 0824
    Then click REGENERATION OF CARD PIN button
    Then click RECEIVE CARD PIN button
    Then click BACK button
    Then click RECEIVE CARD PIN button
    Then click SELECT CHANNEL field
    Then click SMS field
    Then click CONFIRM button2
    Then enter PIN number
    Then click OK button
    Then click RECEIVE CARD PIN button
    Then click SELECT CHANNEL field
    Then click PAPER field
    Then click CONFIRM button2
    Then enter PIN number
    Then click OK button
    Then click BACK button
    #Then click ISSUE VIRTUAL CARD button
    #Then click CANCEL button
    #Then click ISSUE VIRTUAL CARD button
    #Then click BACK button
    #Then click ISSUE VIRTUAL CARD button
    #Then click ISSUE VIRTUAL CARD INFO button
    #Then click OK button3
    #Then click ISSUE CARD button
    #Then click I AGREE TO THE TERMS AND CONDITIONS toggle button
    #Then click ISSUE CARD button
    #Then enter PIN number
    #Then click OK button
    #Then click BACK button
    Then click CLOSE PHYSICAL CARD button
    Then click CANCEL button
    Then click CLOSE PHYSICAL CARD button
    Then click BACK button
    Then click CLOSE PHYSICAL CARD button
    Then click CLOSE PHYSICAL CARD INFO button
    Then click OK button3
    Then click CLOSE THE CARD button
    Then click CANCEL button on info message screen2
    Then click BACK button
    Then click CARD LIMITS button
    Then click CANCEL button5
    Then click CARD LIMITS button
    Then click BACK button1
    Then click CARD LIMITS button
    Then moves ATM WITHDRAWAL AMOUNT slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves ATM WITHDRAWAL NUMBER slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves POS WITHDRAWAL AMOUNT slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves POS WITHDRAWAL NUMBER slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves POS TRANSACTION AMOUNT slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves POS TRANSACTION NUMBER slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves VALUE OF E COMMERCE TRANSACTIONS slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves NUMBER OF E COMMERCE TRANSACTIONS slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves ATM WITHDRAWAL AMOUNT slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves ATM WITHDRAWAL NUMBER slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves POS WITHDRAWAL AMOUNT slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves POS WITHDRAWAL NUMBER slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves POS TRANSACTION AMOUNT slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves POS TRANSACTION NUMBER slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves INT VALUE OF E COMMERCE TRANSACTIONS slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves INT NUMBER OF E COMMERCE TRANSACTIONS slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click CONTACTLESS button
    Then moves VALUE OF CONTACTLESS TRANSACTIONS slider to 50 percent
    Then click CONFIRM button5
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click CONTACTLESS button
    Then moves NUMBER OF CONTACTLESS TRANSACTIONS slider to 50 percent
    Then click CONFIRM button5
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click BLOCKING AND REISSUING button
    Then click CANCEL button
    Then click CARDS button
    Then click VISA GOLD CARD with number 0824
    Then click BLOCKING AND REISSUING button
    Then click BACK button
    Then click BLOCKING AND REISSUING button
    Then click SELECT ACTION INFO button
    Then click OK button4
    Then click SELECT ACTION field
    Then click CARD TEMPORARY LOCKING field
    Then click CONFIRM button6
    Then click CANCEL button on info message screen2
    Then click CONFIRM button6
    Then click OK button on info message screen2
    Then enter PIN number
    Then click OK button
    Then click UNLOCKING AND REISSUING button
    Then click BACK button
    Then click UNLOCKING AND REISSUING button
    Then click CANCEL button
    Then click CARDS button
    Then click VISA GOLD CARD with number 0824
    Then click UNLOCKING AND REISSUING button
    Then click SELECT ACTION field
    Then click CARD UNLOCK field
    Then click CONFIRM button6
    Then click CANCEL button on info message screen2
    Then click CONFIRM button6
    Then click OK button on info message screen2
    Then enter PIN number
    Then click OK button

  @Cards_Credit
  Scenario: Card 2 CREDIT (VISA Credit 4234xxxxxxxx0190)
    Then click CARDS button
    Then click VISA CREDIT CARD with number 0190
    Then click on BLOCKED AMOUNT field1
    Then open DETAIL field
    Then click BACK button
    Then click PAYMENT INFORMATION button
    Then click BACK button2
    Then click PAYMENT IN INSTALLMENTS button
    Then click CANCEL button
    Then click CARDS button
    Then click VISA CREDIT CARD with number 0190
    Then click PAYMENT IN INSTALLMENTS button
    Then click BACK button
    Then click PAYMENT IN INSTALLMENTS button
    Then click PAYMENT IN INSTALLMENTS INFO button
    Then click OK button4
    Then click ACTIVATE toggle button1
    Then click CONFIRM button1
    Then enter PIN number
    Then click OK button
    Then click PAYMENT IN INSTALLMENTS button
    Then click ACTIVATE toggle button1
    Then click CONFIRM button1
    Then enter PIN number
    Then click OK button
    Then click CREDIT LIMIT REDUCTION button
    Then click CANCEL button
    Then click CARDS button
    Then click VISA CREDIT CARD with number 0190
    Then click CREDIT LIMIT REDUCTION button
    Then click BACK button
    Then click CREDIT LIMIT REDUCTION button
    Then click CREDIT LIMIT REDUCTION INFO button
    Then click OK button4
    Then moves CREDIT LIMIT slider to 50 percent
    Then click CONFIRM button1
    Then enter PIN number
    Then click OK button
    Then click EARLY REPAYMENT button
    Then click BACK button
    Then click EARLY REPAYMENT button
    Then click EARLY REPAYMENT INFO button
    Then click OK button3
    Then click EARLY REPAYMENT field
    Then click BACK button
    Then click EARLY REPAYMENT field
    Then click EARLY REPAYMENT PAY button
    Then click BACK button
    Then click EARLY REPAYMENT PAY button
    Then click CONFIRM PAY button
    Then click CANCEL button on info message screen2
    Then click EARLY REPAYMENT field
    Then click EARLY REPAYMENT PAY button
    Then click CONFIRM PAY button
    Then click OK button on info message screen2
    Then enter PIN number
    Then click OK button
    Then click BACK button
    Then click BACK button
    Then click CHANGE NUMBER OF INSTALLMENTS button
    Then click BACK button
    Then click CHANGE NUMBER OF INSTALLMENTS button
    Then click CHANGE NUMBER OF INSTALLMENTS INFO button
    Then click OK button4
    Then click BACK button
    Then click DONATIONS button
    Then click CANCEL button
    Then click CARDS button
    Then click VISA CREDIT CARD with number 0190
    Then click DONATIONS button
    Then click BACK button
    Then click DONATIONS button
    Then click ACTIVATE toggle button2
    Then click CONFIRM button1
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click DONATIONS button
    Then click ACTIVATE toggle button2
    Then click SELECT THE ORGANIZATION field
    Then click HABITAT FOR HUMANITY field
    Then click SELECT THE ORGANIZATION field
    Then click FUNDATIA REGINA MARIA field
    Then click SELECT THE ORGANIZATION field
    Then click WWF field
    Then click CONFIRM button7
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click DONATIONS button
    Then click ADDITIONAL MONTHLY DONATION toggle button
    Then click CONFIRM button7
    Then click OK button on info message screen2
    Then click SELECT THE AMOUNT field
    Then click 2 LEI field
    Then click CONFIRM button7
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click DONATIONS button
    Then click CARD TRANSACTIONS ON INTERNET button
    Then click CANCEL button4
    Then click CARDS button
    Then click VISA CREDIT CARD with number 0190
    Then click CARD TRANSACTIONS ON INTERNET button
    Then click BACK button
    Then click CARD TRANSACTIONS ON INTERNET button
    Then click ACTIVATE toggle button
    Then click CONFIRM button1
    Then enter PIN number
    Then click OK button
    Then click CARD TRANSACTIONS ON INTERNET button
    Then click ACTIVATE toggle button
    Then enter PHONE_NUMBER1 in phone number field
    Then click CARD PAYMENT AUTHORIZATION toggle button
    Then click CONFIRM button1
    Then enter PIN number
    Then click OK button
    Then click REGENERATION OF CARD PIN button
    Then click BACK button
    Then click REGENERATION OF CARD PIN button
    Then click REGENERATION OF CARD PIN button1
    Then click CANCEL button
    Then click CARDS button
    Then click VISA CREDIT CARD with number 0190
    Then click REGENERATION OF CARD PIN button
    Then click REGENERATION OF CARD PIN button1
    Then click BACK button
    Then click REGENERATION OF CARD PIN button1
    #Then click CHARGING COMMISSION LIST button
    Then click CONFIRM button2
    Then enter PIN number
    Then click OK button
    Then click RECEIVE CARD PIN button
    Then click CANCEL button
    Then click CARDS button
    Then click VISA CREDIT CARD with number 0190
    Then click REGENERATION OF CARD PIN button
    Then click RECEIVE CARD PIN button
    Then click BACK button
    Then click RECEIVE CARD PIN button
    Then click SELECT CHANNEL field
    Then click SMS field
    Then click CONFIRM button2
    Then enter PIN number
    Then click OK button
    Then click RECEIVE CARD PIN button
    Then click SELECT CHANNEL field
    Then click PAPER field
    Then click CONFIRM button2
    Then enter PIN number
    Then click OK button
    Then click BACK button
    Then click ISSUE VIRTUAL CARD button
    Then click CANCEL button
    Then click ISSUE VIRTUAL CARD button
    Then click BACK button
    Then click ISSUE VIRTUAL CARD button
    Then click ISSUE VIRTUAL CARD INFO button
    Then click OK button3
    Then click ISSUE CARD button
    Then click I AGREE TO THE TERMS AND CONDITIONS toggle button
    Then click ISSUE CARD button
    Then enter PIN number
    Then click OK button
    Then click BACK button
    Then click CLOSE PHYSICAL CARD button
    Then click CANCEL button
    Then click CLOSE PHYSICAL CARD button
    Then click BACK button
    Then click CLOSE PHYSICAL CARD button
    Then click CLOSE PHYSICAL CARD INFO button
    Then click OK button3
    Then click CLOSE THE CARD button
    Then click CANCEL button on info message screen2
    Then click BACK button
    Then click CARD LIMITS button
    Then click CANCEL button5
    Then click CARD LIMITS button
    Then click BACK button1
    Then click CARD LIMITS button
    Then moves ATM WITHDRAWAL AMOUNT slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves ATM WITHDRAWAL NUMBER slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves POS WITHDRAWAL AMOUNT slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves POS WITHDRAWAL NUMBER slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves POS TRANSACTION AMOUNT slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves POS TRANSACTION NUMBER slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves VALUE OF E COMMERCE TRANSACTIONS slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then moves NUMBER OF E COMMERCE TRANSACTIONS slider to 50 percent
    Then click CONFIRM button3
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves ATM WITHDRAWAL AMOUNT slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves ATM WITHDRAWAL NUMBER slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves POS WITHDRAWAL AMOUNT slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves POS WITHDRAWAL NUMBER slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves POS TRANSACTION AMOUNT slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves POS TRANSACTION NUMBER slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves INT VALUE OF E COMMERCE TRANSACTIONS slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click INTERNATIONAL button
    Then moves INT NUMBER OF E COMMERCE TRANSACTIONS slider to 50 percent
    Then click CONFIRM button4
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click CONTACTLESS button
    Then moves VALUE OF CONTACTLESS TRANSACTIONS slider to 50 percent
    Then click CONFIRM button5
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click CARD LIMITS button
    Then click CONTACTLESS button
    Then moves NUMBER OF CONTACTLESS TRANSACTIONS slider to 50 percent
    Then click CONFIRM button5
    Then enter PIN number
    Then click OK button
    Then click OK button on info message screen2
    Then click BLOCKING AND REISSUING button
    Then click CANCEL button
    Then click CARDS button
    Then click VISA CREDIT CARD with number 0190
    Then click BLOCKING AND REISSUING button
    Then click BACK button
    Then click BLOCKING AND REISSUING button
    Then click SELECT ACTION INFO button
    Then click OK button4
    Then click SELECT ACTION field
    Then click CARD TEMPORARY LOCKING field
    Then click CONFIRM button6
    Then click CANCEL button on info message screen2
    Then click CONFIRM button6
    Then click OK button on info message screen2
    Then enter PIN number
    Then click OK button
    Then click UNLOCKING AND REISSUING button
    Then click BACK button
    Then click UNLOCKING AND REISSUING button
    Then click CANCEL button
    Then click CARDS button
    Then click VISA CREDIT CARD with number 0190
    Then click UNLOCKING AND REISSUING button
    Then click SELECT ACTION field
    Then click CARD UNLOCK field
    Then click CONFIRM button6
    Then click CANCEL button on info message screen2
    Then click CONFIRM button6
    Then click OK button on info message screen2
    Then enter PIN number
    Then click OK button























































