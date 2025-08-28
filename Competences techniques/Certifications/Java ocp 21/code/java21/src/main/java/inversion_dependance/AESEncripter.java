package inversion_dependance;

public class AESEncripter implements Cypherable {
    public String encode(String strToEncode) {
        System.out.println(strToEncode+"AESEncripter");
        return strToEncode+"AESEncripter";
    }
}
