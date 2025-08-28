package chapitre14.sl;

import java.nio.file.FileSystems;

public class Demo {
    public static void main(String[] args) {
        var demo = new Demo();
        demo.testOpFileSys();
    }

    /**
     * test operating system file separators
     */
    void testOpFileSys(){
        System.out.println(System.getProperty("file.separator"));
        System.out.println(FileSystems.getDefault().getSeparator());
    }

}
