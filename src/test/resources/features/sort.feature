Feature: Sortare produse

  Scenario: Utilizatorul sortează produsele după Name (A - Z)
    Given Utilizatorul este pe pagina Men's
    When Utilizatorul selectează opțiunea de sortare Name A-Z
    Then Primul produs începe cu litera A

  Scenario: Utilizatorul sortează produsele după Name (Z - A)
    Given Utilizatorul este pe pagina Men's
    When Utilizatorul selectează opțiunea de sortare Name Z-A
    Then Primul produs începe cu litera R

  Scenario: Utilizatorul sortează produsele după Price (High - Low)
    Given Utilizatorul este pe pagina Men's
    When Utilizatorul selectează opțiunea de sortare Price High-Low
    Then Primul produs are prețul 260.99

  Scenario: Utilizatorul sortează produsele după Price (Low - High)
    Given Utilizatorul este pe pagina Men's
    When Utilizatorul selectează opțiunea de sortare Price Low-High
    Then Primul produs are prețul 30.99
