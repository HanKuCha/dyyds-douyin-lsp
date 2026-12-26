package yyds;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᲁᛳ extends ᛵᛵᛱᲁ implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final long ᛲᛴᲁᛷ;
    public static final ᛴᲀᲁᛳ ᲁᛱᲇᛳ;

    static {
        Long l;
        ᛴᲀᲁᛳ r0 = new ᛴᲀᲁᛳ();
        ᲁᛱᲇᛳ = r0;
        r0.ᲇᛱᲈᛵ(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        ᛲᛴᲁᛷ = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // java.lang.Runnable
    public final void run() {
        ᛶᛳᲇᲁ.ᛶᛴᛵᲁ.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    ᛸᛲᲁᲀ();
                    if (ᲁᛳᛵᲀ()) {
                        return;
                    }
                } else {
                    debugStatus = 1;
                    notifyAll();
                    long j = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long j2 = ᛶᛵ();
                        if (j2 == Long.MAX_VALUE) {
                            long jNanoTime = System.nanoTime();
                            if (j == Long.MAX_VALUE) {
                                j = ᛲᛴᲁᛷ + jNanoTime;
                            }
                            long j3 = j - jNanoTime;
                            if (j3 <= 0) {
                                _thread = null;
                                ᛸᛲᲁᲀ();
                                if (!ᲁᛳᛵᲀ()) {
                                    break;
                                } else {
                                    return;
                                }
                            }
                            if (j2 > j3) {
                                j2 = j3;
                            }
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        if (j2 > 0) {
                            int i2 = debugStatus;
                            if (i2 == 2 || i2 == 3) {
                                _thread = null;
                                ᛸᛲᲁᲀ();
                                if (!ᲁᛳᛵᲀ()) {
                                    break;
                                } else {
                                    return;
                                }
                            }
                            LockSupport.parkNanos(this, j2);
                        }
                    }
                }
            }
            ᛶᛲᲈᲈ();
        } catch (Throwable th) {
            _thread = null;
            ᛸᛲᲁᲀ();
            if (!ᲁᛳᛵᲀ()) {
                ᛶᛲᲈᲈ();
            }
            throw th;
        }
    }

    @Override // yyds.ᛵᛵᛱᲁ
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final String toString() {
        return "DefaultExecutor";
    }

    @Override // yyds.ᛵᛵᛱᲁ
    public final void ᛳᲁᲇ(long j, ᲇᛴᛸᛲ r3) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // yyds.ᛵᛵᛱᲁ
    public final Thread ᛶᛲᲈᲈ() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(ᛴᲀᲁᛳ.class.getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    public final synchronized void ᛸᛲᲁᲀ() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            unsafe.putObjectVolatile(this, ᛵᛵᛱᲁ.ᲁᲈᛳᛸ, (Object) null);
            unsafe.putObjectVolatile(this, ᛵᛵᛱᲁ.ᲀᛵᛵᲁ, (Object) null);
            notifyAll();
        }
    }

    @Override // yyds.ᛵᛵᛱᲁ, yyds.ᲇᲈᛲᲈ
    public final ᛳᛸᲈᛴ ᛸᛴᲈᛳ(long j, Runnable runnable, ᲁᲇᛷᛱ r6) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return ᛶᛳᛴᲁ.ᛴᛱᛲᛵ;
        }
        long jNanoTime = System.nanoTime();
        ᲀᲈᛵᛸ r7 = new ᲀᲈᛵᛸ(j2 + jNanoTime, runnable);
        ᛶᛱᛸᛲ(jNanoTime, r7);
        return r7;
    }

    @Override // yyds.ᛵᛵᛱᲁ
    public final void ᲁᛱᲀᲈ(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.ᲁᛱᲀᲈ(runnable);
    }
}
