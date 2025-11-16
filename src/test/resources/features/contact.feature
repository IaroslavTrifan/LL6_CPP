Feature: Contact Form

  Scenario: Utilizatorul trimite un mesaj valid în formularul Contact
    Given Utilizatorul este pe pagina principală - Contact
    When Utilizatorul completeaza formularul de Contact
    And Utilizatorul trimite formularul de Contact
    Then Pagina nu se modifică, formularul este trimis
