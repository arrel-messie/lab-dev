package chapitre7.record;

public  record Crane(int numberEgg, String name ) {
    public Crane{
        if (numberEgg < 0) throw new IllegalArgumentException("negative numberEgg is not allowed");
        name= name.substring(0, 1).toUpperCase() + name.substring(1);
    }
}
