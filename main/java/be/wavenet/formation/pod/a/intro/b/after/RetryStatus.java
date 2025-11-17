package be.wavenet.formation.pod.a.intro.b.after;

import java.time.LocalDateTime;

public interface RetryStatus {

    class RetryImmediately implements RetryStatus {
        private final LocalDateTime scheduleAt;
        private final int attempts;

        public RetryImmediately(LocalDateTime scheduleAt, int attempts) {
            this.scheduleAt = scheduleAt;
            this.attempts = attempts;
        }

        public int attempts() {
            return attempts;
        }
    }

    class ReattemptLater implements RetryStatus {
        private final LocalDateTime scheduleAt;

        public ReattemptLater(LocalDateTime scheduleAt) {
            this.scheduleAt = scheduleAt;
        }
    }

    class Abandon implements RetryStatus {}
}
