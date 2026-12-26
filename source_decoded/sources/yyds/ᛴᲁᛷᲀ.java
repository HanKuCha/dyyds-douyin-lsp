package yyds;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲁᛷᲀ extends Thread {
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;
    public final ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final ᲈᛳᛳᛶ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛱᛲᛸᛲ ᛶᛲᲁᲀ;
    public int ᛷᲈᛸᲀ;
    public long ᛸᛳᛱᛷ;
    public long ᲀᛵᛵᲁ;
    public boolean ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public static final /* synthetic */ AtomicIntegerFieldUpdater ᲁᛱᲇᛳ = AtomicIntegerFieldUpdater.newUpdater(ᛴᲁᛷᲀ.class, "workerCtl$volatile");
    public static final /* synthetic */ long ᛲᛴᲁᛷ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᛴᲁᛷᲀ.class.getDeclaredField("workerCtl$volatile"));

    public ᛴᲁᛷᲀ(ᛱᛲᛸᛲ r3, int i) {
        this.ᛶᛲᲁᲀ = r3;
        setDaemon(true);
        setContextClassLoader(ᛱᛲᛸᛲ.class.getClassLoader());
        this.ᛴᛱᛲᛵ = new ᲈᛳᛳᛶ();
        this.ᛲᛲᛸᲈ = new ᛶᲀᛳᛲ();
        this.ᲁᲈᲁᛶ = 4;
        this.nextParkedWorker = ᛱᛲᛸᛲ.ᲇᲈᛱᛵ;
        int iNanoTime = (int) System.nanoTime();
        this.ᛷᲈᛸᲀ = iNanoTime == 0 ? 42 : iNanoTime;
        ᛴᛱᛲᛵ(i);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j;
        int i;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                int i2 = 5;
                if (ᛱᛲᛸᛲ.ᛲᛴᲁᛷ.get(this.ᛶᛲᲁᲀ) != 0 || this.ᲁᲈᲁᛶ == 5) {
                    break loop0;
                }
                ᛸᲀᛳᛲ r0 = ᛶᛴᛵᲁ(this.ᲁᲈᛳᛸ);
                int i3 = 3;
                if (r0 != null) {
                    this.ᲀᛵᛵᲁ = 0L;
                    ᛱᛲᛸᛲ r4 = this.ᛶᛲᲁᲀ;
                    this.ᛸᛳᛱᛷ = 0L;
                    if (this.ᲁᲈᲁᛶ == 3) {
                        this.ᲁᲈᲁᛶ = 2;
                    }
                    if (!r0.ᛲᛲᛸᲈ) {
                        try {
                            r0.run();
                            break;
                        } catch (Throwable th) {
                            Thread threadCurrentThread = Thread.currentThread();
                            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                            break;
                        }
                    }
                    if (ᲁᲈᲁᛶ(2) && !r4.ᲀᛵᛵᲁ() && !r4.ᛴᛱᛲᛵ(ᛱᛲᛸᛲ.ᲁᛱᲇᛳ.get(r4))) {
                        r4.ᲀᛵᛵᲁ();
                    }
                    try {
                        r0.run();
                    } catch (Throwable th2) {
                        Thread threadCurrentThread2 = Thread.currentThread();
                        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                    }
                    ᛱᛲᛸᛲ.ᲁᛱᲇᛳ.addAndGet(r4, -2097152L);
                    if (this.ᲁᲈᲁᛶ == 5) {
                        break;
                    }
                    this.ᲁᲈᲁᛶ = 4;
                    break;
                }
                this.ᲁᲈᛳᛸ = false;
                if (this.ᲀᛵᛵᲁ == 0) {
                    Object obj = this.nextParkedWorker;
                    ᛸᛲᲈᛴ r5 = ᛱᛲᛸᛲ.ᲇᲈᛱᛵ;
                    if (obj != r5) {
                        ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.putIntVolatile(this, ᛲᛴᲁᛷ, -1);
                        while (this.nextParkedWorker != ᛱᛲᛸᛲ.ᲇᲈᛱᛵ) {
                            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                            long j2 = ᛲᛴᲁᛷ;
                            if (unsafe.getIntVolatile(this, j2) != -1) {
                                break;
                            }
                            ᛱᛲᛸᛲ r6 = this.ᛶᛲᲁᲀ;
                            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ᛱᛲᛸᛲ.ᛲᛴᲁᛷ;
                            if (atomicIntegerFieldUpdater.get(r6) != 0 || this.ᲁᲈᲁᛶ == i2) {
                                break;
                            }
                            ᲁᲈᲁᛶ(i3);
                            Thread.interrupted();
                            if (this.ᛸᛳᛱᛷ == 0) {
                                this.ᛸᛳᛱᛷ = System.nanoTime() + this.ᛶᛲᲁᲀ.ᲁᲈᲁᛶ;
                            }
                            LockSupport.parkNanos(this.ᛶᛲᲁᲀ.ᲁᲈᲁᛶ);
                            if (System.nanoTime() - this.ᛸᛳᛱᛷ >= 0) {
                                this.ᛸᛳᛱᛷ = 0L;
                                ᛱᛲᛸᛲ r8 = this.ᛶᛲᲁᲀ;
                                synchronized (r8.ᲁᲈᛳᛸ) {
                                    if (!(atomicIntegerFieldUpdater.get(r8) != 0)) {
                                        AtomicLongFieldUpdater atomicLongFieldUpdater = ᛱᛲᛸᛲ.ᲁᛱᲇᛳ;
                                        if (((int) (atomicLongFieldUpdater.get(r8) & 2097151)) > r8.ᛴᛱᛲᛵ) {
                                            if (unsafe.compareAndSwapInt(this, j2, -1, 1)) {
                                                int i4 = this.indexInArray;
                                                ᛴᛱᛲᛵ(0);
                                                r8.ᲇᛸᛵᛶ(this, i4, 0);
                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(r8) & 2097151);
                                                if (andDecrement != i4) {
                                                    ᛴᲁᛷᲀ r3 = (ᛴᲁᛷᲀ) r8.ᲁᲈᛳᛸ.ᲈᛵᲇᛶ(andDecrement);
                                                    r8.ᲁᲈᛳᛸ.ᲇᛲᛲᛳ(i4, r3);
                                                    r3.ᛴᛱᛲᛵ(i4);
                                                    r8.ᲇᛸᛵᛶ(r3, andDecrement, i4);
                                                }
                                                r8.ᲁᲈᛳᛸ.ᲇᛲᛲᛳ(andDecrement, null);
                                                this.ᲁᲈᲁᛶ = 5;
                                            }
                                        }
                                    }
                                }
                            }
                            i2 = 5;
                            i3 = 3;
                        }
                    } else {
                        ᛱᛲᛸᛲ r11 = this.ᛶᛲᲁᲀ;
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = ᛱᛲᛸᛲ.ᛶᛲᲁᲀ;
                        if (this.nextParkedWorker == r5) {
                            do {
                                j = atomicLongFieldUpdater2.get(r11);
                                i = this.indexInArray;
                                this.nextParkedWorker = r11.ᲁᲈᛳᛸ.ᲈᛵᲇᛶ((int) (j & 2097151));
                            } while (!atomicLongFieldUpdater2.compareAndSet(r11, j, ((2097152 + j) & (-2097152)) | ((long) i)));
                        }
                    }
                } else {
                    if (z) {
                        ᲁᲈᲁᛶ(3);
                        Thread.interrupted();
                        LockSupport.parkNanos(this.ᲀᛵᛵᲁ);
                        this.ᲀᛵᛵᲁ = 0L;
                        break;
                    }
                    z = true;
                }
            }
        }
        ᲁᲈᲁᛶ(5);
    }

    public final void ᛲᛲᛸᲈ(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final void ᛴᛱᛲᛵ(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ᛶᛲᲁᲀ.ᛸᛳᛱᛷ);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final ᛸᲀᛳᛲ ᛶᛴᛵᲁ(boolean z) {
        ᛸᲀᛳᛲ r1;
        ᛸᲀᛳᛲ r2;
        long j;
        Unsafe unsafe;
        int i = this.ᲁᲈᲁᛶ;
        ᛱᛲᛸᛲ r3 = this.ᛶᛲᲁᲀ;
        ᛸᲀᛳᛲ r8 = null;
        ᲈᛳᛳᛶ r11 = this.ᛴᛱᛲᛵ;
        if (i != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ᛱᛲᛸᛲ.ᲁᛱᲇᛳ;
            do {
                j = atomicLongFieldUpdater.get(r3);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    r11.getClass();
                    long j2 = ᲈᛳᛳᛶ.ᛴᛱᛲᛵ;
                    loop1: while (true) {
                        Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        ᛸᲀᛳᛲ r14 = (ᛸᲀᛳᛲ) unsafe2.getObjectVolatile(r11, j2);
                        if (r14 == null || !r14.ᛲᛲᛸᲈ) {
                            int intVolatile = unsafe2.getIntVolatile(r11, ᲈᛳᛳᛶ.ᲇᛸᛵᛶ);
                            int intVolatile2 = unsafe2.getIntVolatile(r11, ᲈᛳᛳᛶ.ᛲᛲᛸᲈ);
                            while (intVolatile != intVolatile2 && ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(r11, ᲈᛳᛳᛶ.ᛸᛲᛵᲁ) != 0) {
                                intVolatile2--;
                                ᛸᲀᛳᛲ r4 = r11.ᛸᛲᛵᲁ(intVolatile2, true);
                                if (r4 != null) {
                                    r8 = r4;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                            if (unsafe.compareAndSwapObject(r11, ᲈᛳᛳᛶ.ᛴᛱᛲᛵ, r14, (Object) null)) {
                                r8 = r14;
                                break loop1;
                            }
                        } while (unsafe.getObjectVolatile(r11, j2) == r14);
                    }
                    if (r8 != null) {
                        return r8;
                    }
                    ᛸᲀᛳᛲ r5 = (ᛸᲀᛳᛲ) r3.ᛷᲈᛸᲀ.ᛸᛲᛵᲁ();
                    return r5 == null ? ᛸᛳᛱᛷ(1) : r5;
                }
            } while (!ᛱᛲᛸᛲ.ᲁᛱᲇᛳ.compareAndSet(r3, j, j - 4398046511104L));
            this.ᲁᲈᲁᛶ = 1;
        }
        if (z) {
            boolean z2 = ᛸᛲᛵᲁ(r3.ᛴᛱᛲᛵ << 1) == 0;
            if (z2 && (r2 = ᲇᛸᛵᛶ()) != null) {
                return r2;
            }
            r11.getClass();
            ᛸᲀᛳᛲ r6 = (ᛸᲀᛳᛲ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getAndSetObject(r11, ᲈᛳᛳᛶ.ᛴᛱᛲᛵ, (Object) null);
            if (r6 == null) {
                r6 = r11.ᲇᛲᛲᛳ();
            }
            if (r6 != null) {
                return r6;
            }
            if (!z2 && (r1 = ᲇᛸᛵᛶ()) != null) {
                return r1;
            }
        } else {
            ᛸᲀᛳᛲ r7 = ᲇᛸᛵᛶ();
            if (r7 != null) {
                return r7;
            }
        }
        return ᛸᛳᛱᛷ(3);
    }

    public final int ᛸᛲᛵᲁ(int i) {
        int i2 = this.ᛷᲈᛸᲀ;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.ᛷᲈᛸᲀ = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
    }

    public final ᛸᲀᛳᛲ ᛸᛳᛱᛷ(int i) {
        int i2;
        long j;
        ᛸᲀᛳᛲ r7;
        long j2;
        long j3;
        Unsafe unsafe;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ᛱᛲᛸᛲ.ᲁᛱᲇᛳ;
        ᛱᛲᛸᛲ r3 = this.ᛶᛲᲁᲀ;
        int i3 = (int) (atomicLongFieldUpdater.get(r3) & 2097151);
        ᛸᲀᛳᛲ r4 = null;
        if (i3 < 2) {
            return null;
        }
        int i4 = ᛸᛲᛵᲁ(i3);
        int i5 = 0;
        long jMin = Long.MAX_VALUE;
        while (i5 < i3) {
            i4++;
            if (i4 > i3) {
                i4 = 1;
            }
            ᛴᲁᛷᲀ r5 = (ᛴᲁᛷᲀ) r3.ᲁᲈᛳᛸ.ᲈᛵᲇᛶ(i4);
            if (r5 == null || r5 == this) {
                i2 = i3;
            } else {
                ᲈᛳᛳᛶ r6 = r5.ᛴᛱᛲᛵ;
                if (i != 3) {
                    r6.getClass();
                    Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    int intVolatile = unsafe2.getIntVolatile(r6, ᲈᛳᛳᛶ.ᲇᛸᛵᛶ);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(r6, ᲈᛳᛳᛶ.ᛲᛲᛸᲈ);
                    boolean z = i == 1;
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i3;
                                if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(r6, ᲈᛳᛳᛶ.ᛸᛲᛵᲁ) == 0) {
                                }
                            } else {
                                i2 = i3;
                            }
                            int i6 = intVolatile + 1;
                            ᛸᲀᛳᛲ r2 = r6.ᛸᛲᛵᲁ(intVolatile, z);
                            if (r2 != null) {
                                r7 = r2;
                                break;
                            }
                            intVolatile = i6;
                            i3 = i2;
                        } else {
                            i2 = i3;
                        }
                        r7 = r4;
                        break;
                    }
                } else {
                    r7 = r6.ᲇᛲᛲᛳ();
                    i2 = i3;
                    j = 0;
                }
                ᛶᲀᛳᛲ r8 = this.ᛲᛲᛸᲈ;
                if (r7 == null) {
                    j2 = -1;
                    long j4 = ᲈᛳᛳᛶ.ᛴᛱᛲᛵ;
                    while (true) {
                        ᛸᲀᛳᛲ r9 = (ᛸᲀᛳᛲ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r6, j4);
                        if (r9 != null) {
                            if (((r9.ᛲᛲᛸᲈ ? 1 : 2) & i) != 0) {
                                ᛳᛲᲇᲀ.ᛴᛱᛲᛵ.getClass();
                                ᲈᛳᛳᛶ r13 = r6;
                                long jNanoTime = System.nanoTime() - r9.ᛴᛱᛲᛵ;
                                long j5 = ᛳᛲᲇᲀ.ᲈᛵᲇᛶ;
                                if (jNanoTime < j5) {
                                    j3 = j5 - jNanoTime;
                                    break;
                                }
                                do {
                                    unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                                    if (unsafe.compareAndSwapObject(r13, ᲈᛳᛳᛶ.ᛴᛱᛲᛵ, r9, (Object) null)) {
                                        r8.ᛴᛱᛲᛵ = r9;
                                        j3 = -1;
                                        break;
                                    }
                                } while (unsafe.getObjectVolatile(r13, j4) == r9);
                                r6 = r13;
                            }
                        }
                        j3 = -2;
                        break;
                    }
                } else {
                    r8.ᛴᛱᛲᛵ = r7;
                    j3 = -1;
                    j2 = -1;
                }
                if (j3 == j2) {
                    ᛸᲀᛳᛲ r0 = (ᛸᲀᛳᛲ) r8.ᛴᛱᛲᛵ;
                    r8.ᛴᛱᛲᛵ = null;
                    return r0;
                }
                if (j3 > j) {
                    jMin = Math.min(jMin, j3);
                }
            }
            i5++;
            i3 = i2;
            r4 = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.ᲀᛵᛵᲁ = jMin;
        return null;
    }

    public final boolean ᲁᲈᲁᛶ(int i) {
        int i2 = this.ᲁᲈᲁᛶ;
        boolean z = i2 == 1;
        if (z) {
            ᛱᛲᛸᛲ.ᲁᛱᲇᛳ.addAndGet(this.ᛶᛲᲁᲀ, 4398046511104L);
        }
        if (i2 != i) {
            this.ᲁᲈᲁᛶ = i;
        }
        return z;
    }

    public final Object ᲇᛲᛲᛳ() {
        return this.nextParkedWorker;
    }

    public final ᛸᲀᛳᛲ ᲇᛸᛵᛶ() {
        int i = ᛸᛲᛵᲁ(2);
        ᛱᛲᛸᛲ r2 = this.ᛶᛲᲁᲀ;
        ᛷᲀᛱᲀ r1 = r2.ᛷᲈᛸᲀ;
        ᛷᲀᛱᲀ r3 = r2.ᲀᛵᛵᲁ;
        if (i == 0) {
            ᛸᲀᛳᛲ r4 = (ᛸᲀᛳᛲ) r3.ᛸᛲᛵᲁ();
            return r4 != null ? r4 : (ᛸᲀᛳᛲ) r1.ᛸᛲᛵᲁ();
        }
        ᛸᲀᛳᛲ r0 = (ᛸᲀᛳᛲ) r1.ᛸᛲᛵᲁ();
        return r0 != null ? r0 : (ᛸᲀᛳᛲ) r3.ᛸᛲᛵᲁ();
    }

    public final int ᲈᛵᲇᛶ() {
        return this.indexInArray;
    }
}
