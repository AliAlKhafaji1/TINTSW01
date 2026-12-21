# Testrapport Deelproduct 1

## 1. Doel van de test
Spanning meten met de ATtiny85 en via SPI doorsturen naar de ESP32.

## 2. Gebruikte hardware
ATtiny85, ESP32, Arduino Uno als programmeerapparaat, potmeter, breadboard en jumperdraden.

## 3. Testprocedure
Potmeter draaien en de ontvangen waarden bekijken in de Serial Monitor van VS Code.

## 4. Verwachte resultaten
Een veranderende spanning tussen 0 en 3,3 V.

## 5. Werkelijke resultaten
0,000 V, 0,865 V, 1,581 V, 2,742 V en 3,300 V.

## 6. Conclusie
De test is uiteindelijk geslaagd, De ATtiny85 meet de spanning van de potmeter.  De gegevens worden via SPI als vier bytes naar de ESP32 verstuurd. De ESP32 zet de bytes weer om naar een float. Als ik de potmeter draai, dan kan je de weergegeven spanning tussen 0 en 3,3 V zien. Verder is de meetnauwkeurigheid niet gecontroleerd met een multimeter.

## 7. Bewijs van de test

![Geslaagde SPI-spanningsmeting](SPI_spanningsmeting_geslaagd.png)

## Hertest met PB4

![Geslaagde PB4-test](SPI_PB4_test_geslaagd.png)