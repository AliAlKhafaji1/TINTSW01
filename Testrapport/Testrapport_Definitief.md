
# Definitief testrapport – Slimmemeterkast

## 1. Algemene gegevens

- Cursus: TINTSW01
- Project: Slimmemeterkast
- Auteur: [Eigen naam]
- Studentnummer: [Eigen studentnummer]
- Status: In afronding

## 2. Inleiding

Dit testrapport beschrijft de uitgevoerde hardwaretests,
softwaretests, unit tests en integratietests van het
Slimmemeterkast-project.

Het doel van de tests is controleren of de verschillende
onderdelen correct functioneren en meetgegevens kunnen
verzamelen, verwerken, opslaan en visualiseren.

## 3. Testomgeving

### Hardware

- ATtiny85
- ESP32-WROOM-32U DevKitC V4
- Arduino Uno
- Potentiometer
- IR-sensor
- Breadboard
- Jumperdraden
- USB-kabels

### Software

- Visual Studio Code
- PlatformIO
- Arduino Framework
- C++
- Java
- Java Swing
- SQLite
- SQLite JDBC
- Windows PowerShell
- Git

## 4. Testmethode

De volgende testmethoden zijn toegepast:

- Compilatietests
- Uploadtests
- Functionele hardwaretests
- Unit tests
- Communicatietests
- Integratietests
- Databaseopslagtests
- Visualisatietests

Per test wordt gecontroleerd of het werkelijke resultaat
overeenkomt met het verwachte resultaat.

## 5. ATtiny85-compilatietest

### Doel

Controleren of de programmeercode van de ATtiny85
zonder compilatiefouten kan worden gebouwd.

### Verwacht resultaat

- Succesvolle compilatie.
- Geheugengebruik binnen de beschikbare capaciteit.

### Werkelijk resultaat

- Compilatie geslaagd.
- RAM-gebruik: 17 van 512 bytes.
- Flashgeheugen: 1116 van 8192 bytes.

### Status

GESLAAGD

### Bewijsmateriaal

![ATtiny85-compilatietest](ATtiny85_Build_geslaagd.png)

## 6. Analoge spanningsmeting

### Doel

Controleren of de ATtiny85 de analoge spanning van
de potentiometer kan uitlezen.

### Testprocedure

1. Sluit de potentiometer aan.
2. Lees de analoge waarde uit.
3. Bereken de spanning.
4. Verander de positie van de potentiometer.
5. Controleer de ontvangen meetwaarden.

### Verwacht resultaat

De berekende spanning verandert tussen ongeveer
0 en 3,3 V.

### Werkelijk resultaat

De ontvangen spanningswaarde verandert wanneer
de potentiometer wordt verdraaid.

### Status

GESLAAGD

## 7. Float-conversie

### Doel

Controleren of een 32-bit float kan worden omgezet
naar vier bytes en opnieuw kan worden gereconstrueerd.

### Verwacht resultaat

De gereconstrueerde float komt overeen met de
oorspronkelijke spanningswaarde.

### Werkelijk resultaat

De ESP32 reconstrueert de ontvangen vier bytes
tot een spanningswaarde.

### Status

GESLAAGD

## 8. SPI-communicatietest

### Doel

Controleren of de ATtiny85 spanningswaarden via SPI
naar de ESP32 kan versturen.

### Testinstellingen

- SPI-master: ESP32
- SPI-slave: ATtiny85
- Klokfrequentie: 10.000 Hz
- Bitvolgorde: MSB FIRST
- SPI-modus: MODE 0
- Gegevenslengte: 4 bytes

### Verwacht resultaat

De ESP32 ontvangt vier bytes en reconstrueert
de spanningswaarde.

### Werkelijk resultaat

De ESP32 ontvangt verschillende spanningswaarden
wanneer de potentiometer wordt verdraaid.

### Status

GESLAAGD

### Bewijsmateriaal

![SPI-spanningsmeting](SPI_spanningsmeting_geslaagd.png)

![SPI PB4-test](SPI_PB4_test_geslaagd.png)

## 9. ESP32 SPI-compilatietest

### Testcommando

    pio run -e SPI

### Verwacht resultaat

Succesvolle compilatie.

### Werkelijk resultaat

De SPI-omgeving is succesvol gecompileerd.

### Status

GESLAAGD

### Bewijsmateriaal

![ESP32 SPI-build](ESP32_SPI_Build_geslaagd.png)

## 10. ESP32 IR-compilatietest

### Testcommando

    pio run -e IR

### Verwacht resultaat

Succesvolle compilatie van de IR-software.

### Werkelijk resultaat

De IR-omgeving is succesvol gecompileerd.

### Status

GESLAAGD

### Bewijsmateriaal

![ESP32 IR-build](ESP32_IR_Build_geslaagd.png)

## 11. Hardwareprobleem oorspronkelijke ESP32

### Probleemomschrijving

Tijdens het programmeren van de oorspronkelijke ESP32
ontstonden foutmeldingen met betrekking tot het
flashgeheugen.

Hierdoor kon de nieuwe firmware niet betrouwbaar
worden geüpload.

### Onderzoek

- Upload opnieuw uitgevoerd.
- Seriële verbinding gecontroleerd.
- PlatformIO-configuratie gecontroleerd.
- Flashgeheugenmeldingen onderzocht.

### Resultaat

De uploadproblemen bleven aanwezig.

Een hardwareprobleem werd vermoed, maar de exacte
oorzaak is niet definitief vastgesteld.

### Oplossing

De oorspronkelijke ESP32 is vervangen door een
ESP32-WROOM-32U DevKitC V4.

### Bewijsmateriaal

![Flashgeheugendiagnose](ESP32_Flashgeheugen_Diagnose.png)

## 12. Nieuwe ESP32-uploadtest

### Doel

Controleren of de vervangende ESP32 succesvol
kan worden geprogrammeerd.

### Testcommando

    pio run -e IR -t upload

### Verwacht resultaat

- Firmware succesvol geschreven.
- Verificatie van de geschreven gegevens.
- Succesvolle herstart.

### Werkelijk resultaat

De upload is succesvol uitgevoerd.

De geschreven gegevens zijn geverifieerd.

### Status

GESLAAGD

### Bewijsmateriaal

![Nieuwe ESP32-uploadtest](ESP32_Nieuwe_Uploadtest_geslaagd.png)

## 13. Nieuwe ESP32-opstarttest

### Testcommando

    pio device monitor -p COM5 -b 115200

### Verwacht resultaat

De ESP32 start op en toont gegevens in de
seriële monitor.

### Werkelijk resultaat

De ESP32 start correct op en toont IR-waarden.

### Status

GESLAAGD

### Bewijsmateriaal

![ESP32-opstarttest](ESP32_Nieuwe_Opstarttest_geslaagd.png)

## 14. IR-sensortest

### Doel

Controleren of de ESP32 objectdetectie kan uitlezen.

### Aansluitingen

- VCC: 3,3 V
- GND: GND
- OUT: GPIO27

### Testgevallen

| Test | Verwacht | Werkelijk | Status |
|---|---|---|---|
| Object aanwezig | LOW / 0 | 0 | Geslaagd |
| Object afwezig | HIGH / 1 | 1 | Geslaagd |

### Conclusie

De IR-sensor functioneert volgens het
active-LOW-principe.

### Status

GESLAAGD

### Bewijsmateriaal

![IR-sensortest](IR_test_geslaagd.png)

## 15. SPI-hertest nieuwe ESP32

### Doel

Controleren of de SPI-communicatie ook werkt
met de vervangende ESP32.

### Testprocedure

1. Sluit de ATtiny85 aan op de ESP32.
2. Upload het SPI-programma.
3. Open de seriële monitor.
4. Verander de potentiometerstand.
5. Controleer de ontvangen spanning.

### Werkelijk resultaat

De ontvangen spanningswaarden veranderen wanneer
de potentiometer wordt verdraaid.

### Status

GESLAAGD

### Bewijsmateriaal

![SPI-hertest](ESP32_Nieuwe_SPI_Hertest_geslaagd.png)

## 16. Gecombineerde SPI- en IR-integratietest

### Doel

Controleren of de ESP32 beide soorten meetgegevens
binnen hetzelfde programma kan uitlezen.

### Gebruikt bestand

    mainCombined.cpp

### Testprocedure

1. Upload het Combined-programma.
2. Open de seriële monitor.
3. Draai aan de potentiometer.
4. Houd een hand voor de IR-sensor.
5. Verwijder de hand.
6. Controleer beide meetwaarden.

### Verwacht resultaat

- De spanning verandert met de potentiometerstand.
- De detectiewaarde verandert tussen true en false.

### Werkelijk resultaat

| Testonderdeel | Resultaat |
|---|---|
| Minimumspanning | 0,000 V |
| Tussenspanning | 1,271 V |
| Tussenspanning | 2,755 V |
| Maximumspanning | 3,300 V |
| Detectie aanwezig | true |
| Detectie afwezig | false |

Beide soorten meetgegevens worden binnen hetzelfde
programma uitgelezen.

### Status

GESLAAGD

### Bewijsmateriaal

![SPI- en IR-integratietest](ESP32_SPI_IR_Integratietest_geslaagd.png)

## 17. Combined-compilatietest

### Testcommando

    pio run -e Combined

### Werkelijk resultaat

- Compilatie succesvol.
- RAM-gebruik: ongeveer 6,8%.
- Flashgeheugen: ongeveer 20,8%.

### Status

GESLAAGD

### Bewijsmateriaal

![Combined-build](ESP32_Combined_Build_geslaagd.png)

## 18. HTTP-compilatietest

### Doel

Controleren of het ESP32-programma voor SPI, IR en HTTP succesvol kan worden gecompileerd met ingeschakelde WiFi-functionaliteit.

### Gebruikt bestand

    mainHTTP.cpp

### Testcommando

    pio run -e HTTP

### Werkelijk resultaat

- Compilatie succesvol.
- WiFi-functionaliteit ingeschakeld.
- RAM-gebruik: 14,9%.
- Flashgeheugen: 77,5%.
- WiFi-instellingen ondergebracht in secrets.h.

### Status

GESLAAGD

### Bewijsmateriaal

![HTTP-build](ESP32_HTTP_Build_geslaagd.png)

![Secrets-compilatietest](ESP32_Secrets_Compilatietest.png)

## 19. Java-opstarttest

### Doel

Controleren of de Java-applicatie correct opstart.

### Testprocedure

1. Open het Java-project.
2. Start Main.java.
3. Controleer de console.
4. Controleer het dashboard.
5. Controleer de databaseverbinding.

### Werkelijk resultaat

- Java-applicatie gestart.
- HTTP-server gestart.
- SQLite-database geïnitialiseerd.
- Opgeslagen meetgegevens opgehaald.
- Dashboard geopend.

### Status

GESLAAGD

### Bewijsmateriaal

![Java-opstarttest](Java_opstarttest_geslaagd.png)

## 20. Java-spanningsmetingen

### Doel

Controleren of de Java-applicatie verschillende
spanningswaarden kan weergeven.

### Testgevallen

- Minimumspanning.
- Tussenspanning.
- Maximumspanning.

### Werkelijk resultaat

De Java-applicatie geeft verschillende ontvangen
spanningswaarden weer.

### Status

GESLAAGD

### Bewijsmateriaal

![Minimumspanning](Java_spanning_minimum.png)

![Tussenspanning](Java_spanning_midden.png)

![Maximumspanning](Java_spanning_maximum.png)

## 21. Unit test WeerstandCalculator

### Doel

Controleren of de weerstandsberekening correcte
resultaten oplevert en ongeldige invoer afwijst.

### Gebruikte formule

    R = (U / 3,3) × 10.000

### Testresultaten

| Test | Invoer | Verwacht | Status |
|---|---|---|---|
| Minimum | 0,000 V | 0 ohm | Geslaagd |
| 25 procent | 0,825 V | 2500 ohm | Geslaagd |
| 50 procent | 1,650 V | 5000 ohm | Geslaagd |
| 75 procent | 2,475 V | 7500 ohm | Geslaagd |
| Maximum | 3,300 V | 10000 ohm | Geslaagd |
| Ongeldig laag | -1 V | Afwijzing | Geslaagd |
| Ongeldig hoog | 4 V | Afwijzing | Geslaagd |

### Resultaat

7 van 7 tests geslaagd.

### Bewijsmateriaal

![WeerstandCalculatorTest](UnitTest_WeerstandCalculator_geslaagd.png)

![Weerstandsberekening](Weerstandsberekening_test_geslaagd.png)

## 22. Unit test SpanningsMeting

### Doel

Controleren of geldige spanningswaarden worden
geaccepteerd en ongeldige waarden worden afgewezen.

### Testresultaten

| Test | Invoer | Verwacht | Status |
|---|---|---|---|
| Normale spanning | 1,65 V | Accepteren | Geslaagd |
| Minimum | 0 V | Accepteren | Geslaagd |
| Maximum | 3,3 V | Accepteren | Geslaagd |
| Negatieve spanning | -1 V | Afwijzen | Geslaagd |
| Te hoge spanning | 4 V | Afwijzen | Geslaagd |
| NaN | NaN | Afwijzen | Geslaagd |
| Oneindige waarde | Infinity | Afwijzen | Geslaagd |

### Resultaat

7 van 7 tests geslaagd.

### Bewijsmateriaal

![SpanningsMetingTest](UnitTest_SpanningsMeting_geslaagd.png)

## 23. Unit test DetectieMeting

### Doel

Controleren of digitale detectiewaarden correct
worden opgeslagen en aangepast.

### Testresultaten

| Test | Verwacht | Status |
|---|---|---|
| Detectie true | Gedetecteerd | Geslaagd |
| Detectie false | Niet gedetecteerd | Geslaagd |
| Setter wijzigen | Waarde verandert correct | Geslaagd |

### Resultaat

3 van 3 tests geslaagd.

### Bewijsmateriaal

![DetectieMetingTest](UnitTest_DetectieMeting_geslaagd.png)

## 24. Definitieve unit-testcontrole

| Testklasse | Geslaagd | Totaal |
|---|---|---|
| WeerstandCalculatorTest | 7 | 7 |
| SpanningsMetingTest | 7 | 7 |
| DetectieMetingTest | 3 | 3 |
| Totaal | 17 | 17 |

Alle uitgevoerde Java-unit tests zijn geslaagd.

### Bewijsmateriaal

![Definitieve unit tests](Java_Definitieve_UnitTests_geslaagd.png)

## 25. HTTP POST-test

### Doel

Controleren of de Java-server meetgegevens via
HTTP POST kan ontvangen.

### Testcommando

    Invoke-RestMethod -Uri "http://localhost:8080/ontvangen" -Method POST -ContentType "text/plain" -Body "1.650;true"

Dit commando is gebruikt voordat de server werd
aangepast naar het lokale IPv4-adres.

### Verwacht resultaat

De server accepteert de meetgegevens en slaat
deze op.

### Werkelijk resultaat

De server geeft de melding:

    Meting ontvangen en opgeslagen

### Status

GESLAAGD

### Bewijsmateriaal

![HTTP POST-test](HTTP_POST_test_geslaagd.png)

## 26. HTTP GET-test

### Doel

Controleren of opgeslagen meetgegevens via HTTP
kunnen worden opgevraagd.

### Oorspronkelijk testcommando

    Invoke-RestMethod -Uri "http://localhost:8080/metingen" -Method GET

### Verwacht resultaat

De server retourneert de beschikbare meetgegevens.

### Werkelijk resultaat

De meetgegevens worden teruggegeven.

### Status

GESLAAGD

### Bewijsmateriaal

![HTTP GET en POST](HTTP_GET_POST_test_geslaagd.png)

## 27. HTTP-validatietest

### Doel

Controleren of ongeldige HTTP-verzoeken worden
afgewezen.

### Testgevallen

| Test | Verwacht | Status |
|---|---|---|
| Geldige spanning en detectie | Accepteren | Geslaagd |
| Ongeldige detectiewaarde abc | Afwijzen | Geslaagd |
| GET op POST-endpoint | HTTP 405 | Geslaagd |

### Conclusie

De geteste ongeldige verzoeken worden afgewezen.

### Status

GESLAAGD

## 28. SQLite-opslagtest

### Doel

Controleren of ontvangen meetgegevens worden
opgeslagen in de SQLite-database.

### Testprocedure

1. Start de Java-applicatie.
2. Verstuur een geldige meting.
3. Controleer de console.
4. Controleer de meetgeschiedenis.

### Verwacht resultaat

De spanning, weerstand, detectiewaarde en het
tijdstip worden opgeslagen.

### Werkelijk resultaat

De applicatie bevestigt dat de meting is opgeslagen.

### Status

GESLAAGD

### Bewijsmateriaal

![SQLite-opslagtest](SQLite_opslag_test_geslaagd.png)

## 29. SQLite-ophaaltest en herstarttest

### Doel

Controleren of opgeslagen meetgegevens behouden blijven nadat de Java-applicatie wordt afgesloten en opnieuw wordt gestart.

### Testprocedure

1. Start de Java-applicatie.
2. Ontvang meerdere meetgegevens.
3. Sluit de Java-applicatie af.
4. Start de Java-applicatie opnieuw.
5. Controleer de meetgeschiedenis en grafiek.

### Verwacht resultaat

- Eerder opgeslagen meetgegevens blijven behouden.
- Meetgegevens worden opnieuw opgehaald.
- Het dashboard toont de opgeslagen gegevens.

### Werkelijk resultaat

De eerder opgeslagen meetgegevens worden succesvol opgehaald uit de SQLite-database en opnieuw weergegeven in het dashboard.

### Status

GESLAAGD

### Bewijsmateriaal

![SQLite-ophaaltest](SQLite_ophalen_test_geslaagd.png)

![SQLite-herstarttest](SQLite_Database_Herstarttest.png)

## 30. Dashboard- en grafiekintegratietest

### Doel

Controleren of verschillende spanningswaarden
correct worden verwerkt en gevisualiseerd.

### Testgegevens

| Spanning | Detectie | Verwachte weerstand |
|---|---|---|
| 0,000 V | false | 0 ohm |
| 0,825 V | true | 2500 ohm |
| 1,650 V | false | 5000 ohm |
| 2,475 V | true | 7500 ohm |
| 3,300 V | false | 10000 ohm |

### Werkelijk resultaat

De vijf HTTP-metingen zijn ontvangen.

De spanningswaarden, weerstandswaarden,
detectiewaarden en grafiek zijn bijgewerkt.

### Status

GESLAAGD

### Bewijsmateriaal

![Dashboardintegratietest](Dashboard_Grafiek_integratietest_geslaagd.png)

## 31. Definitieve Java-applicatietest

### Doel

Controleren of de Java-onderdelen gezamenlijk
functioneren.

### Werkelijk resultaat

- HTTP-server actief.
- SQLite-database actief.
- Dashboard actief.
- Grafiek zichtbaar.
- 14 grafiekpunten.
- 28 meetobjecten.
- Actuele spanning: 3,300 V.
- Berekende weerstand: 10000 ohm.

### Status

GESLAAGD

### Bewijsmateriaal

![Definitieve Java-applicatietest](Java_Definitieve_Applicatietest_geslaagd.png)

## 32. Java HTTP-test via lokaal IP-adres

### Doel

Controleren of de Java-server HTTP-verzoeken
accepteert via het lokale IPv4-adres van de computer.

### Serveradres tijdens de test

    http://192.168.2.7:8080

### Testcommando

    Invoke-RestMethod -Uri "http://192.168.2.7:8080/ontvangen" -Method POST -ContentType "text/plain" -Body "1.650;true"

### Verwacht resultaat

- Spanning: 1,650 V.
- Weerstand: 5000 ohm.
- Detectie: Gedetecteerd.
- Nieuwe meting opgeslagen.
- Dashboard bijgewerkt.

### Werkelijk resultaat

| Onderdeel | Resultaat |
|---|---|
| HTTP POST | Geslaagd |
| Spanning | 1,650 V |
| Weerstand | 5000 ohm |
| Detectie | Gedetecteerd |
| Grafiekpunten | 15 |
| Meetobjecten | 30 |

### Status

GESLAAGD

### Beperking

Het HTTP-verzoek is uitgevoerd met PowerShell
op dezelfde computer als de Java-server.

Hiermee is nog niet aangetoond dat de ESP32
via WiFi verbinding kan maken met de server.

### Bewijsmateriaal

![Java HTTP-test lokaal IP](Java_HTTP_Lokaal_IP_Test_geslaagd.png)

## 33. Git-versiebeheertest

### Doel

Controleren of de programmeercode, documentatie en testresultaten correct worden beheerd met Git en GitHub.

### Testprocedure

1. Controleer de gewijzigde bestanden.
2. Controleer of secrets.h wordt genegeerd.
3. Voeg de gewijzigde bestanden toe.
4. Maak de Git-commits.
5. Push de wijzigingen naar GitHub.
6. Controleer de repositorystatus.

### Werkelijk resultaat

- WiFi-instellingen gescheiden van de programmeercode.
- secrets.h uitgesloten via .gitignore.
- secrets.example.h toegevoegd.
- Nieuwe testbewijzen toegevoegd.
- Git-commits succesvol uitgevoerd.
- Wijzigingen succesvol naar GitHub gepusht.
- Lokale repository gesynchroniseerd met origin/main.
- Geen openstaande wijzigingen op het moment van de test.

### Status

GESLAAGD

### Bewijsmateriaal

![Git-versiebeheer](Git_Versiebeheer_geslaagd.png)

![GitHub-push](GitHub_Definitieve_Push_Geslaagd.png)

## 34. Draadloze ESP32 HTTP-integratietest

### Doel

Controleren of de ESP32 daadwerkelijk meetgegevens via WiFi en HTTP naar de Java-applicatie verstuurt.

### Gebruikt bestand

    mainHTTP.cpp

### Testprocedure

1. Configureer de WiFi-instellingen via secrets.h.
2. Controleer het lokale IPv4-adres van de computer.
3. Start de Java-applicatie en HTTP-server.
4. Compileer het HTTP-programma.
5. Upload het programma naar de ESP32.
6. Open de seriële monitor.
7. Verander de positie van de potentiometer.
8. Test de IR-sensor.
9. Controleer de HTTP-statuscode.
10. Controleer het dashboard en de databaseopslag.

### Verwacht resultaat

- ESP32 verbonden met WiFi.
- HTTP-statuscode 200.
- Spanningswaarden correct ontvangen.
- IR-detectiewaarden correct ontvangen.
- SQLite-database bijgewerkt.
- Dashboard en grafiek automatisch bijgewerkt.

### Werkelijk resultaat

| Testonderdeel | Resultaat |
|---|---|
| WiFi-verbinding | Geslaagd |
| HTTP-communicatie | HTTP 200 |
| Spanningsmeting | Geslaagd |
| IR-detectie | Geslaagd |
| Java-ontvangst | Geslaagd |
| SQLite-opslag | Geslaagd |
| Dashboard | Geslaagd |
| Grafiek | Geslaagd |

### Conclusie

De ESP32 verstuurt succesvol meetgegevens via WiFi en HTTP naar de Java-applicatie. De ontvangen gegevens worden verwerkt, opgeslagen en gevisualiseerd.

### Status

GESLAAGD

### Bewijsmateriaal

![Draadloze HTTP-integratietest](ESP32_WiFi_HTTP_Java_Integratietest_geslaagd.png)

![ESP32-uploadtest](ESP32_Secrets_Upload_Succes.png)

![Integratietest met beveiligde WiFi-configuratie](ESP32_Secrets_Integratietest_Succes.png)

## 35. Volledige systeemtest

### Doel

Controleren of alle hardware- en softwareonderdelen gezamenlijk als één geïntegreerd systeem functioneren.

### Gegevensstroom

    Potentiometer
        |
        v
    ATtiny85
        |
        v
    SPI
        |
        v
    ESP32 + IR-sensor
        |
        v
    WiFi / HTTP
        |
        v
    Java-server
        |
        +-- Weerstandsberekening
        +-- SQLite-database
        +-- Dashboard en grafiek

### Acceptatiecriteria en testresultaten

| Acceptatiecriterium | Status |
|---|---|
| Analoge spanningsmeting | Geslaagd |
| SPI-communicatie | Geslaagd |
| IR-objectdetectie | Geslaagd |
| WiFi-verbinding | Geslaagd |
| HTTP-communicatie | Geslaagd |
| Java-ontvangst | Geslaagd |
| Weerstandsberekening | Geslaagd |
| SQLite-databaseopslag | Geslaagd |
| Automatische dashboardupdate | Geslaagd |
| Grafiekvisualisatie | Geslaagd |
| Gegevensbehoud na herstart | Geslaagd |

### Werkelijk resultaat

De hardware- en softwareonderdelen functioneren gezamenlijk. De meetgegevens worden verzameld, draadloos

## 36. Peer-code-review

De peer-code-review moet nog worden uitgevoerd.

De resultaten worden na uitvoering opgeslagen
in de map Code-review.

### Status

OPENSTAAND

## 37. Overzicht testresultaten

| Onderdeel | Status |
|---|---|
| ATtiny85-compilatie | Geslaagd |
| Analoge spanningsmeting | Geslaagd |
| Float-conversie | Geslaagd |
| SPI-communicatie | Geslaagd |
| ESP32 SPI-compilatie | Geslaagd |
| ESP32 IR-compilatie | Geslaagd |
| Nieuwe ESP32-upload | Geslaagd |
| Nieuwe ESP32-opstart | Geslaagd |
| IR-sensor | Geslaagd |
| SPI-hertest | Geslaagd |
| SPI- en IR-integratie | Geslaagd |
| Combined-compilatie | Geslaagd |
| HTTP-compilatie | Geslaagd |
| Java-opstart | Geslaagd |
| Java-spanningsmetingen | Geslaagd |
| WeerstandCalculatorTest | 7/7 |
| SpanningsMetingTest | 7/7 |
| DetectieMetingTest | 3/3 |
| HTTP POST | Geslaagd |
| HTTP GET | Geslaagd |
| HTTP-validatie | Geslaagd |
| SQLite-opslag | Geslaagd |
| SQLite-ophalen | Geslaagd |
| Dashboard | Geslaagd |
| Grafiek | Geslaagd |
| Java HTTP via lokaal IP | Geslaagd |
| Git-versiebeheer | Geslaagd |
| Draadloze ESP32 HTTP-test | Geslaagd |
| Volledige systeemtest | Geslaagd voor geteste functies |
| Peer-code-review | Openstaand |
| WiFi-configuratiebeveiliging | Geslaagd |
| Compilatietest met secrets.h | Geslaagd |
| Uploadtest met secrets.h | Geslaagd |
| Integratietest met secrets.h | Geslaagd |
| SQLite-herstarttest | Geslaagd |
| GitHub-push | Geslaagd |

### Samenvatting

- Alle 17 uitgevoerde Java-unit tests zijn geslaagd.
- De draadloze communicatie functioneert.
- De databaseopslag en het gegevensbehoud zijn getest.
- De WiFi-instellingen zijn gescheiden van de gedeelde programmeercode.
- De peer-code-review moet nog worden uitgevoerd.

## 38. Bekende beperkingen

- De peer-code-review moet nog worden uitgevoerd.
- Het lokale IPv4-adres van de Java-server kan veranderen.
- De ESP32 en Java-server moeten via het lokale netwerk bereikbaar zijn.
- De berekende weerstand gaat uit van een lineaire potentiometer met een totale weerstand van 10 kΩ.
- De gemeten spanning is niet onafhankelijk met een multimeter gevalideerd.
- De HTTP-server is bedoeld voor een vertrouwd lokaal netwerk en bevat geen uitgebreide authenticatie.
- De WiFi-instellingen moeten lokaal worden geconfigureerd in secrets.h.
- Het bestand secrets.h wordt om veiligheidsredenen niet opgenomen in de Git-repository.
- Nieuwe gebruikers moeten secrets.example.h gebruiken als configuratievoorbeeld.
- De werking gedurende langere perioden is nog niet afzonderlijk getest.
- De werking bij onverwachte netwerkonderbrekingen is nog niet afzonderlijk gevalideerd.

### Opgeloste beperkingen

- De draadloze ESP32 HTTP-communicatie is succesvol getest.
- De volledige gegevensketen is succesvol getest voor de uitgevoerde testgevallen.
- De SQLite-database behoudt meetgegevens na een herstart.
- De WiFi-instellingen zijn gescheiden van de gedeelde programmeercode.

## 39. Openstaande werkzaamheden

### Afgeronde werkzaamheden

- [x] Draadloze HTTP-integratietest uitvoeren.
- [x] Volledige systeemtest uitvoeren voor de geteste functies.
- [x] SQLite-herstarttest uitvoeren.
- [x] WiFi-instellingen beveiligen.
- [x] ESP32-compilatietest uitvoeren.
- [x] ESP32-uploadtest uitvoeren.
- [x] Nieuwe integratietestbewijzen toevoegen.
- [x] Programmeercode naar GitHub pushen.

### Resterende werkzaamheden

- [ ] Peer-code-review uitvoeren.
- [ ] De 19 Java-probleemmeldingen onderzoeken.
- [ ] Diagrammen definitief controleren.
- [ ] Documentatie actualiseren.
- [ ] Alle testbewijzen en bestandsverwijzingen controleren.
- [ ] Definitieve projectstructuur controleren.
- [ ] Laatste Git-commit en push uitvoeren.
- [ ] Definitief ZIP-bestand maken.
- [ ] Project inleveren via Brightspace.

## 40. Eindconclusie

De analoge spanningsmeting, SPI-communicatie,
IR-detectie en gecombineerde ESP32-uitlezing
zijn succesvol getest.

De ESP32 verstuurt meetgegevens via WiFi en HTTP
naar de Java-applicatie. De HTTP-server ontvangt
de gegevens met statuscode 200.

De Java-applicatie verwerkt de meetgegevens,
berekent de weerstand en visualiseert de
resultaten in het dashboard en de grafiek.

Alle 17 uitgevoerde Java-unit tests zijn geslaagd.

De SQLite-database slaat meetgegevens succesvol
op en behoudt deze na een herstart.

De WiFi-instellingen zijn ondergebracht in
secrets.h. Dit bestand wordt uitgesloten van
de Git-repository via .gitignore.

De compilatie, firmware-upload en draadloze
integratietest zijn na deze wijziging opnieuw
succesvol uitgevoerd.

De volledige gegevensketen functioneert voor
alle uitgevoerde functionele testgevallen.

De programmeercode en nieuwe testbewijzen zijn
succesvol naar GitHub gepusht.

Voordat het project definitief wordt ingeleverd,
moeten de peer-code-review, Java-probleemmeldingen,
diagrammen en documentatie nog worden gecontroleerd.

### Eindstatus

Functionele systeemtest: GESLAAGD

Projectstatus: IN AFRONDING

## 41. Beveiliging WiFi-instellingen

### Doel

Voorkomen dat persoonlijke WiFi-instellingen
in de gedeelde GitHub-repository terechtkomen.

### Uitgevoerde wijzigingen

- secrets.h aangemaakt.
- WiFi-instellingen verplaatst naar secrets.h.
- secrets.h toegevoegd aan .gitignore.
- secrets.example.h aangemaakt.
- mainHTTP.cpp aangepast.

### Testresultaten

| Testonderdeel | Status |
|---|---|
| Uitsluiting via .gitignore | Geslaagd |
| Configuratievoorbeeld | Geslaagd |
| HTTP-compilatie | Geslaagd |
| ESP32-firmware-upload | Geslaagd |
| WiFi-verbinding | Geslaagd |
| HTTP-statuscode 200 | Geslaagd |
| Java-ontvangst | Geslaagd |
| SQLite-opslag | Geslaagd |
| GitHub-push | Geslaagd |

### Conclusie

De persoonlijke WiFi-instellingen worden lokaal
bewaard en zijn gescheiden van de gedeelde
programmeercode.

De functionele werking is na de wijzigingen
succesvol opnieuw getest.

De volledige Git-geschiedenis is niet
uitputtend gecontroleerd.

### Status

GESLAAGD VOOR DE UITGEVOERDE TESTS

### Bewijsmateriaal

![Compilatietest](ESP32_Secrets_Compilatietest.png)

![Uploadtest](ESP32_Secrets_Upload_Succes.png)

![Integratietest](ESP32_Secrets_Integratietest_Succes.png)

## 42. Definitieve technische code-review

### 42.1 Doel

Het doel van de technische code-review is het controleren van de Java-programmeercode op functionaliteit, betrouwbaarheid, veiligheid, onderhoudbaarheid en objectgeoriënteerde programmeerprincipes.

### 42.2 Gecontroleerde Java-klassen

| Java-klasse | Status |
|---|---|
| Main.java | Gecontroleerd |
| DatabaseManager.java | Gecontroleerd |
| SlimmemeterServer.java | Gecontroleerd |
| PostHandler.java | Gecontroleerd |
| GetHandler.java | Gecontroleerd |
| RequestHandler.java | Gecontroleerd |
| SlimmemeterGUI.java | Gecontroleerd |
| SpanningsGrafiek.java | Gecontroleerd |
| Meting.java | Gecontroleerd |
| SpanningsMeting.java | Gecontroleerd |
| DetectieMeting.java | Gecontroleerd |
| WeerstandCalculator.java | Gecontroleerd |

### 42.3 Positieve bevindingen

- Correcte toepassing van encapsulatie, abstractie, overerving en polymorfisme.
- Validatie van spanningswaarden tussen 0 en 3,3 volt.
- Bescherming tegen NaN en oneindige spanningswaarden.
- Gebruik van PreparedStatement voor veilige SQL-invoer.
- Automatisch sluiten van databaseverbindingen en uitvoerstromen.
- Gesynchroniseerde toegang tot de gedeelde meetlijst.
- Automatische vernieuwing van het grafische dashboard.
- Beperking van de grafiek tot maximaal 100 zichtbare