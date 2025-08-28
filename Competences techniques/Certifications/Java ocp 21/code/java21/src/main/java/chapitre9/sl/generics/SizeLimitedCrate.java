package chapitre9.sl.generics;

import lombok.Getter;

public class SizeLimitedCrate <T,U>{
    @Getter
    private T contents;
    private U sizeLimit;
    public SizeLimitedCrate(T contents, U sizeLimit) {
        this.contents = contents;
        this.sizeLimit = sizeLimit;
    }
}
