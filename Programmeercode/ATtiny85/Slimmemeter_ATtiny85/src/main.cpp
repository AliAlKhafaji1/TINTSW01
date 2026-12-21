#include <Arduino.h>
#include <avr/io.h>
#include <string.h>

const int mosiPin = 0;
const int misoPin = 1;
const int sckPin = 2;
const int csPin = 4;
const int potPin = A3;

float spanning = 0.0;
uint8_t spanningsBytes[4];

void setup() {
    pinMode(potPin, INPUT);
    pinMode(mosiPin, INPUT);
    pinMode(misoPin, INPUT);
    pinMode(sckPin, INPUT);
    pinMode(csPin, INPUT_PULLUP);

    USICR = (1 << USIWM0) | (1 << USICS1);
    USISR = (1 << USIOIF);
} 
bool verstuurByte(uint8_t waarde) {
    USIDR = waarde;
    USISR = (1 << USIOIF);

    while (!(USISR & (1 << USIOIF))) {
        if (digitalRead(csPin) == HIGH) {
            return false;
        }
    }

    return true;
}

void loop() {
    int adcWaarde = analogRead(potPin);
    spanning = adcWaarde * (3.3 / 1023.0);
    memcpy(spanningsBytes, &spanning, sizeof(spanning));

    if (digitalRead(csPin) == LOW) {
        pinMode(misoPin, OUTPUT);

        for (int i = 0; i < 4; i++) {
            if (!verstuurByte(spanningsBytes[i])) {
                break;
            }
        }

        pinMode(misoPin, INPUT);

        while (digitalRead(csPin) == LOW) {
            delayMicroseconds(10);
        }
    }
}