
# TINTSW01 – Slimmemeterkast

## 1. Projectomschrijving

Dit project is ontwikkeld voor de cursus TINTSW01.

Het doel van het project is het ontwikkelen van een slim meetsysteem dat analoge spanningen en digitale detectiewaarden verzamelt, verwerkt, opslaat en visualiseert.

Het systeem bestaat uit een ATtiny85, een ESP32, een potentiometer, een IR-sensor en een Java-applicatie met een SQLite-database.

## 2. Projectdoelstellingen

- Analoge spanningen meten met de ATtiny85.
- ADC-waarden omzetten naar spanningswaarden.
- Spanningswaarden als 32-bit floats versturen via SPI.
- Meetgegevens ontvangen met de ESP32.
- Digitale detectiewaarden uitlezen met een IR-sensor.
- Meetgegevens versturen via HTTP.
- Meetgegevens verwerken met een Java-server.
- Weerstandswaarden berekenen.
- Meetgegevens opslaan in SQLite.
- Opgeslagen meetgegevens opnieuw ophalen.
- Meetgegevens visualiseren in een grafische interface.
- Objectgeoriënteerde programmeertechnieken toepassen.
- Software testen en documenteren.
- Versiebeheer toepassen met Git.

## 3. Gebruikte hardware

| Component | Functie |
|---|---|
| ATtiny85 | Analoge spanningsmeting |
| ESP32-WROOM-32U DevKitC V4 | SPI, IR en HTTP-communicatie |
| Potentiometer | Simuleren van variabele meetwaarden |
| IR-sensor | Objectdetectie |
| Breadboard | Opbouwen van de schakeling |
| Jumperdraden | Verbinden van componenten |
| Arduino Uno | Programmeren van de ATtiny85 |
| USB-C-kabel | Voeding en programmering van de ESP32 |
| Externe 2,4 GHz WiFi-antenne | Benodigd voor draadloze communicatie; nog niet beschikbaar |

De uiteindelijke meetschakeling werkt met een voedingsspanning van 3,3 V.

## 4. Gebruikte software

- Visual Studio Code
- PlatformIO
- Arduino Framework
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
- Windows PowerShell

## 5. Systeemarchitectuur

De gegevensverwerking verloopt volgens onderstaande architectuur:

Potentiometer
    |
    v
ATtiny85
    |
    | SPI – 32-bit float
    v
ESP32 <--- IR-sensor
    |
    | HTTP POST
    v
Java HTTP-server
    |
    +-- Weerstandsberekening
    |
    +-- SQLite-database
    |
    +-- Java-dashboard

De SPI-communicatie en IR-detectie zijn gezamenlijk getest.

De HTTP-verbinding tussen de ESP32 en Java is voorbereid, maar nog niet draadloos getest vanwege de ontbrekende externe WiFi-antenne.

## 6. Hardwareaansluitingen

### 6.1 ATtiny85 naar ESP32

| ATtiny85 fysieke pin | Functie | ESP32 |
|---|---|---|
| 1 | RESET | Niet aangesloten tijdens gebruik |
| 2 | PB3 / CS | GPIO5 |
| 3 | PB4 / ADC2 | Middelste pin potentiometer |
| 4 | GND | GND |
| 5 | PB0 / MOSI | GPIO23 |
| 6 | PB1 / MISO | GPIO19 |
| 7 | PB2 / SCK | GPIO18 |
| 8 | VCC | 3,3 V |

### 6.2 Potentiometer

| Aansluiting | Verbinding |
|---|---|
| Buitenste aansluiting 1 | 3,3 V |
| Middelste aansluiting | ATtiny85 fysieke pin 3 |
| Buitenste aansluiting 2 | GND |

### 6.3 IR-sensor

| IR-sensor | ESP32 |
|---|---|
| VCC | 3,3 V |
| GND | GND |
| OUT | GPIO27 |

De gebruikte IR-sensor werkt volgens het active-LOW-principe.

- LOW: object gedetecteerd.
- HIGH: geen object gedetecteerd.

## 7. Werking van de ATtiny85

De ATtiny85 leest de analoge spanning van de potentiometer uit.

De ADC heeft een resolutie van 10 bits en levert waarden tussen 0 en 1023.

De spanning wordt berekend met:

    U = ADC-waarde × (3,3 / 1023)

De berekende spanning wordt opgeslagen als een 32-bit float.

Met memcpy wordt de float omgezet naar vier bytes.

Deze vier bytes worden via SPI naar de ESP32 verstuurd.

## 8. SPI-communicatie

De ESP32 functioneert als SPI-master.

De ATtiny85 functioneert als SPI-slave.

De gebruikte instellingen zijn:

| Instelling | Waarde |
|---|---|
| SPI-klokfrequentie | 10.000 Hz |
| Bitvolgorde | MSB FIRST |
| SPI-modus | SPI MODE 0 |
| Gegevenslengte | 4 bytes |
| Gegevenstype | 32-bit float |

De ESP32 ontvangt vier bytes en reconstrueert deze tot de oorspronkelijke spanningswaarde.

De SPI-communicatie is succesvol getest met verschillende spanningen tussen 0 en 3,3 V.

## 9. ESP32-programma's

Het ESP32-project bevat vier afzonderlijke programma's.

| Bestand | Functie |
|---|---|
| main.cpp | SPI-spanningsmeting |
| mainIR.cpp | IR-detectie |
| mainCombined.cpp | Gecombineerde SPI- en IR-uitlezing |
| mainHTTP.cpp | SPI, IR en voorbereide HTTP-communicatie |

De afzonderlijke programma's kunnen worden gecompileerd met de bijbehorende PlatformIO-omgeving.

### SPI compileren

    pio run -e SPI

### IR compileren

    pio run -e IR

### Combined compileren

    pio run -e Combined

### HTTP compileren

    pio run -e HTTP

### Combined uploaden

    pio run -e Combined -t upload

### Seriële monitor openen

    pio device monitor -p COM5 -b 115200

De gebruikte COM-poort kan per computer verschillen.

## 10. Gecombineerde SPI- en IR-uitlezing

De ESP32 ontvangt de spanningswaarde van de ATtiny85 en leest tegelijkertijd de digitale uitgang van de IR-sensor uit.

Voorbeeld van de seriële uitvoer:

    Spanning: 1.650 V
    Detectie: false

    Spanning: 2.450 V
    Detectie: true

De gecombineerde uitlezing is succesvol getest.

## 11. HTTP-communicatie

De ESP32 is voorbereid om meetgegevens via HTTP POST naar de Java-server te versturen.

| Instelling | Waarde |
|---|---|
| Protocol | HTTP |
| Methode | POST |
| Poort | 8080 |
| Endpoint | /ontvangen |
| Content-Type | text/plain |

Voorbeeld van de gegevens:

    1.650;true

Het eerste gedeelte bevat de spanningswaarde.

Het tweede gedeelte bevat de detectiewaarde.

De HTTP-code is succesvol gecompileerd.

De Java-server is succesvol getest met HTTP-verzoeken via het lokale IP-adres van de computer.

De daadwerkelijke draadloze gegevensoverdracht vanaf de ESP32 moet nog worden getest.

## 12. Java-applicatie

De Java-applicatie ontvangt, verwerkt, bewaart en visualiseert de meetgegevens.

De applicatie is opgebouwd uit meerdere klassen.

| Klasse | Verantwoordelijkheid |
|---|---|
| Main | Starten van de applicatie |
| Meting | Abstracte basisklasse voor meetgegevens |
| SpanningsMeting | Beheren van spanningswaarden |
| DetectieMeting | Beheren van detectiewaarden |
| WeerstandCalculator | Berekenen van weerstand |
| DatabaseManager | Beheren van SQLite-opslag |
| SlimmemeterServer | Beheren van de HTTP-server |
| RequestHandler | Gemeenschappelijke HTTP-functionaliteit |
| GetHandler | Ophalen van meetgegevens |
| PostHandler | Ontvangen en verwerken van meetgegevens |
| SlimmemeterGUI | Grafische gebruikersinterface |
| SpanningsGrafiek | Visualiseren van spanningswaarden |

## 13. Objectgeoriënteerd programmeren

### Encapsulatie

Variabelen worden waar mogelijk afgeschermd met private access modifiers.

Getters en setters worden gebruikt voor gecontroleerde toegang tot meetgegevens.

### Overerving

SpanningsMeting en DetectieMeting erven van de abstracte klasse Meting.

GetHandler en PostHandler erven van RequestHandler.

### Polymorfisme

Verschillende soorten meetgegevens worden opgeslagen in een gezamenlijke lijst van het type Meting.

De methode getWaarde() wordt door de verschillende meetklassen geïmplementeerd.

### Abstractie

De abstracte klasse Meting bevat gemeenschappelijke eigenschappen en definieert gedrag voor de verschillende soorten metingen.

## 14. Weerstandsberekening

De software berekent de weerstand op basis van de gemeten spanning.

Voor de gebruikte lineaire potentiometer wordt uitgegaan van een totale weerstand van 10.000 ohm.

De berekening is:

    R = (U / 3,3) × 10.000

Hierbij geldt:

- R = berekende weerstand in ohm.
- U = gemeten spanning in volt.
- 3,3 = voedingsspanning in volt.
- 10.000 = aangenomen totale weerstand van de potentiometer.

| Spanning | Berekende weerstand |
|---|---|
| 0,000 V | 0 ohm |
| 0,825 V | 2.500 ohm |
| 1,650 V | 5.000 ohm |
| 2,475 V | 7.500 ohm |
| 3,300 V | 10.000 ohm |

De berekening is gecontroleerd met unit tests.

## 15. SQLite-database

De Java-applicatie gebruikt een SQLite-database.

Bestandsnaam:

    slimmemeter.db

De database bevat de tabel metingen.

| Kolom | Gegevenstype |
|---|---|
| id | INTEGER |
| tijdstip | TEXT |
| spanning | REAL |
| weerstand | REAL |
| detectie | INTEGER |

De database bewaart de ontvangen en berekende meetgegevens.

Bij het opnieuw starten van de applicatie worden eerder opgeslagen meetgegevens opgehaald.

De databaseopslag en het opnieuw ophalen van gegevens zijn succesvol getest.

## 16. Grafische gebruikersinterface

De grafische gebruikersinterface is ontwikkeld met Java Swing.

Het dashboard toont:

- Actuele spanning.
- Actuele detectiestatus.
- Berekende weerstand in de meetgeschiedenis.
- Meetgeschiedenis.
- Spanningsgrafiek.
- Serverstatus.
- Aantal meetwaarden.

De interface wordt iedere seconde bijgewerkt.

## 17. HTTP-server starten en testen

Open het Java-project in Visual Studio Code.

Start Main.java via de Run-optie boven de main-methode.

De server gebruikt poort 8080.

Controleer het lokale IPv4-adres van de computer met:

    ipconfig

Het tijdens de test gebruikte lokale IP-adres was:

    192.168.2.7

Dit adres kan veranderen.

Het IP-adres in SlimmemeterServer.java en mainHTTP.cpp moet overeenkomen met het actuele lokale IP-adres van de computer.

### HTTP POST testen

Voer in PowerShell uit:

    Invoke-RestMethod -Uri "http://192.168.2.7:8080/ontvangen" -Method POST -ContentType "text/plain" -Body "1.650;true"

Verwachte reactie:

    Meting ontvangen en opgeslagen

### HTTP GET testen

    Invoke-RestMethod -Uri "http://192.168.2.7:8080/metingen" -Method GET

De server is bedoeld voor gebruik op een vertrouwd lokaal netwerk.

Er wordt geen openbare internettoegang ingesteld.

## 18. Unit tests

De volgende unit tests zijn uitgevoerd:

| Testklasse | Geslaagde tests |
|---|---|
| WeerstandCalculatorTest | 7 van 7 |
| SpanningsMetingTest | 7 van 7 |
| DetectieMetingTest | 3 van 3 |
| Totaal | 17 van 17 |

De unit tests controleren onder andere:

- Geldige spanningswaarden.
- Minimum- en maximumwaarden.
- Ongeldige spanningswaarden.
- Weerstandsberekeningen.
- Digitale detectiewaarden.
- Getters en setters.

## 19. Testresultaten

| Testonderdeel | Status |
|---|---|
| ATtiny85 compilatie | Geslaagd |
| ATtiny85 programmering | Geslaagd |
| Analoge spanningsmeting | Geslaagd |
| Float-conversie | Geslaagd |
| SPI-communicatie | Geslaagd |
| Nieuwe ESP32 programmeren | Geslaagd |
| IR-detectie | Geslaagd |
| SPI-hertest | Geslaagd |
| Gecombineerde SPI- en IR-uitlezing | Geslaagd |
| Combined-compilatie | Geslaagd |
| HTTP-compilatie | Geslaagd |
| Java-applicatie | Geslaagd |
| Lokale HTTP POST-test | Geslaagd |
| Lokale HTTP GET-test | Geslaagd |
| HTTP POST via lokaal IPv4-adres | Geslaagd |
| Weerstandsberekening | Geslaagd |
| SQLite-opslag | Geslaagd |
| SQLite-gegevens ophalen | Geslaagd |
| Dashboard | Geslaagd |
| Spanningsgrafiek | Geslaagd |
| Java-unit tests | 17 van 17 geslaagd |
| Draadloze ESP32 HTTP-test | Nog niet uitgevoerd |
| Volledige systeemtest via WiFi | Nog niet uitgevoerd |
| Peer-code-review | Nog niet uitgevoerd |

Het bijbehorende bewijsmateriaal wordt bewaard in de map Testrapport.

## 20. Hardwareproblemen en oplossingen

Tijdens de ontwikkeling ontstonden problemen met het programmeren van de oorspronkelijke ESP32.

Het flashgeheugen gaf foutmeldingen tijdens het uploaden.

De oorspronkelijke ESP32 is vervangen door een ESP32-WROOM-32U DevKitC V4.

Na de vervanging zijn de volgende onderdelen succesvol getest:

- Programmeren van de ESP32.
- Opstarten van de ESP32.
- IR-detectie.
- SPI-communicatie.
- Gecombineerde SPI- en IR-uitlezing.
- Compilatie van de HTTP-software.

De vervangende ESP32 beschikt over een aansluiting voor een externe WiFi-antenne.

Deze antenne is momenteel nog niet beschikbaar.

Daarom blijft de draadloze communicatie voorlopig uitgeschakeld.

## 21. Repositorystructuur

    TINTSW01/
    |
    |-- Code-review/
    |
    |-- Ontwerpen-en-diagrammen/
    |   |-- Architectuurdiagram/
    |   |-- Dataflowdiagram/
    |   |-- Klassediagram/
    |
    |-- Programmeercode/
    |   |-- ATtiny85/
    |   |-- ESP32/
    |   |-- Java/
    |
    |-- Testrapport/
    |
    |-- .gitattributes
    |-- .gitignore
    |-- README.md
    |-- TINTSW01.code-workspace

## 22. Ontwerpen en diagrammen

De documentatie bevat de volgende diagrammen:

- Architectuurdiagram.
- Dataflowdiagram.
- Klassediagram.

Deze diagrammen beschrijven de hardwarearchitectuur, gegevensverwerking en objectgeoriënteerde softwarestructuur.

De diagrammen moeten overeenkomen met de actuele implementatie en onderscheid maken tussen geteste en nog niet geteste communicatie.

## 23. Versiebeheer

Voor het versiebeheer wordt Git gebruikt.

De repository bevat de programmeercode, ontwerpen, documentatie en testresultaten.

Gegenereerde bestanden worden zoveel mogelijk uitgesloten met .gitignore.

Voorbeelden hiervan zijn:

- PlatformIO-buildbestanden.
- Java-classbestanden.
- Lokale databasebestanden.
- Tijdelijke bestanden.
- Logbestanden.
- Lokale configuratiebestanden met geheime gegevens.

WiFi-wachtwoorden worden niet opgenomen in de Git-repository.

## 24. Peer-code-review

De peer-code-review moet nog worden uitgevoerd.

Een medestudent moet de programmeercode beoordelen en feedback geven.

Daarnaast moet de programmeercode van een medestudent worden beoordeeld.

De resultaten worden opgeslagen in de map Code-review.

## 25. Openstaande werkzaamheden

- [ ] Geschikte externe 2,4 GHz WiFi-antenne verkrijgen.
- [ ] WiFi-configuratie lokaal instellen.
- [ ] HTTP-programma uploaden naar de ESP32.
- [ ] Draadloze HTTP-communicatie testen.
- [ ] Volledige systeemtest uitvoeren.
- [ ] Peer-code-review uitvoeren en ontvangen.
- [ ] Definitieve diagrammen controleren.
- [ ] Testrapport actualiseren.
- [ ] Laatste wijzigingen committen en pushen.
- [ ] Definitief ZIP-bestand maken.
- [ ] Project inleveren via Brightspace.

## 26. Conclusie

Het Slimmemeterkast-project beschikt over een werkende analoge spanningsmeting, SPI-communicatie, digitale IR-detectie, Java-server, weerstandsberekening, SQLite-database en grafische gebruikersinterface.

De gecombineerde SPI- en IR-uitlezing is succesvol getest.

De HTTP-software voor de ESP32 is voorbereid en succesvol gecompileerd.

De Java-server kan HTTP-verzoeken via het lokale IP-adres verwerken en de ontvangen meetgegevens opslaan en visualiseren.

De volledige draadloze communicatie moet nog worden gevalideerd zodra een geschikte externe WiFi-antenne beschikbaar is.

Ook de peer-code-review moet nog worden afgerond.

## 27. Projectgegevens

- Cursus: TINTSW01
- Project: Slimmemeterkast
- Auteur: [Eigen naam]
- Studentnummer: [Eigen studentnummer, indien vereist]
- Projectstatus: In afronding
