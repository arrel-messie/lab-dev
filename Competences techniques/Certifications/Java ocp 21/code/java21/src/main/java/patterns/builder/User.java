package patterns.builder;

    public record User(String username, int age) {
       public User{

           //validation des champs

           //validations metiers

           // Normalisation de données

        }
        public static Builder Builder(){
           return new Builder();
        }
        static final class Builder{
           private String username;
           private int age;
           private Builder(){}
            public Builder username(String username) {
               this.username = username;
               return this;
            }
            public Builder age(int age) {
               this.age = age;
               return this;
            }

            //construction de l'objet final
            public User build(){
               //délégation au constructeur de record.
               return new User(username, age);
            }

        }
}
