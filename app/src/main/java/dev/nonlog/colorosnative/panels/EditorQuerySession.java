package dev.nonlog.colorosnative.panels;

import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

final class EditorQuerySession<T> {
    private boolean cancelled;
    private final Runnable cleanup;
    private boolean drained;
    private final Runnable fallback;
    private boolean finished;
    private final BooleanSupplier isCurrent;
    private final Consumer<T> ready;

    EditorQuerySession(BooleanSupplier booleanSupplier, Consumer<T> consumer, Runnable runnable, Runnable runnable2) {
        this.isCurrent = (BooleanSupplier) Objects.requireNonNull(booleanSupplier);
        this.ready = (Consumer) Objects.requireNonNull(consumer);
        this.fallback = (Runnable) Objects.requireNonNull(runnable);
        this.cleanup = (Runnable) Objects.requireNonNull(runnable2);
    }

    void complete(T t) {
        if (this.finished) {
            return;
        }
        this.finished = true;
        if (!this.isCurrent.getAsBoolean() || this.cancelled) {
            return;
        }
        this.ready.accept(t);
    }

    void timeout() {
        if (this.finished) {
            return;
        }
        this.finished = true;
        if (!this.isCurrent.getAsBoolean() || this.cancelled) {
            return;
        }
        this.fallback.run();
    }

    void cancel() {
        this.cancelled = true;
        this.finished = true;
    }

    boolean pending() {
        return !this.finished;
    }

    void drained() {
        if (this.drained) {
            return;
        }
        this.drained = true;
        try {
            timeout();
        } finally {
            this.cleanup.run();
        }
    }
}
