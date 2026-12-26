#include <Arduino.h>
#include <avr/io.h>
#include <string.h>

/**
 * Slimmemeter - ATtiny85
 *
 * Meet de analoge spanning van een potentiometer,
 * converteert de ADC-waarde naar een spanning in volt
 * en verstuurt deze als vier bytes via SPI naar de ESP32.
 */

// Pinaansluitingen voor SPI-communicatie.
const int mosiPin = 0;
const int misoPin = 1;
const int sckPin = 2;
const int csPin = 3;

// Analoge ingang voor de potentiometer.
const int potPin = A2;

// Gemeten spanning en buffer voor de vier float-bytes.
float spanning = 0.0;
uint8_t spanningsBytes[4];

// Initialisatie van de ATtiny85.
void setup() {

    // Configureer de analoge ingang en SPI-pinnen.
    pinMode(potPin, INPUT);
    pinMode(mosiPin, INPUT);
    pinMode(misoPin, INPUT);
    pinMode(sckPin, INPUT);

    // Gebruik een interne pull-up voor Chip Select.
    pinMode(csPin, INPUT_PULLUP);

    // Configureer de Universal Serial Interface (USI)
    // voor communicatie in drie-draadsmodus.
    USICR = (1 << USIWM0) | (1 << USICS1);

    // Wis de overflowvlag en reset de USI-teller.
    USISR = (1 << USIOIF);
}

// Verstuurt één byte via de USI-interface.
// Geeft false terug wanneer de master de overdracht afbreekt.
bool verstuurByte(uint8_t waarde) {

    // Plaats de te versturen byte in het USI-dataregister.
    USIDR = waarde;

    // Wis de overflowvlag en reset de teller.
    USISR = (1 << USIOIF);

    // Wacht totdat de volledige byte is overgedragen.
    while (!(USISR & (1 << USIOIF))) {

        // Stop wanneer de ESP32 Chip Select deactiveert.
        if (digitalRead(csPin) == HIGH) {
            return false;
        }
    }

    return true;
}

// Hoofdprogramma dat continu wordt uitgevoerd.
void loop() {

    // Lees de 10-bits ADC-waarde van de potentiometer (0-1023).
    int adcWaarde = analogRead(potPin);

    // Converteer de ADC-waarde naar een spanning van 0 tot 3,3 V.
    spanning = adcWaarde * (3.3 / 1023.0);

    // Kopieer de 32-bits IEEE 754-float naar vier afzonderlijke bytes.
    memcpy(spanningsBytes, &spanning, sizeof(spanning));

    // Start de overdracht wanneer de ESP32 Chip Select activeert.
    if (digitalRead(csPin) == LOW) {

        // Activeer MISO als uitgang tijdens de SPI-overdracht.
        pinMode(misoPin, OUTPUT);

        // Verzend de vier bytes van de gemeten spanning.
        for (int i = 0; i < 4; i++) {

            // Stop wanneer de overdracht wordt afgebroken.
            if (!verstuurByte(spanningsBytes[i])) {
                break;
            }
        }

        // Zet MISO terug naar ingang om de SPI-bus vrij te geven.
        pinMode(misoPin, INPUT);

        // Wacht totdat de ESP32 Chip Select deactiveert.
        while (digitalRead(csPin) == LOW) {
            delayMicroseconds(10);
        }
    }
}