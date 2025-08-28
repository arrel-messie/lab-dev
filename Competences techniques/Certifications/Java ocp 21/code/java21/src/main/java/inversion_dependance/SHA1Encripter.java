package inversion_dependance;

public class SHA1Encripter implements Cypherable {
    @Override
    public String encode(String strToEncode) {
        System.out.println(strToEncode+"SHA1Encripter");
        return strToEncode+"SHA1Encripter";
    }
}
