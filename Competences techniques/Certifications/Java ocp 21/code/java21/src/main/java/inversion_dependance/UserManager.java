package inversion_dependance;

public class UserManager {
    final Cypherable cypherable;

    public UserManager(Cypherable cypherable) {
        this.cypherable = cypherable;
    }

    public boolean login(String username, String password) {
        cypherable.encode(password);
        return true;
    }
}
