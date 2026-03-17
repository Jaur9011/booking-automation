Feature: Reserva de alojamiento en Booking

  Scenario: Buscar alojamiento en Cusco para 2 adultos y 1 niño
    Given que me encuentro en la pantalla principal de Booking
    When busco el destino "Cusco"
    And selecciono las fechas desde "Friday, March 20, 2026" hasta "Monday, March 30, 2026, Your Check-out Date"
    And configuro la ocupación para 2 adultos y 1 niño de 5 años
    Then el sistema debería mostrar una lista de resultados para "Cusco"