#include <Arduino.h>
#include <SPI.h>
#include <string.h>

/**
 * Slimmemeter - ESP32
 *
 * Ontvangt vier bytes via SPI van de ATtiny85,
 * reconstrueert de oorspronkelijke spanningswaarde
 * en toont deze via de seriële monitor.
 */

// Chip Select-pin voor het selecteren van de ATtiny85.
const int csPin = 5;

// Buffer voor de ontvangen bytes en de gereconstrueerde spanning.
uint8_t ontvangenBytes[4];
float spanning = 0.0;

// Initialisatie van de ESP32.
void setup() {

    // Start seriële communicatie met een baudrate van 115200.
    Serial.begin(115200);

    // Configureer Chip Select als uitgang.
    // HIGH betekent dat de ATtiny85 niet geselecteerd is.
    pinMode(csPin, OUTPUT);
    digitalWrite(csPin, HIGH);

    // Initialiseer SPI met de volgende GPIO-pinnen:
    // SCK = 18, MISO = 19, MOSI = 23 en CS = 5.
    SPI.begin(18, 19, 23, csPin);
}

// Hoofdprogramma dat continu wordt uitgevoerd.
void loop() {

    // Start een SPI-transactie met een klokfrequentie van 10 kHz.
    // Gebruik MSB-first en SPI-modus 0.
    SPI.beginTransaction(
        SPISettings(10000, MSBFIRST, SPI_MODE0)
    );

    // Selecteer de ATtiny85 en geef deze tijd om zich voor te bereiden.
    digitalWrite(csPin, LOW);
    delayMicroseconds(500);

    // Ontvang de vier bytes van de 32-bits spanningswaarde.
    for (int i = 0; i < 4; i++) {

        // Verstuur een dummybyte om tegelijkertijd een byte te ontvangen.
        ontvangenBytes[i] = SPI.transfer(0x00);

        // Geef de ATtiny85 tijd om de volgende byte klaar te zetten.
        delayMicroseconds(500);
    }

    // Deselecteer de ATtiny85 en beëindig de SPI-transactie.
    digitalWrite(csPin, HIGH);
    SPI.endTransaction();

    // Reconstrueer de oorspronkelijke IEEE 754-float.
    memcpy(&spanning, ontvangenBytes, sizeof(spanning));

    // Toon de ontvangen bytes voor controle en foutopsporing.
    Serial.print("Ontvangen bytes: ");

    // Geef iedere ontvangen byte hexadecimaal weer.
    for (int i = 0; i < 4; i++) {
        Serial.print(ontvangenBytes[i], HEX);
        Serial.print(" ");
    }

    Serial.println();

    // Toon de gereconstrueerde spanning met drie decimalen.
    Serial.print("Spanning: ");
    Serial.print(spanning, 3);
    Serial.println(" V");

    // Wacht één seconde voordat de volgende meting wordt opgevraagd.
    delay(1000);
}