import java.io.*;
import java.util.*;

/* Hanterar kontakterna i adressboken. Erbjuder metoder för tillägg,
   sökning, sortering samt läsning och skrivning från/till CSV-fil. */

public class PhoneBookManager {
    private List<PersonContact> contacts = new ArrayList<>();

    /**
     * Lägger till en kontakt i listan.
     */
    public void addContact(PersonContact contact) {
        contacts.add(contact);
    }

    /**
     * Sorterar kontakterna alfabetiskt efter efternamn och förnamn.
     */
    public void sortContacts() {
        contacts.sort(Comparator.comparing(PersonContact::getLastName)
            .thenComparing(PersonContact::getFirstName));
    }

    /* Söker efter kontakt baserat på förnamn och efternamn. */

    public PersonContact searchByName(String firstName, String lastName) {
        for (PersonContact contact : contacts) {
            if (contact.getFirstName().equalsIgnoreCase(firstName) &&
                contact.getLastName().equalsIgnoreCase(lastName)) {
                return contact;
            }
        }
        return null;
    }

    /* Returnerar alla kontakter.*/
    public List<PersonContact> getContacts() {
        return contacts;
    }

    /* Sparar kontaktlistan till en CSV-fil. */

    public void saveToCSV(String fileName) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("lastName,firstName,phone,email");
            for (PersonContact c : contacts) {
                writer.printf("%s,%s,%s,%s\n",
                    c.getLastName(),
                    c.getFirstName(),
                    c.getPhoneNumber(),
                    c.getEmail());
            }
        }
    }

    /* Läser in kontaktlistan från en CSV-fil. Tömmer listan innan inläsning.
        Om filen inte finns ignoreras detta utan fel. */

    public void loadFromCSV(String fileName) throws IOException {
        contacts.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            br.readLine(); // Skippa header-raden
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length == 4) {
                    PersonContact c = new PersonContact(parts[1], parts[0], parts[2], parts[3]);
                    contacts.add(c);
                }
            }
        } catch (FileNotFoundException e) {
            //Om filer saknas - inga problem, startar med tom lista
        }
    }
}
