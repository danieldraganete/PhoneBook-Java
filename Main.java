import java.util.Scanner;

/* Huvudprogram för att interagera med användaren via konsolen. */

public class Main {
    public static void main(String[] args) {
        PhoneBookManager phoneBookManager = new PhoneBookManager();
        Scanner scanner = new Scanner(System.in);
        final String fileName = "contacts.csv";

        // Ladda kontakter från CSV vid start om möjligt
        try {
            phoneBookManager.loadFromCSV(fileName);
        } catch (Exception e) {
            System.out.println("Fel vid inläsning av fil: " + e.getMessage());
        }

        while (true) {
            System.out.println("\n1. Lägg till kontakt");
            System.out.println("2. Visa alla kontakter");
            System.out.println("3. Sök kontakt");
            System.out.println("4. Sortera kontakter");
            System.out.println("5. Spara kontaktlista");
            System.out.println("6. Ladda kontaktlista");
            System.out.println("0. Avsluta");
            System.out.print("Välj alternativ: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Rensa bufferten

            switch (choice) {
                case 1:
                    System.out.print("Ange efternamn: ");
                    String lastName = scanner.nextLine();
                    System.out.print("Ange förnamn: ");
                    String firstName = scanner.nextLine();
                    System.out.print("Ange telefonnummer: ");
                    String phone = scanner.nextLine();
                    System.out.print("Ange e-post: ");
                    String email = scanner.nextLine();

                    phoneBookManager.addContact(new PersonContact(firstName, lastName, phone, email));
                    break;

                case 2:
                    for (PersonContact c : phoneBookManager.getContacts()) {
                        System.out.printf("%s %s, %s, %s\n",
                            c.getLastName(), c.getFirstName(), c.getPhoneNumber(), c.getEmail());
                    }
                    break;

                case 3:
                    System.out.print("Ange efternamn att söka efter: ");
                    String searchLast = scanner.nextLine();
                    System.out.print("Ange förnamn att söka efter: ");
                    String searchFirst = scanner.nextLine();

                    PersonContact found = phoneBookManager.searchByName(searchFirst, searchLast);
                    if (found != null) {
                        System.out.printf("Hittad: %s %s, %s, %s\n",
                            found.getLastName(), found.getFirstName(), found.getPhoneNumber(), found.getEmail());
                    } else {
                        System.out.println("Kontakt hittades inte.");
                    }
                    break;

                case 4:
                    phoneBookManager.sortContacts();
                    System.out.println("Kontakterna har sorterats.");
                    break;

                case 5:
                    try {
                        phoneBookManager.saveToCSV(fileName);
                        System.out.println("Kontaktlista sparad.");
                    } catch (Exception e) {
                        System.out.println("Fel vid sparande: " + e.getMessage());
                    }
                    break;

                case 6:
                    try {
                        phoneBookManager.loadFromCSV(fileName);
                        System.out.println("Kontaktlista inläst.");
                    } catch (Exception e) {
                        System.out.println("Fel vid inläsning: " + e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Avslutar programmet. Ha en bra dag!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Ogiltigt val, försök igen.");
                    break;
            }
        }
    }
}
