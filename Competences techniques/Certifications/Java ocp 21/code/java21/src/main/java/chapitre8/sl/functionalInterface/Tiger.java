package chapitre8.sl.functionalInterface;

public class Tiger implements Sprint {
    private final int speed;
    private final String name;
    public Tiger(int speed, String name) {
        this.speed = speed;
        this.name = name;
    }
   @Override
    public void sprint() {
        System.out.println("Animal is sprinting fast "+this.speed);
    }
}
