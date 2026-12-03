package Model;

public class Client {
    private String id;
    private ClientRole role;
    private String name;
    private String email;
    private String phone;
    private String address;

    public Client(String id, ClientRole role, String name, String email, String phone, String address) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Client id cannot be empty.");
        }
        if (role == null) {
            throw new IllegalArgumentException("Client role cannot be empty.");
        }
        checkText(name, "Name");
        checkEmail(email);
        checkText(phone, "Phone");
        checkText(address, "Address");

        this.id = id.trim();
        this.role = role;
        this.name = name.trim();
        this.email = email.trim();
        this.phone = phone.trim();
        this.address = address.trim();
    }

    public void updateContact(String name, String email, String phone, String address) {
        checkText(name, "Name");
        checkEmail(email);
        checkText(phone, "Phone");
        checkText(address, "Address");

        this.name = name.trim();
        this.email = email.trim();
        this.phone = phone.trim();
        this.address = address.trim();
    }

    private static void checkText(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " cannot be empty.");
        }
    }

    private static void checkEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }
        String value = email.trim();
        int at = value.indexOf('@');
        int dot = value.lastIndexOf('.');
        if (at <= 0 || dot < at + 2 || dot >= value.length() - 1) {
            throw new IllegalArgumentException("Email is not valid.");
        }
    }

    public String getId() {
        return id;
    }

    public ClientRole getRole() {
        return role;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }
}
