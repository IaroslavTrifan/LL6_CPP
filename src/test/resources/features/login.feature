Feature: Login invalid

  Scenario: Utilizatorul încearcă să se autentifice
    Given Utilizatorul este pe pagina principală - Login
    When Utilizatorul deschide fereastra modală Sign In
    And Utilizatorul completează formularul de autentificare
    And Utilizatorul apasă butonul Sign In
    Then Pagina rămâne neschimbată, autentificarea este efectuată
