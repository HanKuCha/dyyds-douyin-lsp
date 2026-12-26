package yyds;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᲀᛵᛴ implements Future {
    public static final ᲁᛱᛶᛷ ᛷᲈᛸᲀ;
    public static final boolean ᛸᛳᛱᛷ = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger ᲀᛵᛵᲁ = Logger.getLogger(ᲇᲀᛵᛴ.class.getName());
    public static final Object ᲁᲈᛳᛸ;
    public volatile ᛳᛶᲇᛵ ᛲᛲᛸᲈ;
    public volatile Object ᛴᛱᛲᛵ;
    public volatile ᛲᛶᲀᲀ ᲁᲈᲁᛶ;

    static {
        ᲁᛱᛶᛷ r2;
        try {
            r2 = new ᛸᛸᛶᲈ(AtomicReferenceFieldUpdater.newUpdater(ᛲᛶᲀᲀ.class, Thread.class, "ᛶᛴᛵᲁ"), AtomicReferenceFieldUpdater.newUpdater(ᛲᛶᲀᲀ.class, ᛲᛶᲀᲀ.class, "ᲈᛵᲇᛶ"), AtomicReferenceFieldUpdater.newUpdater(ᲇᲀᛵᛴ.class, ᛲᛶᲀᲀ.class, "ᲁᲈᲁᛶ"), AtomicReferenceFieldUpdater.newUpdater(ᲇᲀᛵᛴ.class, ᛳᛶᲇᛵ.class, "ᛲᛲᛸᲈ"), AtomicReferenceFieldUpdater.newUpdater(ᲇᲀᛵᛴ.class, Object.class, "ᛴᛱᛲᛵ"));
            th = null;
        } catch (Throwable th) {
            th = th;
            r2 = new ᛲᛸᛱᛷ();
        }
        ᛷᲈᛸᲀ = r2;
        if (th != null) {
            ᲀᛵᛵᲁ.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        ᲁᲈᛳᛸ = new Object();
    }

    public static Object ᛸᛲᛵᲁ(ᲇᲀᛵᛴ r1) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = r1.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static Object ᲇᛲᛲᛳ(Object obj) throws ExecutionException {
        if (obj instanceof ᛶᛱᲇᛶ) {
            CancellationException cancellationException = ((ᛶᛱᲇᛶ) obj).ᛶᛴᛵᲁ;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof ᛸᛷᛶᛳ) {
            throw new ExecutionException((Throwable) null);
        }
        if (obj == ᲁᲈᛳᛸ) {
            return null;
        }
        return obj;
    }

    public static void ᲈᛵᲇᛶ(ᲇᲀᛵᛴ r5) {
        ᛲᛶᲀᲀ r0;
        ᛳᛶᲇᛵ r1;
        do {
            r0 = r5.ᲁᲈᲁᛶ;
        } while (!ᛷᲈᛸᲀ.ᛸᛲᛵᲁ(r5, r0, ᛲᛶᲀᲀ.ᲇᛲᛲᛳ));
        while (r0 != null) {
            Thread thread = r0.ᛶᛴᛵᲁ;
            if (thread != null) {
                r0.ᛶᛴᛵᲁ = null;
                LockSupport.unpark(thread);
            }
            r0 = r0.ᲈᛵᲇᛶ;
        }
        do {
            r1 = r5.ᛲᛲᛸᲈ;
        } while (!ᛷᲈᛸᲀ.ᲈᛵᲇᛶ(r5, r1));
        ᛳᛶᲇᛵ r6 = null;
        while (r1 != null) {
            ᛳᛶᲇᛵ r2 = r1.ᛶᛴᛵᲁ;
            r1.ᛶᛴᛵᲁ = r6;
            r6 = r1;
            r1 = r2;
        }
        while (r6 != null) {
            r6 = r6.ᛶᛴᛵᲁ;
            try {
                throw null;
            } catch (RuntimeException e) {
                ᲀᛵᛵᲁ.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e);
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ᛶᛱᲇᛶ r1;
        Object obj = this.ᛴᛱᛲᛵ;
        if (obj != null) {
            return false;
        }
        if (ᛸᛳᛱᛷ) {
            r1 = new ᛶᛱᲇᛶ(z, new CancellationException("Future.cancel() was called."));
        } else {
            r1 = z ? ᛶᛱᲇᛶ.ᲈᛵᲇᛶ : ᛶᛱᲇᛶ.ᲇᛲᛲᛳ;
        }
        if (!ᛷᲈᛸᲀ.ᲇᛲᛲᛳ(this, obj, r1)) {
            return false;
        }
        ᲈᛵᲇᛶ(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        ᛲᛶᲀᲀ r4 = ᛲᛶᲀᲀ.ᲇᛲᛲᛳ;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.ᛴᛱᛲᛵ;
        if (obj != null) {
            return ᲇᛲᛲᛳ(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            ᛲᛶᲀᲀ r13 = this.ᲁᲈᲁᛶ;
            if (r13 != r4) {
                ᛲᛶᲀᲀ r14 = new ᛲᛶᲀᲀ();
                while (true) {
                    ᲁᛱᛶᛷ r15 = ᛷᲈᛸᲀ;
                    r15.ᲁᛵᛵᛶ(r14, r13);
                    if (r15.ᛸᛲᛵᲁ(this, r13, r14)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                ᲇᛸᛵᛶ(r14);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.ᛴᛱᛲᛵ;
                            if (obj2 != null) {
                                return ᲇᛲᛲᛳ(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        ᲇᛸᛵᛶ(r14);
                        break;
                    }
                    r13 = this.ᲁᲈᲁᛶ;
                    if (r13 == r4) {
                    }
                }
            }
            return ᲇᛲᛲᛳ(this.ᛴᛱᛲᛵ);
        }
        while (nanos > 0) {
            Object obj3 = this.ᛴᛱᛲᛵ;
            if (obj3 != null) {
                return ᲇᛲᛲᛳ(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ(strConcat, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.ᛴᛱᛲᛵ instanceof ᛶᛱᲇᛶ;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.ᛴᛱᛲᛵ != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.ᛴᛱᛲᛵ instanceof ᛶᛱᲇᛶ) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            ᛶᛴᛵᲁ(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                ᛶᛴᛵᲁ(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public final void ᛶᛴᛵᲁ(StringBuilder sb) {
        try {
            Object obj = ᛸᛲᛵᲁ(this);
            sb.append("SUCCESS, result=[");
            sb.append(obj == this ? "this future" : String.valueOf(obj));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    public final void ᲇᛸᛵᛶ(ᛲᛶᲀᲀ r5) {
        r5.ᛶᛴᛵᲁ = null;
        while (true) {
            ᛲᛶᲀᲀ r6 = this.ᲁᲈᲁᛶ;
            if (r6 != ᛲᛶᲀᲀ.ᲇᛲᛲᛳ) {
                ᛲᛶᲀᲀ r1 = null;
                while (r6 != null) {
                    ᛲᛶᲀᲀ r2 = r6.ᲈᛵᲇᛶ;
                    if (r6.ᛶᛴᛵᲁ != null) {
                        r1 = r6;
                    } else if (r1 != null) {
                        r1.ᲈᛵᲇᛶ = r2;
                        if (r1.ᛶᛴᛵᲁ == null) {
                        }
                    } else if (ᛷᲈᛸᲀ.ᛸᛲᛵᲁ(this, r6, r2)) {
                    }
                    r6 = r2;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        ᛲᛶᲀᲀ r0 = ᛲᛶᲀᲀ.ᲇᛲᛲᛳ;
        if (!Thread.interrupted()) {
            Object obj2 = this.ᛴᛱᛲᛵ;
            if (obj2 != null) {
                return ᲇᛲᛲᛳ(obj2);
            }
            ᛲᛶᲀᲀ r1 = this.ᲁᲈᲁᛶ;
            if (r1 != r0) {
                ᛲᛶᲀᲀ r2 = new ᛲᛶᲀᲀ();
                do {
                    ᲁᛱᛶᛷ r3 = ᛷᲈᛸᲀ;
                    r3.ᲁᛵᛵᛶ(r2, r1);
                    if (r3.ᛸᛲᛵᲁ(this, r1, r2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.ᛴᛱᛲᛵ;
                            } else {
                                ᲇᛸᛵᛶ(r2);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return ᲇᛲᛲᛳ(obj);
                    }
                    r1 = this.ᲁᲈᲁᛶ;
                } while (r1 != r0);
            }
            return ᲇᛲᛲᛳ(this.ᛴᛱᛲᛵ);
        }
        throw new InterruptedException();
    }
}
