Feature: Review Product
  Testarea adăugării unui review pe pagina Single Product

  Scenario: Utilizatorul adaugă un review, dar pagina nu se schimbă după trimitere
    Given Utilizatorul este pe pagina de Single Product
    When Utilizatorul accesează secțiunea Reviews
    And Utilizatorul completează formularul de Review
    And Utilizatorul trimite review-ul
    Then Pagina rămâne aceeași (Single Product)
