package chapitre9.sl.sorting;

import lombok.Getter;

import java.util.Comparator;
@Getter
public enum Status {
    ACTIF(0), INACTIF(2), SUSPENDED(1);

    private final int order;

    Status(int order) {
        this.order = order;
    }
    final Comparator<Status> comparator=Comparator.comparing(Status::getOrder);// Comparator.comparingInt(Status::getOrder);
}

