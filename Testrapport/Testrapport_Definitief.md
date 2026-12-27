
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

Controleren of het ESP32-programma voor SPI,
IR en HTTP succesvol kan worden gecompileerd.

### Gebruikt bestand

    mainHTTP.cpp

### Testcommando

    pio run -e HTTP

### Werkelijk resultaat

- Compilatie succesvol.
- RAM-gebruik: ongeveer 8,7%.
- Flashgeheugen: ongeveer 26,6%.

### Beperking

De WiFi-functionaliteit is uitgeschakeld omdat
de externe antenne nog niet beschikbaar is.

Deze test bewijst uitsluitend dat de software
succesvol kan worden gecompileerd.

### Status

GESLAAGD – COMPILATIE

### Bewijsmateriaal

![HTTP-build](ESP32_HTTP_Build_geslaagd.png)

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

## 29. SQLite-ophaaltest

### Doel

Controleren of opgeslagen meetgegevens behouden
blijven nadat de Java-applicatie wordt afgesloten.

### Testprocedure

1. Verstuur meerdere meetgegevens.
2. Sluit de Java-applicatie.
3. Start de Java-applicatie opnieuw.
4. Controleer de meetgeschiedenis.

### Werkelijk resultaat

Eerder opgeslagen meetgegevens worden opnieuw
opgehaald en weergegeven.

### Status

GESLAAGD

### Bewijsmateriaal

![SQLite-ophaaltest](SQLite_ophalen_test_geslaagd.png)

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

Controleren of programmeercode en documentatie
met Git kunnen worden beheerd.

### Testprocedure

1. Controleer de repository.
2. Voeg gewijzigde bestanden toe.
3. Maak een commit.
4. Push de wijzigingen.
5. Controleer de status.

### Werkelijk resultaat

Eerdere commits en pushes zijn succesvol uitgevoerd.

De laatste hardwarewijzigingen en documentatie
moeten nog definitief worden gecommit.

### Status

GESLAAGD – EERDERE VERSIE

### Bewijsmateriaal

![Git-versiebeheer](Git_Versiebeheer_geslaagd.png)

## 34. Draadloze ESP32 HTTP-integratietest

### Doel

Controleren of de ESP32 daadwerkelijk
meetgegevens via WiFi naar Java verstuurt.

### Geplande testprocedure

1. Sluit een geschikte externe WiFi-antenne aan.
2. Configureer de lokale WiFi-instellingen.
3. Controleer het actuele IP-adres van de computer.
4. Start de Java-server.
5. Upload het HTTP-programma.
6. Controleer de WiFi-verbinding.
7. Controleer de HTTP-statuscode.
8. Controleer het dashboard.
9. Controleer de databaseopslag.

### Verwacht resultaat

- ESP32 verbonden met WiFi.
- HTTP-statuscode 200.
- Meetgegevens ontvangen.
- Database bijgewerkt.
- Dashboard bijgewerkt.

### Werkelijk resultaat

Nog niet beschikbaar.

### Status

NIET UITGEVOERD

### Reden

De ESP32-WROOM-32U heeft een geschikte externe
WiFi-antenne nodig.

Deze antenne is momenteel niet beschikbaar.

## 35. Volledige systeemtest

### Doel

Controleren of alle hardware- en softwareonderdelen
als één compleet systeem functioneren.

### Geplande gegevensstroom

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

### Acceptatiecriteria

- Spanning verandert bij het draaien aan de potentiometer.
- IR-detectie verandert bij objectdetectie.
- ESP32 verstuurt beide meetwaarden.
- Java ontvangt beide meetwaarden.
- Weerstand wordt correct berekend.
- Meetgegevens worden opgeslagen.
- Dashboard wordt automatisch bijgewerkt.
- Meetgegevens blijven behouden na een herstart.

### Werkelijk resultaat

De afzonderlijke onderdelen en verschillende
integraties zijn succesvol getest.

De volledige draadloze gegevensketen is nog
niet getest.

### Status

NIET UITGEVOERD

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
| Git-versiebeheer eerdere versie | Geslaagd |
| Draadloze ESP32 HTTP-test | Niet uitgevoerd |
| Volledige systeemtest | Niet uitgevoerd |
| Peer-code-review | Openstaand |

## 38. Bekende beperkingen

- De externe WiFi-antenne ontbreekt.
- De draadloze ESP32 HTTP-communicatie is nog niet getest.
- De volledige systeemtest is nog niet uitgevoerd.
- De peer-code-review moet nog worden uitgevoerd.
- Het lokale IP-adres kan veranderen.
- De berekende weerstand gaat uit van een lineaire
  potentiometer met een totale weerstand van 10 kΩ.
- De gemeten spanning is niet onafhankelijk met een
  multimeter gevalideerd.
- De HTTP-server is bedoeld voor een vertrouwd lokaal
  netwerk en bevat geen uitgebreide authenticatie.

## 39. Openstaande werkzaamheden

- [ ] Externe WiFi-antenne verkrijgen.
- [ ] Draadloze HTTP-integratietest uitvoeren.
- [ ] Volledige systeemtest uitvoeren.
- [ ] Peer-code-review uitvoeren.
- [ ] Nieuwe testbewijzen toevoegen.
- [ ] Diagrammen definitief controleren.
- [ ] Documentatie actualiseren.
- [ ] Laatste Git-commit en push uitvoeren.
- [ ] Definitief ZIP-bestand maken.
- [ ] Project inleveren via Brightspace.

## 40. Eindconclusie

De analoge spanningsmeting, SPI-communicatie,
IR-detectie en gecombineerde ESP32-uitlezing
zijn succesvol getest.

De Java-applicatie kan meetgegevens ontvangen,
verwerken, opslaan en visualiseren.

Alle 17 uitgevoerde Java-unit tests zijn geslaagd.

De SQLite-database bewaart de meetgegevens en
kan deze na het opnieuw starten van de
applicatie ophalen.

De ESP32 HTTP-software is succesvol gecompileerd.

De Java HTTP-server is succesvol getest via
het lokale IPv4-adres van de computer.

De volledige draadloze werking kan nog niet
worden bevestigd vanwege de ontbrekende
externe WiFi-antenne.

Na uitvoering van de draadloze integratietest,
volledige systeemtest en peer-code-review
kan de definitieve projectstatus worden vastgesteld.
