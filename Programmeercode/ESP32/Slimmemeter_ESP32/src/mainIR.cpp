
#include <Arduino.h>

const int irPin = 27;

void setup() {
    Serial.begin(115200);
    pinMode(irPin, INPUT);
}

void loop() {
    int irWaarde = digitalRead(irPin);

    Serial.print("IR-waarde: ");
    Serial.println(irWaarde);

    delay(500);
}
