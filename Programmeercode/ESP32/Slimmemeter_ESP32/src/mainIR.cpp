#include <Arduino.h>

/**
 * Slimmemeter - ESP32 IR-sensor
 *
 * Leest het digitale signaal van de infraroodsensor
 * en toont de ontvangen waarde via de seriële monitor.
 */

// GPIO-pin waarop het uitgangssignaal van de IR-sensor is aangesloten.
const int irPin = 27;

// Initialisatie van de ESP32.
void setup() {

    // Start seriële communicatie met een baudrate van 115200.
    Serial.begin(115200);

    // Configureer de aansluiting van de IR-sensor als digitale ingang.
    pinMode(irPin, INPUT);
}

// Hoofdprogramma dat continu wordt uitgevoerd.
void loop() {

    // Lees de digitale uitgangswaarde van de IR-sensor (0 of 1).
    int irWaarde = digitalRead(irPin);

    // Toon de ontvangen sensorwaarde in de seriële monitor.
    Serial.print("IR-waarde: ");
    Serial.println(irWaarde);

    // Wacht 500 milliseconden voordat de volgende meting plaatsvindt.
    delay(500);
}