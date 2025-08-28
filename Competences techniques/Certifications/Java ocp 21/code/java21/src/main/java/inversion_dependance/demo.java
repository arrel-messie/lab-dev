package inversion_dependance;

public class demo {
    public static void main(String[] args) {
        Cypherable cypherable = new SHA1Encripter();
        UserManager userManager = new UserManager(cypherable);
        userManager.login("admin", "admin");


    }
}
