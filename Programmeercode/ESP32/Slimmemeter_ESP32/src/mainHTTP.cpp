
#include <Arduino.h>
#include <SPI.h>
#include <WiFi.h>
#include <HTTPClient.h>
#include <string.h>
#include "secrets.h"

// WiFi-instellingen
//const char* ssid = "wifi naam";
//const char* password = "wifi wachtwoord";

// Java HTTP-server
const char* serverUrl =
    "http://192.168.2.7:8080/ontvangen";

// WiFi uitgeschakeld zolang de antenne ontbreekt
const bool wifiIngeschakeld = true;

// Aansluitingen
const int csPin = 5;
const int irPin = 27;

// Meetgegevens
uint8_t ontvangenBytes[4];
float spanning = 0.0;
bool detectie = false;

// Verbinding maken met WiFi
void verbindWiFi() {
    WiFi.mode(WIFI_STA);
    WiFi.begin(ssid, password);

    Serial.println("Verbinden met WiFi...");

    unsigned long starttijd = millis();

    while (WiFi.status() != WL_CONNECTED &&
           millis() - starttijd < 15000) {
        delay(500);
        Serial.print(".");
    }

    Serial.println();

    if (WiFi.status() == WL_CONNECTED) {
        Serial.println("WiFi verbonden!");
        Serial.println(WiFi.localIP());
    } else {
        Serial.println("WiFi-verbinding mislukt.");
    }
}

// Spanning ontvangen via SPI
float leesSpanning() {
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

    float waarde;
    memcpy(&waarde, ontvangenBytes, sizeof(waarde));

    return waarde;
}

// Meetgegevens versturen via HTTP
void verstuurMeting() {
    if (WiFi.status() != WL_CONNECTED) {
        Serial.println("Geen WiFi-verbinding.");
        return;
    }

    HTTPClient http;

    String gegevens = String(spanning, 3);
    gegevens += ";";
    gegevens += detectie ? "true" : "false";

    http.begin(serverUrl);
    http.setTimeout(3000);
    http.addHeader("Content-Type", "text/plain");

    int statusCode = http.POST(gegevens);

    Serial.print("HTTP-status: ");
    Serial.println(statusCode);

    if (statusCode == 200) {
        Serial.println("Meting succesvol verstuurd.");
    } else {
        Serial.println("Versturen mislukt.");
    }

    http.end();
}

void setup() {
    Serial.begin(115200);

    pinMode(csPin, OUTPUT);
    digitalWrite(csPin, HIGH);

    pinMode(irPin, INPUT);

    SPI.begin(18, 19, 23, csPin);

    Serial.println("Slimmemeter gestart!");

    if (wifiIngeschakeld) {
        verbindWiFi();
    } else {
        Serial.println("WiFi uitgeschakeld.");
    }
}

void loop() {
    // Meetgegevens uitlezen
    spanning = leesSpanning();
    detectie = digitalRead(irPin) == LOW;

    // Meetgegevens weergeven
    Serial.print("Spanning: ");
    Serial.print(spanning, 3);
    Serial.println(" V");

    Serial.print("Detectie: ");
    Serial.println(detectie ? "true" : "false");

    // Alleen versturen wanneer WiFi is ingeschakeld
    if (wifiIngeschakeld) {
        verstuurMeting();
    }

    Serial.println("-------------------------");

    delay(1000);
}

//netsh wlan show interfaces
