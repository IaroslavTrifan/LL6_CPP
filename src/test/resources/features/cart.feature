Feature: Cart Product
  Testarea adăugării unui produs în coș

  Scenario: Utilizatorul adaugă un produs în coș și butonul de eliminare apare
    Given Utilizatorul este pe pagina de Women's
    When Utilizatorul derulează până la un produs și apasă Add to Cart
    Then Butonul de ștergere din coș devine vizibil
