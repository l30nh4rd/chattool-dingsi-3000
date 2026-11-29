package at.ac.hcw;

public class User {
    private final String username;

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    @Override // brauchen wir das?
    public String toString() {
        return username;
    }
}