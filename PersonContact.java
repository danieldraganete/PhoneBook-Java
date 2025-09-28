/* Subklass som representerar en personkontakt med telefon och e-post. */

public class PersonContact extends Contact {
    private String phoneNumber;
    private String email;

    public PersonContact(String firstName, String lastName, String phoneNumber, String email) {
        super(firstName, lastName);
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }
}
