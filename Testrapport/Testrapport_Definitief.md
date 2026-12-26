# Testrapport – Slimmemeter TINTSW01

**Project:** Slimmemeterkast  
**Vak:** TINTSW01  
**Testdatum:** 26 december 2026  
**Versie:** 1.0

## 1. Inleiding

Het doel van dit testrapport is het controleren van de werking van de software en de verschillende onderdelen van de slimmemeterkast.

Tijdens het testen is gecontroleerd of de meetgegevens correct worden verwerkt, gevalideerd, opgeslagen en weergegeven. Hiervoor zijn unit tests, integratietests en compilatietests uitgevoerd.

## 2. Testomgeving

Voor het uitvoeren van de tests is gebruikgemaakt van de volgende onderdelen:

- Visual Studio Code
- PlatformIO
- Java
- Java Swing
- Windows PowerShell
- SQLite
- SQLite JDBC 3.55.0.0
- ATtiny85
- ESP32
- HTTP-server op localhost, poort 8080

De Java-integratietests zijn uitgevoerd met gesimuleerde meetgegevens die via PowerShell naar de HTTP-server zijn verstuurd.

## 3. Unit tests

### 3.1 Weerstandsberekening

**Testbestand:** `WeerstandCalculatorTest.java`

**Doel:** controleren of de gemeten spanning correct wordt omgerekend naar een weerstand tussen 0 en 10.000 ohm.

De berekening is gebaseerd op een lineaire potentiometer van 10 kΩ en een voedingsspanning van 3,3 V.

**Formule:**

R = (U / 3,3) × 10.000

| Invoer | Verwacht resultaat | Werkelijk resultaat | Status |
|---|---|---|---|
| 0,000 V | 0 Ω | 0 Ω | PASS |
| 0,825 V | 2500 Ω | 2500 Ω | PASS |
| 1,650 V | 5000 Ω | 5000 Ω | PASS |
| 2,475 V | 7500 Ω | 7500 Ω | PASS |
| 3,300 V | 10.000 Ω | 10.000 Ω | PASS |
| -1,000 V | Geweigerd | Geweigerd | PASS |
| 4,000 V | Geweigerd | Geweigerd | PASS |

**Resultaat:** 7 van de 7 tests geslaagd.

![Unit test weerstandsberekening](UnitTest_WeerstandCalculator_geslaagd.png)

### 3.2 Spanningsvalidatie

**Testbestand:** `SpanningsMetingTest.java`

**Doel:** controleren of uitsluitend geldige spanningswaarden tussen 0 en 3,3 V worden geaccepteerd.

| Invoer | Verwacht resultaat | Werkelijk resultaat | Status |
|---|---|---|---|
| 1,65 V | Geaccepteerd | Geaccepteerd | PASS |
| 0,0 V | Geaccepteerd | Geaccepteerd | PASS |
| 3,3 V | Geaccepteerd | Geaccepteerd | PASS |
| -1,0 V | Geweigerd | Geweigerd | PASS |
| 4,0 V | Geweigerd | Geweigerd | PASS |
| NaN | Geweigerd | Geweigerd | PASS |
| Infinity | Geweigerd | Geweigerd | PASS |

**Resultaat:** 7 van de 7 tests geslaagd.

![Unit test spanningsvalidatie](UnitTest_SpanningsMeting_geslaagd.png)

### 3.3 Detectiemeting

**Testbestand:** `DetectieMetingTest.java`

**Doel:** controleren of de detectiestatus correct wordt opgeslagen, gewijzigd en weergegeven.

| Test | Verwacht resultaat | Werkelijk resultaat | Status |
|---|---|---|---|
| Detectie true | Gedetecteerd | Gedetecteerd | PASS |
| Detectie false | Niet gedetecteerd | Niet gedetecteerd | PASS |
| Setter | Detectiestatus gewijzigd | Correct gewijzigd | PASS |

**Resultaat:** 3 van de 3 tests geslaagd.

![Unit test detectiemeting](UnitTest_DetectieMeting_geslaagd.png)

### 3.4 Samenvatting unit tests

| Onderdeel | Aantal tests | Geslaagd | Mislukt |
|---|---|---|---|
| Weerstandsberekening | 7 | 7 | 0 |
| Spanningsvalidatie | 7 | 7 | 0 |
| Detectiemeting | 3 | 3 | 0 |
| **Totaal** | **17** | **17** | **0** |

Alle uitgevoerde unit tests zijn geslaagd.

## 4. Integratietests

### 4.1 Java-opstarttest

**Doel:** controleren of de Java-applicatie correct wordt gestart.

Bij het starten van Main.java wordt de SQLite-database geïnitialiseerd, de HTTP-server gestart en het dashboard geopend.

| Controle | Resultaat |
|---|---|
| Java-applicatie starten | PASS |
| SQLite initialiseren | PASS |
| HTTP-server starten | PASS |
| Dashboard openen | PASS |
| Meetgeschiedenis laden | PASS |

![Java-opstarttest](Java_opstarttest_geslaagd.png)

### 4.2 HTTP GET en POST

**Doel:** controleren of de HTTP-server geldige meetgegevens accepteert en ongeldige verzoeken weigert.

De volgende endpoints zijn getest:

- POST /ontvangen
- GET /metingen

De meetgegevens worden verstuurd in het formaat spanning;detectie.

| Test | Verwacht resultaat | Werkelijk resultaat | Status |
|---|---|---|---|
| POST 1.650;true | Geaccepteerd | Opgeslagen | PASS |
| POST 2.475;false | Geaccepteerd | Opgeslagen | PASS |
| GET /metingen | Meetgeschiedenis | Ontvangen | PASS |
| POST 5.000;true | HTTP 400 | Ongeldige meetgegevens | PASS |
| POST 1.650;abc | HTTP 400 | Ongeldige meetgegevens | PASS |
| GET /ontvangen | HTTP 405 | HTTP 405 | PASS |

**Resultaat:** alle zes tests zijn functioneel geslaagd. HTTP-statuscode 405 is afzonderlijk bevestigd. De numerieke statuscodes 400 en 200 zijn niet afzonderlijk vastgelegd.

![HTTP POST-test](HTTP_POST_test_geslaagd.png)

![HTTP-validatietest](HTTP_validatie_test_geslaagd.png)

### 4.3 SQLite-opslag en ophalen

**Doel:** controleren of meetgegevens permanent worden opgeslagen en na het opnieuw starten van de applicatie beschikbaar blijven.

De applicatie is afgesloten en opnieuw gestart nadat verschillende meetgegevens waren opgeslagen.

| Controle | Verwacht resultaat | Werkelijk resultaat | Status |
|---|---|---|---|
| Meetgegevens ophalen | 18 meetwaarden | 18 meetwaarden | PASS |
| Laatste spanning | 2,475 V | 2,475 V | PASS |
| Laatste weerstand | 7500 Ω | 7500 Ω | PASS |
| Detectiestatus | Niet gedetecteerd | Niet gedetecteerd | PASS |
| Grafiekpunten | 9 | 9 | PASS |

**Resultaat:** de opgeslagen meetgegevens blijven beschikbaar na het opnieuw starten van de applicatie.

![SQLite-integratietest](SQLite_integratietest_geslaagd.png)

### 4.4 Dashboard en spanningsgrafiek

**Doel:** controleren of het dashboard automatisch nieuwe meetgegevens verwerkt en weergeeft.

Via PowerShell zijn vijf verschillende meetgegevens naar de Java-server verstuurd.

| Spanning | Verwachte weerstand | Detectie | Status |
|---|---|---|---|
| 0,000 V | 0 Ω | False | PASS |
| 0,825 V | 2500 Ω | True | PASS |
| 1,650 V | 5000 Ω | False | PASS |
| 2,475 V | 7500 Ω | True | PASS |
| 3,300 V | 10.000 Ω | False | PASS |

Na het uitvoeren van de test bevatte het dashboard:

- 28 meetwaarden, bestaande uit 14 spanningsmetingen en 14 detectiemetingen.
- 14 grafiekpunten.
- Een actuele spanning van 3,300 V.
- Een berekende weerstand van 10.000 Ω.
- De detectiestatus Niet gedetecteerd.

**Resultaat:** het dashboard en de spanningsgrafiek functioneren correct met de uitgevoerde gesimuleerde metingen.

![Dashboard en grafiek](Dashboard_Grafiek_integratietest_geslaagd.png)

## 5. Compilatietests

### 5.1 ATtiny85

**Bestand:** `main.cpp`

**Commando:** `pio run`

| Onderdeel | Resultaat |
|---|---|
| Compilatie | SUCCESS |
| RAM-gebruik | 17 van 512 bytes |
| RAM-percentage | 3,3% |
| Flashgebruik | 1116 van 8192 bytes |
| Flashpercentage | 13,6% |
| Compilatietijd | 2,40 seconden |

![ATtiny85 compilatietest](ATtiny85_Build_geslaagd.png)

### 5.2 ESP32 SPI

**Bestand:** `main.cpp`

**Commando:** `pio run -e SPI`

| Onderdeel | Resultaat |
|---|---|
| Compilatie | SUCCESS |
| RAM-gebruik | 6,8% |
| Flashgebruik | 20,8% |
| Compilatietijd | 45,03 seconden |

![ESP32 SPI compilatietest](ESP32_SPI_Build_geslaagd.png)

### 5.3 ESP32 IR

**Bestand:** `mainIR.cpp`

**Commando:** `pio run -e IR`

| Onderdeel | Resultaat |
|---|---|
| Compilatie | SUCCESS |
| RAM-gebruik | 6,7% |
| Flashgebruik | 20,4% |
| Compilatietijd | 9,43 seconden |

![ESP32 IR compilatietest](ESP32_IR_Build_geslaagd.png)

Alle drie de microcontrollerprogramma's zijn succesvol gecompileerd.

## 6. Geconstateerde problemen

### 6.1 Poort 8080 bezet

**Probleem:** de Java-server kon niet worden gestart doordat poort 8080 al in gebruik was.

**Foutmelding:** Address already in use: bind.

**Oplossing:** de bestaande Java-server is gestopt. Vervolgens is met het commando `netstat -ano | findstr :8080` gecontroleerd of de poort beschikbaar was.

**Status:** opgelost.

### 6.2 ESP32-uploadprobleem

**Probleem:** tijdens het uploaden van de programmeercode kon geen betrouwbare communicatie met het flashgeheugen van de ESP32 worden vastgesteld.

**Onderzoek:** de ESP32 is zonder externe componenten getest. De communicatie met de processor was mogelijk, maar het flashgeheugen werd niet correct herkend.

**Status:** niet opgelost. Een hardwareprobleem wordt vermoed, maar is niet definitief vastgesteld.

### 6.3 Fysieke IR-sensor

Het IR-sensorprogramma is succesvol gecompileerd. Door het ESP32-uploadprobleem kon de werking van de fysieke sensor niet worden bevestigd.

**Status:** fysieke test niet afgerond.

### 6.4 HTTP-communicatie vanaf ESP32

De Java-server is succesvol getest met gesimuleerde HTTP-verzoeken via PowerShell. De daadwerkelijke HTTP-communicatie tussen de ESP32 en de Java-server is nog niet bevestigd.

**Status:** gedeeltelijk getest.

### 6.5 Java-waarschuwingen

Tijdens het starten van de Java-applicatie verschenen waarschuwingen over native access van de SQLite JDBC-bibliotheek. Deze waarschuwingen verhinderden de werking van de applicatie niet.

**Status:** aandachtspunt voor toekomstige Java-versies.

## 7. Samenvatting testresultaten

| Testonderdeel | Resultaat |
|---|---|
| Java-opstarttest | Geslaagd |
| Unit tests | 17/17 geslaagd |
| HTTP-integratietests | 6/6 functioneel geslaagd |
| SQLite-integratietest | Geslaagd |
| Dashboard en grafiek | Geslaagd |
| ATtiny85 compilatie | Geslaagd |
| ESP32 SPI compilatie | Geslaagd |
| ESP32 IR compilatie | Geslaagd |
| Fysieke IR-sensor | Niet bevestigd |
| ESP32-upload | Niet opgelost |
| Fysieke ESP32-HTTP-communicatie | Niet bevestigd |

## 8. Conclusie

De uitgevoerde unit tests, Java-integratietests en compilatietests zijn succesvol afgerond.

De Java-applicatie kan meetgegevens ontvangen, valideren, verwerken, omrekenen naar weerstandswaarden, opslaan in een SQLite-database en weergeven in een dashboard met een dynamische spanningsgrafiek.

De opgeslagen gegevens blijven beschikbaar nadat de applicatie opnieuw wordt gestart.

De ATtiny85- en ESP32-programma's kunnen succesvol worden gecompileerd. Door het openstaande ESP32-uploadprobleem kan echter nog niet worden geconcludeerd dat de volledige fysieke slimmemeterkast correct functioneert.

De Java-software is succesvol getest met gesimuleerde meetgegevens. Voor volledige systeemvalidatie zijn aanvullende fysieke hardwaretests noodzakelijk.