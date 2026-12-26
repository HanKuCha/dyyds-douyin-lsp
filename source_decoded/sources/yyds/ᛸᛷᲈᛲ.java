package yyds;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛷᲈᛲ extends ᲇᛳᛴᛸ implements ᲇᲈᛲᲈ {
    public final Executor ᛲᛲᛸᲈ;

    public ᛸᛷᲈᛲ(Executor executor) {
        this.ᛲᛲᛸᲈ = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.ᛲᛲᛸᲈ;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ᛸᛷᲈᛲ) && ((ᛸᛷᲈᛲ) obj).ᛲᛲᛸᲈ == this.ᛲᛲᛸᲈ;
    }

    public final int hashCode() {
        return System.identityHashCode(this.ᛲᛲᛸᲈ);
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final String toString() {
        return this.ᛲᛲᛸᲈ.toString();
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final void ᛱᛸᛷᛸ(ᲁᲇᛷᛱ r3, Runnable runnable) {
        try {
            this.ᛲᛲᛸᲈ.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            ᛵᛳᛵᛶ r2 = (ᛵᛳᛵᛶ) r3.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
            if (r2 != null) {
                r2.ᲇᛲᛲᛳ(cancellationException);
            }
            ᛳᛶᲈᲇ r4 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ.ᛲᛲᛸᲈ.ᛱᛸᛷᛸ(r3, runnable);
        }
    }

    @Override // yyds.ᲇᲈᛲᲈ
    public final void ᛸᛳᛶᲁ(long j, ᛶᛴᛲᛵ r8) {
        Executor executor = this.ᛲᛲᛸᲈ;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        byte b = 0;
        if (scheduledExecutorService != null) {
            ᛲᲀᛱᲁ r3 = new ᛲᲀᛱᲁ((byte) 8, this, r8, false);
            ᲁᲇᛷᛱ r5 = r8.ᲀᛵᛵᲁ;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(r3, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                ᛵᛳᛵᛶ r6 = (ᛵᛳᛵᛶ) r5.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
                if (r6 != null) {
                    r6.ᲇᛲᛲᛳ(cancellationException);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            r8.ᛳᲈᲁᛲ(new ᛴᛱᛳ(scheduledFutureSchedule, b));
        } else {
            ᛴᲀᲁᛳ.ᲁᛱᲇᛳ.ᛸᛳᛶᲁ(j, r8);
        }
    }

    @Override // yyds.ᲇᲈᛲᲈ
    public final ᛳᛸᲈᛴ ᛸᛴᲈᛳ(long j, Runnable runnable, ᲁᲇᛷᛱ r7) {
        Executor executor = this.ᛲᛲᛸᲈ;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                ᛵᛳᛵᛶ r3 = (ᛵᛳᛵᛶ) r7.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
                if (r3 != null) {
                    r3.ᲇᛲᛲᛳ(cancellationException);
                }
            }
        }
        return scheduledFutureSchedule != null ? new ᛴᲁᛳᛳ(scheduledFutureSchedule) : ᛴᲀᲁᛳ.ᲁᛱᲇᛳ.ᛸᛴᲈᛳ(j, runnable, r7);
    }
}
