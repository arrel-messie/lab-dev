package chapitre11.sl;

import java.io.IOException;

public record MyfileClass(int instanceId) implements AutoCloseable {
    static int count = 0;
   public MyfileClass{
       instanceId = ++count;
       System.out.println("[create new] MyfileClass object: constructor, instanceId = " + instanceId);


    }

    @Override
    public void close() throws IOException {
        System.out.println("[in implicit finally]: Closing MyfileClass instance: "+this.instanceId());
        throw new IOException();

    }

}
