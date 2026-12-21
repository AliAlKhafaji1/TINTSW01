#include <Arduino.h>
#include <SPI.h>

const int csPin = 5;
uint8_t ontvangenBytes[4];

void setup() {
    Serial.begin(115200);

    pinMode(csPin, OUTPUT);
    digitalWrite(csPin, HIGH);

    SPI.begin(18, 19, 23, csPin);
}

void loop() {
    SPI.beginTransaction(
        SPISettings(10000, MSBFIRST, SPI_MODE0)
    );

    digitalWrite(csPin, LOW);
    delayMicroseconds(500);

    for (int i = 0; i < 4; i++) {
        ontvangenBytes[i] = SPI.transfer(0x00);
        delayMicroseconds(500);
    }

    digitalWrite(csPin, HIGH);
    SPI.endTransaction();

    Serial.print("Ontvangen bytes: ");

    for (int i = 0; i < 4; i++) {
        Serial.print(ontvangenBytes[i], HEX);
        Serial.print(" ");
    }

    Serial.println();

    delay(1000);
}