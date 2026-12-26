package yyds;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛵᛱᲁ extends ᛴᛶᛲᛳ implements ᲇᲈᛲᲈ {
    public static final /* synthetic */ int ᛶᛲᲁᲀ = 0;
    public static final /* synthetic */ long ᛷᲈᛸᲀ;
    public static final /* synthetic */ long ᲀᛵᛵᲁ;
    public static final /* synthetic */ long ᲁᲈᛳᛸ;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;
    public long ᛲᛲᛸᲈ;
    public ᛴᛳᛸᛶ ᛸᛳᛱᛷ;
    public boolean ᲁᲈᲁᛶ;

    static {
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        ᲁᲈᛳᛸ = unsafe.objectFieldOffset(ᛵᛵᛱᲁ.class.getDeclaredField("_queue$volatile"));
        ᲀᛵᛵᲁ = unsafe.objectFieldOffset(ᛵᛵᛱᲁ.class.getDeclaredField("_delayed$volatile"));
        ᛷᲈᛸᲀ = unsafe.objectFieldOffset(ᛵᛵᛱᲁ.class.getDeclaredField("_isCompleted$volatile"));
    }

    public void shutdown() {
        ᛸᛲᲈᛴ r10;
        Unsafe unsafe;
        ᲇᛴᛸᛲ r0;
        ᛶᛳᲇᲁ.ᛶᛴᛵᲁ.set(null);
        ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.putIntVolatile(this, ᛷᲈᛸᲀ, 1);
        ᛸᛲᲈᛴ r5 = ᛱᲈᛳᛲ.ᲈᛵᲇᛶ;
        long j = ᲁᲈᛳᛸ;
        loop0: while (true) {
            Object objectVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                r10 = r5;
                if (!(objectVolatile instanceof ᲈᲈᛴᲇ)) {
                    if (objectVolatile == r10) {
                        break;
                    }
                    ᲈᲈᛴᲇ r6 = new ᲈᲈᛴᲇ(8, true);
                    r6.ᛶᛴᛵᲁ((Runnable) objectVolatile);
                    do {
                        unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        if (unsafe.compareAndSwapObject(this, ᲁᲈᛳᛸ, objectVolatile, r6)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    r5 = r10;
                } else {
                    ((ᲈᲈᛴᲇ) objectVolatile).ᲈᛵᲇᛶ();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    r10 = r5;
                    if (!unsafe2.compareAndSwapObject(this, ᲁᲈᛳᛸ, (Object) null, r5)) {
                        if (unsafe2.getObjectVolatile(this, j) != null) {
                            break;
                        } else {
                            r5 = r10;
                        }
                    } else {
                        break loop0;
                    }
                }
                r5 = r10;
            }
        }
        while (ᛶᛵ() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            ᛸᲇᛱᛵ r4 = (ᛸᲇᛱᛵ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᲀᛵᛵᲁ);
            if (r4 == null) {
                return;
            }
            synchronized (r4) {
                r0 = r4.ᲈᛵᲇᛶ() > 0 ? r4.ᲇᛲᛲᛳ(0) : null;
            }
            if (r0 == null) {
                return;
            } else {
                ᛳᲁᲇ(jNanoTime, r0);
            }
        }
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final void ᛱᛸᛷᛸ(ᲁᲇᛷᛱ r1, Runnable runnable) {
        ᲁᛱᲀᲈ(runnable);
    }

    public void ᛳᲁᲇ(long j, ᲇᛴᛸᛲ r3) {
        ᛴᲀᲁᛳ.ᲁᛱᲇᛳ.ᛶᛱᛸᛲ(j, r3);
    }

    public final boolean ᛴᛸᲁᛷ() {
        ᛴᛳᛸᛶ r1 = this.ᛸᛳᛱᛷ;
        if (r1 == null) {
            return false;
        }
        ᛸᛴᛴᛵ r2 = (ᛸᛴᛴᛵ) (r1.isEmpty() ? null : r1.removeFirst());
        if (r2 == null) {
            return false;
        }
        r2.run();
        return true;
    }

    public final boolean ᛵᛱᛲᛴ(Runnable runnable) {
        ᛵᛵᛱᲁ r4;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        while (true) {
            Unsafe unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᲁᲈᛳᛸ;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, ᛷᲈᛸᲀ) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    ᛵᛵᛱᲁ r9 = this;
                    runnable2 = runnable;
                    r4 = r9;
                    if (!unsafe4.compareAndSwapObject(r9, ᲁᲈᛳᛸ, (Object) null, runnable2)) {
                        if (unsafe4.getObjectVolatile(r4, j) != null) {
                            break;
                        }
                        this = r4;
                        runnable = runnable2;
                    } else {
                        return true;
                    }
                }
                this = r4;
                runnable = runnable2;
            } else {
                r4 = this;
                runnable2 = runnable;
                if (objectVolatile instanceof ᲈᲈᛴᲇ) {
                    ᲈᲈᛴᲇ r14 = (ᲈᲈᛴᲇ) objectVolatile;
                    int i = r14.ᛶᛴᛵᲁ(runnable2);
                    if (i == 0) {
                        return true;
                    }
                    if (i == 1) {
                        ᲈᲈᛴᲇ r8 = r14.ᲇᛲᛲᛳ();
                        do {
                            unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                            if (unsafe2.compareAndSwapObject(r4, ᲁᲈᛳᛸ, objectVolatile, r8)) {
                                break;
                            }
                        } while (unsafe2.getObjectVolatile(r4, j) == objectVolatile);
                    } else if (i == 2) {
                        return false;
                    }
                    this = r4;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == ᛱᲈᛳᛲ.ᲈᛵᲇᛶ) {
                        return false;
                    }
                    ᲈᲈᛴᲇ r10 = new ᲈᲈᛴᲇ(8, true);
                    r10.ᛶᛴᛵᲁ((Runnable) objectVolatile);
                    r10.ᛶᛴᛵᲁ(runnable2);
                    do {
                        unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        if (unsafe.compareAndSwapObject(r4, ᲁᲈᛳᛸ, objectVolatile, r10)) {
                            return true;
                        }
                    } while (unsafe.getObjectVolatile(r4, j) == objectVolatile);
                    this = r4;
                    runnable = runnable2;
                }
            }
        }
    }

    public final void ᛵᛸᛵᛴ(ᛸᛴᛴᛵ r2) {
        ᛴᛳᛸᛶ r0 = this.ᛸᛳᛱᛷ;
        if (r0 == null) {
            r0 = new ᛴᛳᛸᛶ();
            this.ᛸᛳᛱᛷ = r0;
        }
        r0.addLast(r2);
    }

    public final void ᛶᛱᛸᛲ(long j, ᲇᛴᛸᛲ r14) {
        ᛵᛵᛱᲁ r6;
        int i;
        Unsafe unsafe;
        Thread thread;
        long j2 = ᲀᛵᛵᲁ;
        Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        if (unsafe2.getIntVolatile(this, ᛷᲈᛸᲀ) != 0) {
            r6 = this;
            i = 1;
        } else {
            ᛸᲇᛱᛵ r3 = (ᛸᲇᛱᛵ) unsafe2.getObjectVolatile(this, j2);
            if (r3 == null) {
                ᛸᲇᛱᛵ r10 = new ᛸᲇᛱᛵ();
                r10.ᲇᛲᛲᛳ = j;
                while (true) {
                    unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    r6 = this;
                    if (unsafe.compareAndSwapObject(r6, ᲀᛵᛵᲁ, (Object) null, r10) || unsafe.getObjectVolatile(r6, j2) != null) {
                        break;
                    } else {
                        this = r6;
                    }
                }
                r3 = (ᛸᲇᛱᛵ) unsafe.getObjectVolatile(r6, j2);
                unsafe2 = unsafe;
            } else {
                r6 = this;
            }
            i = r14.ᲈᛵᲇᛶ(j, r3, r6);
        }
        if (i != 0) {
            if (i == 1) {
                r6.ᛳᲁᲇ(j, r14);
                return;
            } else {
                if (i != 2) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("unexpected result");
                    return;
                }
                return;
            }
        }
        ᛸᲇᛱᛵ r11 = (ᛸᲇᛱᛵ) unsafe2.getObjectVolatile(r6, j2);
        ᲇᛴᛸᛲ r12 = null;
        if (r11 != null) {
            synchronized (r11) {
                ᲇᛴᛸᛲ[] r13 = r11.ᛶᛴᛵᲁ;
                r12 = r13 != null ? r13[0] : null;
            }
        }
        if (r12 != r14 || Thread.currentThread() == (thread = r6.ᛶᛲᲈᲈ())) {
            return;
        }
        LockSupport.unpark(thread);
    }

    public abstract Thread ᛶᛲᲈᲈ();

    public final long ᛶᛵ() {
        Unsafe unsafe;
        ᛵᛵᛱᲁ r7;
        Unsafe unsafe2;
        Runnable runnable;
        ᲇᛴᛸᛲ r12;
        ᛸᛲᲈᛴ r0 = ᛱᲈᛳᛲ.ᲈᛵᲇᛶ;
        long j = ᲁᲈᛳᛸ;
        if (!ᛴᛸᲁᛷ()) {
            ᛷᲀᛴᛱ();
            loop0: while (true) {
                unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile == null) {
                    r7 = this;
                } else if (objectVolatile instanceof ᲈᲈᛴᲇ) {
                    ᲈᲈᛴᲇ r6 = (ᲈᲈᛴᲇ) objectVolatile;
                    Object obj = r6.ᛸᛲᛵᲁ();
                    if (obj != ᲈᲈᛴᲇ.ᲇᛸᛵᛶ) {
                        Runnable runnable2 = (Runnable) obj;
                        r7 = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    ᲈᲈᛴᲇ r11 = r6.ᲇᛲᛲᛳ();
                    while (true) {
                        Unsafe unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        r7 = this;
                        if (unsafe3.compareAndSwapObject(r7, ᲁᲈᛳᛸ, objectVolatile, r11) || unsafe3.getObjectVolatile(r7, j) != objectVolatile) {
                            break;
                        }
                        this = r7;
                    }
                    this = r7;
                } else {
                    r7 = this;
                    if (objectVolatile != r0) {
                        do {
                            unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                            if (unsafe2.compareAndSwapObject(r7, ᲁᲈᛳᛸ, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(r7, j) == objectVolatile);
                        this = r7;
                    }
                }
                unsafe2 = unsafe;
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            ᛴᛳᛸᛶ r13 = r7.ᛸᛳᛱᛷ;
            if (((r13 == null || r13.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(r7, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof ᲈᲈᛴᲇ) {
                        long longVolatile = unsafe2.getLongVolatile((ᲈᲈᛴᲇ) objectVolatile2, ᲈᲈᛴᲇ.ᛲᛲᛸᲈ);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == r0) {
                        return Long.MAX_VALUE;
                    }
                }
                ᛸᲇᛱᛵ r14 = (ᛸᲇᛱᛵ) unsafe.getObjectVolatile(r7, ᲀᛵᛵᲁ);
                if (r14 != null) {
                    synchronized (r14) {
                        ᲇᛴᛸᛲ[] r1 = r14.ᛶᛴᛵᲁ;
                        r12 = r1 != null ? r1[0] : null;
                    }
                    if (r12 != null) {
                        long jNanoTime = r12.ᛴᛱᛲᛵ - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public final void ᛶᲈᛸ(boolean z) {
        long j = this.ᛲᛲᛸᲈ - (z ? 4294967296L : 1L);
        this.ᛲᛲᛸᲈ = j;
        if (j > 0 || !this.ᲁᲈᲁᛶ) {
            return;
        }
        shutdown();
    }

    public final void ᛷᲀᛴᛱ() {
        ᲇᛴᛸᛲ r4;
        ᛸᲇᛱᛵ r0 = (ᛸᲇᛱᛵ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᲀᛵᛵᲁ);
        if (r0 == null || r0.ᲈᛵᲇᛶ() == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (r0) {
                ᲇᛴᛸᛲ[] r3 = r0.ᛶᛴᛵᲁ;
                r4 = null;
                ᲇᛴᛸᛲ r5 = r3 != null ? r3[0] : null;
                if (r5 != null) {
                    r4 = ((jNanoTime - r5.ᛴᛱᛲᛵ) > 0L ? 1 : ((jNanoTime - r5.ᛴᛱᛲᛵ) == 0L ? 0 : -1)) >= 0 ? ᛵᛱᛲᛴ(r5) : false ? r0.ᲇᛲᛲᛳ(0) : null;
                }
            }
        } while (r4 != null);
    }

    @Override // yyds.ᲇᲈᛲᲈ
    public final void ᛸᛳᛶᲁ(long j, ᛶᛴᛲᛵ r6) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            ᲁᲇᛱ r2 = new ᲁᲇᛱ(this, j2 + jNanoTime, r6);
            ᛶᛱᛸᛲ(jNanoTime, r2);
            r6.ᛳᲈᲁᛲ(new ᛴᛱᛳ(r2, (byte) 2));
        }
    }

    public ᛳᛸᲈᛴ ᛸᛴᲈᛳ(long j, Runnable runnable, ᲁᲇᛷᛱ r4) {
        return ᛶᛷᲇᛶ.ᛶᛴᛵᲁ.ᛸᛴᲈᛳ(j, runnable, r4);
    }

    public void ᲁᛱᲀᲈ(Runnable runnable) {
        ᛷᲀᛴᛱ();
        if (!ᛵᛱᛲᛴ(runnable)) {
            ᛴᲀᲁᛳ.ᲁᛱᲇᛳ.ᲁᛱᲀᲈ(runnable);
            return;
        }
        Thread thread = ᛶᛲᲈᲈ();
        if (Thread.currentThread() != thread) {
            LockSupport.unpark(thread);
        }
    }

    public final boolean ᲁᛳᛵᲀ() {
        ᛴᛳᛸᛶ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null ? r0.isEmpty() : true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            ᛸᲇᛱᛵ r3 = (ᛸᲇᛱᛵ) unsafe.getObjectVolatile(this, ᲀᛵᛵᲁ);
            if (r3 != null && r3.ᲈᛵᲇᛶ() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, ᲁᲈᛳᛸ);
            if (objectVolatile != null) {
                if (objectVolatile instanceof ᲈᲈᛴᲇ) {
                    long longVolatile = unsafe.getLongVolatile((ᲈᲈᛴᲇ) objectVolatile, ᲈᲈᛴᲇ.ᛲᛲᛸᲈ);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == ᛱᲈᛳᛲ.ᲈᛵᲇᛶ) {
                }
            }
            return true;
        }
        return false;
    }

    public final void ᲇᛱᲈᛵ(boolean z) {
        this.ᛲᛲᛸᲈ = (z ? 4294967296L : 1L) + this.ᛲᛲᛸᲈ;
        if (z) {
            return;
        }
        this.ᲁᲈᲁᛶ = true;
    }
}
