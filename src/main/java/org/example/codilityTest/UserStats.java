package org.example.codilityTest;

import java.util.Optional;

public class UserStats {
    private Optional<Long> visitCount;

    public UserStats(Long count) {
        this.visitCount = Optional.ofNullable(count);
    }

    public Optional<Long> getVisitCount() {
        return visitCount;
    }
}