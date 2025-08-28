package patterns.builder;

public class demo {
    public static void main(String[] args) {
        var user=User.Builder()
                .username("test")
                .age(2)
                .build();
        System.out.println(user);
    }

}
