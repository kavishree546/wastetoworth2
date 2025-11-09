public class User {

    private String username;
    private String email;
    private String password;
    private String role;
    private String phone;   // ✅ Added phone number

    // Constructor used during registration
    public User(String username, String email, String password, String role, String phone) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
        this.phone = phone;
    }

    // Constructor used during login (without phone on login query)
    public User(String username, String password, String role, String email) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.email = email;
    }

    // ✅ Getters
    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public String getPhone() {
        return phone;
    }

    // ✅ Optional (if needed in future)
    public void setPhone(String phone) {
        this.phone = phone;
    }
}
