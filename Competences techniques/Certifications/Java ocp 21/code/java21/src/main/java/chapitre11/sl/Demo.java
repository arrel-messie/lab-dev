package chapitre11.sl;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Locale;

public class Demo {
    public static void main(String[] args) {
        var demo = new Demo();
//        try {
//            demo.testException();
//        }catch (Exception e) {
//            Arrays.stream((e.getStackTrace())).forEach(System.out::println);
//            e.printStackTrace();
//    }
       // demo.testCommonsUnckeckedException();

//        try {
//            demo.testExceptionsWithPatternMatting();
//        }catch (Exception e) {
//            Arrays.stream((e.getStackTrace())).forEach(System.out::println);
//        }
     //   demo.testTryOnResourceV3();
        //demo.testFormatingValues();
        demo.testIternationalization();


    }

    /**
     * test
     */
    void fall(int distance) throws IOException {
        if (distance < 0) {
            throw new IOException("distance must be positive", new Throwable());
        }

    }

    void fall(double distance) {
        try {
            if (distance < 0) throw new IOException();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    void testException() throws Exception {
        String[]arr = new String[0];
        //System.out.println(arr[0]);
        throw  new Exception("exception");

    }

    /**
     * commons unchecked exceptions
     */
    void testCommonsUnckeckedException() {

        var art= 78/0;// throw ArithmeticException
        String[] array=  {"ddfz", "sqf"};
        String word = array[4];// throw ArrayIndexOutOfBoundsException


    }

    /**
     * combiner le pattern matching avec la gestion des exceptions
     * @throws IOException
     */

    void testExceptionsWithPatternMatting() throws IOException {
        try {
           // System.exit(1);
            Files.readAllBytes(Path.of("test.txt"));
            Integer.parseInt("abc");
        } catch (Exception e) {
            switch (e) {
                case IOException io -> System.err.println("Erreur I/O : " + io.getMessage());
                case NumberFormatException nfe -> System.err.println("Erreur de format : " + nfe.getMessage());
                case NullPointerException npe -> System.err.println("NullPointer : vérifie ton code !");
                default -> throw e; // si tu veux relancer les exceptions non prévues
            }
        }finally {
            System.exit(-1);
        }

    }

    /**
     * test try with resources
     */
    void testTryOnResourceV1()  {
        FileInputStream fis = null;
        try {
            fis=new FileInputStream("myfile");
        }
        catch (
                IOException e
        ){

            e.printStackTrace();
        } finally {
            try {
                if (fis != null) {
                    fis.close();
                }

            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    /**
     * we can replace the V1 methode by try with resource equivalent
     * only class that implement the autoClosable interface can be used with  try with resource
     */

    void testTryOnResourceV2()  {
        try (FileInputStream fis = new FileInputStream("myfile")) {

        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    void testTryOnResourceV3()  {
        try (var fis1 = new MyfileClass(0);var fis2 = new MyfileClass(0)) {
            System.out.println("[try]: read MyfileClass objects");

        }catch (IOException e2) {
            System.out.println("[catch]: Erreur I/O : " + e2.getMessage());
        }
        finally {
            System.out.println("[finally]: end operation");
        }
    }

    /**
     * testing formating values
     */

    void testFormatingValues(){
        double double1 = 34.0809880987654;
        NumberFormat numberFormat= new DecimalFormat("000,000,000.00#");
        System.out.println(numberFormat.format(double1));

    }

    /**
     * test internationalization
     */
    void testIternationalization(){
       Locale locale = Locale.getDefault();
       var country = locale.getCountry();
       var language = locale.getLanguage();

        System.out.println(locale);
    }

}
