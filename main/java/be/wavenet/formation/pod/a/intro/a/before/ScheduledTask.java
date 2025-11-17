package be.wavenet.formation.pod.a.intro.a.before;

import java.time.LocalDateTime;
import java.util.Random;

import static java.time.LocalDateTime.now;


class ScheduledTask {
    private LocalDateTime scheduledAt;
    private int attempts;

    void reschedule() {
        if (someSuperComplexCondition()) {
            this.scheduledAt = now().plusSeconds(delay());
            this.attempts = attempts() + 1;
        } else if (someOtherComplexCondition()) {
            this.scheduledAt = standardInterval();
            this.attempts = 0;
        } else {
            this.scheduledAt = null;
            this.attempts = 0;
        }
    }

    private LocalDateTime standardInterval() {
        return LocalDateTime.now().plusHours(1);
    }

    private int attempts() {
        return attempts;
    }

    private long delay() {
        return 18;
    }

    private boolean someSuperComplexCondition() {
        return new Random().nextBoolean();
    }

    private boolean someOtherComplexCondition() {
        return new Random().nextBoolean();
    }
}