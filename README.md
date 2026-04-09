# Order Fee Service – Coding Interview

Kleines Spring-Boot-Projekt für ein Coding-Interview

## Fachlicher Kontext

Der Service berechnet eine Order-Gebühr (Fee) für einfache Orders.

**REST-Endpoint**

- `POST /orders/fee`
- Request (JSON):
    - `amount` (BigDecimal, > 0)
    - `side` (`BUY` / `SELL`)
    - `instrument` (String)
    - `customerType` (`RETAIL` / `PROFESSIONAL`)

## Projektstruktur

Wichtige Klassen:

- `com.example.interview.InterviewApplication` – Spring Boot Einstiegspunkt
- `com.example.interview.controller.OrderFeeController` – REST-Controller (`/orders/fee`)
- `com.example.interview.service.OrderFeeService` – Geschäftlogik (Fee-Berechnung)
- `com.example.interview.model.*` – Request/Response/Enums
- Tests:
    - `OrderFeeServiceTest` – Unit-Tests für den Service

## Setup

Voraussetzungen:

- Java 21
- Maven

Bauen und Tests ausführen:

```bash
mvn clean test
```

Anwendung starten (z.B. in der IDE über `InterviewApplication` oder via Maven):

```bash
mvn spring-boot:run
```

Test-Request (z.B. mit `curl`):

```bash
curl -X POST http://localhost:8080/orders/fee \
  -H "Content-Type: application/json" \
  -d '{
        "amount": 50,
        "side": "BUY",
        "instrument": "ABC",
        "customerType": "RETAIL"
      }'
```

## Aufgabe im Interview

1. **Projekt analaysieren**
    - Untersuche den gegebenen Code
2. **Ergänze einen Endpunkt `/orders/fee` im OrderFeeController**
3. **Zusätzlichen Test ergänzen**
4. **REST-Endpoint manuell testen**
    - Starte die Anwendung (`mvn spring-boot:run` oder in der IDE)
    - Verwende curl o.Ä., um `/orders/fee` mit verschiedenen Requests aufzurufen
    - Prüfe, ob die Response mit deiner Erwartung und den Tests übereinstimmt
