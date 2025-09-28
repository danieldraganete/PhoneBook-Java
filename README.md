```markdown
# Digital Adressbok med CSV (Java)

Ett enkelt Java-konsolprogram som fungerar som en digital adressbok.  
Användaren kan lägga till, visa, söka och sortera kontakter med namn, telefonnummer och e-post.  
Kontaktlistan kan sparas till och läsas från en CSV-fil för beständig lagring.

---

## Funktioner

- Lägg till nya kontakter med förnamn, efternamn, telefon och e-post.  
- Visa alla sparade kontakter.  
- Sök efter kontakt via förnamn och efternamn.  
- Sortera kontakterna alfabetiskt efter efternamn och förnamn.  
- Spara kontaktlistan till CSV-fil (`contacts.csv`).  
- Läs in kontaktlistan från CSV-fil.

---

## Kom igång

### Förutsättningar

- Java 8 eller senare installerat på din dator.

### Så kör du programmet

1. Klona eller ladda ner repot.  
2. Öppna en terminal/konsol och navigera till projektmappen.  
3. Kompilera koden:

   ```
   javac *.java
   ```

4. Kör programmet:

   ```
   java Main
   ```

---

## Reflektion för inlämningen

### Vad är syftet med ditt program?  
Programmet är en enkel digital adressbok som låter användaren lägga till, visa, söka, sortera samt spara och läsa kontakter med namn, telefonnummer och e-post. Det löser uppgiften att organisera kontaktinformation i en lättanvänd konsolapplikation med bestående lagring via CSV-fil.

### Vilka frameworks och/eller libraries har du använt dig av?  
Inga externa frameworks används – endast standardbiblioteket i Java (`java.util` för listor och sortering samt `java.io` för filhantering) används för enkel hantering av data och filinläsning/-skrivning.

### Vad gick bra? Vad hade kunnat gå bättre?  
Programmet är tydligt strukturerat, lätt att förstå och följer clean-code principer med god formatering och kommentarer. Det uppfyller alla krav och är lätt att utöka med fler funktioner.  
Det hade kunnat förbättras med ett användargränssnitt (GUI), mer avancerad validering av input, samt bättre felhantering och funktioner såsom uppdatering och borttagning av kontakter.

---