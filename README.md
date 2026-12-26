
# Slimmemeterkast – TINTSW01

## 1. Algemene informatie

| Onderdeel | Informatie |
|---|---|
| Projectnaam | Slimmemeterkast |
| Auteur | [Ali Al Khafaji - 1094276] |
| Cursus | TINTSW01 – Thema Software |
| Studiejaar | 2026–2027 |

## 2. Projectbeschrijving

Het doel van dit project is het ontwikkelen van een
slimme-meterkast die meetgegevens verzamelt, verwerkt,
opslaat en visualiseert.

Het systeem maakt gebruik van een ATtiny85, een ESP32
en een Java-applicatie met een SQLite-database.

## 3. Hardware

- ATtiny85
- ESP32
- Arduino Uno als programmer
- Potentiometer
- IR-sensor
- Breadboard
- Verbindingsdraden
- USB-kabels

## 4. Software

- Visual Studio Code
- PlatformIO
- Arduino IDE
- C++
- Java
- Java Swing
- SQLite
- SQLite JDBC
- jSerialComm
- Git
- GitHub Desktop
- Draw.io

## 5. Functionaliteiten

- Analoge spanningsmetingen verwerken.
- ADC-waarden omzetten naar spanning.
- Spanning omzetten naar een 32-bits IEEE 754-float.
- Meetgegevens overdragen via SPI.
- Digitale sensordetectie uitlezen.
- HTTP GET- en POST-verzoeken verwerken.
- Ongeldige meetgegevens weigeren.
- Weerstand berekenen uit spanning.
- Meetgegevens opslaan in SQLite.
- Opgeslagen meetgegevens ophalen.
- Meetgegevens weergeven in een dashboard.
- Spanningsverloop visualiseren in een grafiek.

De fysieke IR-detectie en HTTP-overdracht vanaf de
ESP32 zijn nog niet volledig gevalideerd.

## 6. Architectuur

De ATtiny85 leest de potentiometer uit en zet de
ADC-waarde om naar een spanning tussen 0 en 3,3 V.

De spanning wordt als vier bytes via SPI naar de
ESP32 verstuurd.

De beoogde eindarchitectuur gebruikt de ESP32 voor
sensordetectie en HTTP-communicatie met de Java-server.

De Java-server verwerkt de meetgegevens, berekent
de weerstand en slaat de resultaten op in SQLite.

Het Java-dashboard toont de actuele spanning,
detectiestatus, meetgeschiedenis en spanningsgrafiek.

## 7. Objectgeoriënteerd programmeren

De Java-applicatie maakt gebruik van:

- Klassen en objecten
- Encapsulatie
- Getters en setters
- Overerving
- Polymorfisme
- Abstracte klassen
- Exception handling

## 8. Mappenstructuur

| Map | Beschrijving |
|---|---|
| Programmeercode/ATtiny85 | ATtiny85-programmeercode |
| Programmeercode/ESP32 | ESP32-programmeercode |
| Programmeercode/Java | Java-applicatie en unit tests |
| Ontwerpen-en-diagrammen | Architectuur-, dataflow- en klassediagrammen |
| Testrapport | Testresultaten en screenshots |
| Code-review | Documentatie voor de code-review |

## 9. Installatie en uitvoering

### ATtiny85

1. Open Slimmemeter_ATtiny85 in Visual Studio Code.
2. Open PlatformIO.
3. Selecteer de omgeving attiny85.
4. Voer Build uit.

### ESP32

1. Open Slimmemeter_ESP32 in Visual Studio Code.
2. Open PlatformIO Core CLI.
3. Compileer de SPI-omgeving met `pio run -e SPI`.
4. Compileer de IR-omgeving met `pio run -e IR`.

### Java

1. Open de map Slimmemeter_Java in Visual Studio Code.
2. Controleer de Java-installatie.
3. Controleer de bibliotheken in de map lib.
4. Open src/Main.java.
5. Start de applicatie met Run.

De SQLite-database wordt automatisch aangemaakt.

De lokale Java-server is bereikbaar via:

http://localhost:8080

### HTTP-endpoints

| Methode | Endpoint | Functie |
|---|---|---|
| GET | /metingen | Meetgegevens ophalen |
| POST | /ontvangen | Meetgegevens ontvangen |

## 10. Testresultaten

| Test | Resultaat |
|---|---|
| Java-opstarttest | Geslaagd |
| WeerstandCalculatorTest | 7/7 geslaagd |
| SpanningsMetingTest | 7/7 geslaagd |
| DetectieMetingTest | 3/3 geslaagd |
| Lokale HTTP GET | Geslaagd |
| Lokale HTTP POST | Geslaagd |
| Ongeldige meetgegevens weigeren | Geslaagd |
| Verkeerde HTTP-methode weigeren | Geslaagd |
| SQLite-opslag | Geslaagd |
| SQLite-gegevens ophalen | Geslaagd |
| Dashboard | Geslaagd |
| Spanningsgrafiek | Geslaagd |
| ATtiny85-compilatie | Geslaagd |
| ESP32 SPI-compilatie | Geslaagd |
| ESP32 IR-compilatie | Geslaagd |
| Fysieke IR-detectie | Niet gevalideerd |
| ESP32 HTTP-integratie | Niet gevalideerd |
| Code-review | Nog uit te voeren |

Totaal unit tests: 17 van de 17 geslaagd.

## 11. Bekende beperkingen

Tijdens het uploaden naar de ESP32 is een probleem
met de communicatie met het flashgeheugen vastgesteld.

De SPI- en IR-programma's compileren succesvol.

De HTTP-communicatie, database en het dashboard zijn
getest met gesimuleerde meetgegevens via PowerShell.

De volledige fysieke integratie moet nog worden getest.

De weerstandsberekening gaat uit van een lineaire
potentiometer van 10 kOhm en een voedingsspanning
van 3,3 V.

## 12. Versiebeheer

Het project wordt bijgehouden met Git.

Gegenereerde buildbestanden, tijdelijke bestanden
en de lokale SQLite-database worden uitgesloten
via het .gitignore-bestand.
