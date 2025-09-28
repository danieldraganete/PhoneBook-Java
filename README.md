# Digital Adressbok med CSV (Java)

En enkel och lättanvänd konsolapplikation för att hantera kontakter digitalt.  
Programmet låter dig lägga till, visa, söka, sortera kontaktuppgifter och spara eller läsa kontakter från en CSV-fil.

---

## Innehållsförteckning

- [Digital Adressbok med CSV (Java)](#digital-adressbok-med-csv-java)
  - [Innehållsförteckning](#innehållsförteckning)
  - [Om Projektet](#om-projektet)
  - [Funktioner](#funktioner)
  - [Installation och Körning](#installation-och-körning)
    - [Krav](#krav)
    - [Instruktioner](#instruktioner)
  - [Användning](#användning)
  - [Reflektion](#reflektion)
  - [Slut](#slut)

---

## Om Projektet

Det här projektet är en digital adressbok som hjälper användaren att organisera sina kontakter med namn, telefonnummer och e-post. Kontakterna sparas i en CSV-fil för att inte försvinna när programmet avslutas. Enkelheten gör den lätt att använda och utöka.

---

## Funktioner

- Lägg till kontakter med namn, telefon och e-post  
- Visa alla kontakter  
- Sök kontakt utifrån namn  
- Sortera kontakterna alfabetiskt  
- Spara till och läsa från CSV-fil för beständig lagring  

---

## Installation och Körning

### Krav

- Java 8 eller senare installerat

### Instruktioner

1. Klona eller ladda ner projektet.  
2. Öppna terminalen och navigera till projektmappen.  
3. Kompilera programmet:
    ```
    javac *.java
    ```
4. Kör programmet:
    ```
    java Main
    ```

---

## Användning

Programmet är navigerat via en enkel meny i terminalen där du kan välja att lägga till, söka, visa, sortera, spara eller läsa kontakter. All data sparas automatiskt i en CSV-fil med namnet `contacts.csv` när du väljer att spara.

---

## Reflektion

**Vad är syftet med ditt program?**  
Programmet är en enkel digital adressbok som låter användaren lägga till, visa, söka, sortera samt spara och läsa kontakter med namn, telefonnummer och e-post. Det löser uppgiften att organisera kontaktinformation i en lättanvänd konsolapplikation med bestående lagring via CSV-fil.

**Vilka frameworks och/eller libraries har du använt dig av?**  
Inga externa frameworks används – endast standardbiblioteket i Java (`java.util` för listor och sortering samt `java.io` för filhantering) används för enkel hantering av data och filinläsning/-skrivning.

**Vad gick bra? Vad hade kunnat gå bättre?**  
Programmet är tydligt strukturerat, lätt att förstå och följer clean-code principer med god formatering och kommentarer. Det uppfyller alla krav och är lätt att utöka med fler funktioner.  
Det hade kunnat förbättras med ett användargränssnitt (GUI), mer avancerad validering av input, samt bättre felhantering och funktioner såsom uppdatering och borttagning av kontakter.

---

## Slut

För eventuella frågor eller feedback, kontakta mig.

---

