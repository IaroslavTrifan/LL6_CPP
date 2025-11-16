Feature: Înregistrare utilizator

  Scenario: Utilizatorul încearcă să se înregistreze
    Given Utilizatorul este pe pagina principală - Register
    When Utilizatorul deschide fereastra Sign Up
    And Utilizatorul completează formularul de Sign Up cu date valide
    And Utilizatorul apasă butonul Sign Up
    Then Pagina rămâne aceeași, înregistrarea este efectuată
