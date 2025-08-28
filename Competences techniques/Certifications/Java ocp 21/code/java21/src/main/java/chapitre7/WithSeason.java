package chapitre7;

public enum WithSeason implements Visitors{
    WINTER("Winter"), SPRING("Spring"), SUMMER("Summer"), FALL("Fall");
    ;
private final String visitor;

    WithSeason(String visitor) {
        System.out.println("constructor");
        this.visitor = visitor;
    }

    @Override
    public void prinVisit() {
        System.out.println(visitor);

    }
}
