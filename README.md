# WebsiteMonitor

## Description

WebsiteMonitor is a Java application that monitors websites for content changes and notifies subscribed users when updates are detected.

The project was developed as part of the Software Engineering Design course and demonstrates the use of the Observer and Strategy design patterns.

---
# WebSiteMonitor

## Beschreibung

WebSiteMonitor ist eine Java-Anwendung zur Überwachung von Webseiten auf Inhaltsänderungen. Wenn eine Änderung erkannt wird, werden alle Benutzer benachrichtigt, die die betreffende Webseite abonniert haben.

Dieses Projekt wurde im Rahmen der Veranstaltung Software Engineering Design entwickelt und demonstriert die Verwendung der Entwurfsmuster Observer und Strategy.

---

## Verwendete Entwurfsmuster

### Observer Pattern

Das Observer Pattern wird verwendet, um Benutzer automatisch über Änderungen an überwachten Webseiten zu informieren.

#### Rollen

- Subject: WebsiteMonitor
- Observer: User
- Konkretes Subject: WebsiteMonitor
- Konkreter Observer: User

Ein Benutzer kann mehrere Webseiten abonnieren und erhält Benachrichtigungen, sobald eine Änderung erkannt wird.

---

### Strategy Pattern

Das Strategy Pattern wird verwendet, um verschiedene Vergleichsstrategien für Webseiten zu unterstützen.

#### Verfügbare Strategien

1. ContentSizeStrategy
    - Vergleicht die Größe des Inhalts.

2. HtmlContentStrategy
    - Vergleicht den vollständigen HTML-Inhalt.

3. TextContentStrategy
    - Vergleicht nur den sichtbaren Text und ignoriert HTML-Tags.

Die Vergleichsstrategie kann während der Laufzeit geändert werden.

---

## Projektstruktur

```text
src/
│
├── Main.java
│
├── WebsiteMonitor.java
├── Website.java
│
├── Subject.java
├── Observer.java
├── User.java
├── Subscription.java
│
├── Notification.java
├── NotificationSender.java
├── NotificationPreference.java
│
├── ComparisonStrategy.java
├── ContentSizeStrategy.java
├── HtmlContentStrategy.java
└── TextContentStrategy.java
```

---

## Beispiel

### Benutzer

- Bruno
- Lais

### Überwachte Webseiten

- https://learninghowtococde.com
- https://sge.de.com
- https://sportclubrecife.com.br
- https://frankfurtuas.de

### Ablauf

1. Benutzer abonnieren Webseiten.
2. Webseiten werden dem Monitor hinzugefügt.
3. Eine Vergleichsstrategie wird ausgewählt.
4. Der Monitor überprüft die Webseiten auf Änderungen.
5. Abonnierte Benutzer erhalten Benachrichtigungen.

---

## Ausführung

Projekt kompilieren:

```bash
javac src/*.java
```

Projekt starten:

```bash
java Main
```

---

## Coding Conventions

Für dieses Projekt wurden die üblichen Java-Konventionen verwendet.

- Klassennamen verwenden PascalCase.
- Methoden- und Variablennamen verwenden camelCase.
- Interfaces definieren gemeinsames Verhalten.
- Zugriffsschutz (private, public) wird zur Kapselung verwendet.
- Klassen besitzen möglichst nur eine Verantwortung.
- Aussagekräftige Namen wurden für Klassen, Methoden und Variablen verwendet.
- Der Code wurde nach den Entwurfsmustern Observer und Strategy strukturiert.
- Einheitliche Formatierung und Einrückung wurden im gesamten Projekt eingehalten.

---

## Autor

Bruno Felipe Ferreira Cavalcanti

Frankfurt University of Applied Sciences

Software Engineering Design – Sommersemester 2026