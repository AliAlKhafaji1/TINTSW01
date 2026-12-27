#include <Arduino.h>
#include <SPI.h>
#include <string.h>

// Aansluitingen
const int csPin = 5;
const int irPin = 27;

// Variabelen voor de meetgegevens
uint8_t ontvangenBytes[4];
float spanning = 0.0;
bool detectie = false;

void setup() {
    Serial.begin(115200);

    // Chip Select instellen
    pinMode(csPin, OUTPUT);
    digitalWrite(csPin, HIGH);

    // IR-sensor instellen
    pinMode(irPin, INPUT);

    // SPI initialiseren: SCK, MISO, MOSI, CS
    SPI.begin(18, 19, 23, csPin);

    Serial.println("Slimmemeter gestart!");
}

void loop() {
    // SPI-communicatie starten
    SPI.beginTransaction(
        SPISettings(10000, MSBFIRST, SPI_MODE0)
    );

    digitalWrite(csPin, LOW);
    delayMicroseconds(500);

    // Vier bytes ontvangen van de ATtiny85
    for (int i = 0; i < 4; i++) {
        ontvangenBytes[i] = SPI.transfer(0x00);
        delayMicroseconds(500);
    }

    // SPI-communicatie beëindigen
    digitalWrite(csPin, HIGH);
    SPI.endTransaction();

    // Vier bytes reconstrueren tot een float
    memcpy(&spanning, ontvangenBytes, sizeof(spanning));

    // IR-sensor uitlezen (active LOW)
    detectie = digitalRead(irPin) == LOW;

    // Ontvangen bytes weergeven
    Serial.print("Ontvangen bytes: ");

    for (int i = 0; i < 4; i++) {
        Serial.print(ontvangenBytes[i], HEX);
        Serial.print(" ");
    }

    Serial.println();

    // Spanning weergeven
    Serial.print("Spanning: ");
    Serial.print(spanning, 3);
    Serial.println(" V");

    // Detectiewaarde weergeven
    Serial.print("Detectie: ");
    Serial.println(detectie ? "true" : "false");

    Serial.println("-------------------------");

    delay(1000);
}