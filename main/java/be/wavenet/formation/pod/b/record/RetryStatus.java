package be.wavenet.formation.pod.b.record;

import java.time.LocalDateTime;

public interface RetryStatus {

    record RetryImmediately(
            LocalDateTime scheduleAt,
            int attempts
    ) implements RetryStatus {
        public RetryImmediately {
            if (attempts < 0) attempts = 0;
        }
    }

    record ReattemptLater(
            LocalDateTime scheduleAt
    ) implements RetryStatus {}

    record Abandon() implements RetryStatus {}
}
