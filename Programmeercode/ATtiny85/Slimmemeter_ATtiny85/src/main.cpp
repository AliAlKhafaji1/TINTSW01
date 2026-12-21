#include <Arduino.h>
#include <string.h>

const int potPin = A3;

int adcWaarde = 0;
float spanning = 0.0;

uint8_t spanningsBytes[4];

void setup() {
    pinMode(potPin, INPUT);
}

void loop() {
    // Potmeter uitlezen
    adcWaarde = analogRead(potPin);

    // Spanning berekenen
    spanning = adcWaarde * (3.3 / 1023.0);

    // Float omzetten naar vier bytes
    memcpy(spanningsBytes, &spanning, sizeof(spanning));

    delay(100);
}