package be.wavenet.formation.pod.e.switchstatement;

import be.wavenet.formation.pod.b.record.RetryStatus;

import java.time.LocalDateTime;
import java.util.Random;

import static be.wavenet.formation.pod.b.record.RetryStatus.*;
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

    private int attempts(RetryStatus status) {
        int attempts = switch (status) {
            case RetryImmediately retryImmediately when retryImmediately.attempts() < 0 -> {
                yield 0;
            }
            case RetryImmediately retryImmediately -> {
                yield retryImmediately.attempts();
            }
            case ReattemptLater reattemptLater -> {
                yield 0;
            }
            case Abandon abandon -> {
                yield 0;
            }
            default -> {
                throw new IllegalStateException("Le type " + status.getClass()
                        .getSimpleName() + " n'est pas supporté.");
            }
        };

        return attempts;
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
