package be.wavenet.formation.pod.a.intro.b.after;

import java.time.LocalDateTime;
import java.util.Random;

import static be.wavenet.formation.pod.a.intro.b.after.RetryStatus.*;
import static java.time.LocalDateTime.now;

class ScheduledTask {
    private RetryStatus status;

    void reschedule() {
        if (this.someSuperComplexCondition()) {
            this.status = new RetryImmediately(now().plusSeconds(delay()), attempts(this.status) + 1);
        } else if (someOtherComplexCondition()) {
            this.status = new ReattemptLater(standardInterval());
        } else {
            this.status = new Abandon();
        }
    }

    private static int attempts(RetryStatus status) {
        if (status instanceof RetryImmediately) {
            RetryImmediately retryImmediately = (RetryImmediately) status;
            return retryImmediately.attempts();
        } else if (status instanceof ReattemptLater || status instanceof Abandon) {
            return 0;
        }

        throw new IllegalStateException("Le type " + status.getClass().getSimpleName() + " n'est pas supporté.");
    }

    private LocalDateTime standardInterval() {
        return LocalDateTime.now().plusHours(1);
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
