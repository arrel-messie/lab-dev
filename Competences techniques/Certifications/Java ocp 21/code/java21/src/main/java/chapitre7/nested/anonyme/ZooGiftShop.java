package chapitre7.nested.anonyme;

public class ZooGiftShop  {
    void test(){
        SaleTodayOnly saleTodayOnly= ()->{
            // traitement ici
            return 1;
        };
        SaleTodayOnly saleTodayOnly1= new SaleTodayOnly() {
            @Override
            public int dollarsOff() {
                return 0;
            }
        };
        SaleTomorrowOnly saleTomorrowOnly= new SaleTomorrowOnly() {
            @Override
           public int dollarsOn() {
                // traitement ici
                return 0;
            }
        };
    }

    abstract class SaleTomorrowOnly{
       protected abstract int dollarsOn();
    }

}
