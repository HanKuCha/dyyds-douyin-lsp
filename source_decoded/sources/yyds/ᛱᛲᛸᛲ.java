package yyds;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛸᛲ implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;
    public final int ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public final ᛷᲀᛱᲀ ᛷᲈᛸᲀ;
    public final String ᛸᛳᛱᛷ;
    public final ᛷᲀᛱᲀ ᲀᛵᛵᲁ;
    public final ᲁᲀᲁᛲ ᲁᲈᛳᛸ;
    public final long ᲁᲈᲁᛶ;
    public static final /* synthetic */ AtomicLongFieldUpdater ᛶᛲᲁᲀ = AtomicLongFieldUpdater.newUpdater(ᛱᛲᛸᛲ.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater ᲁᛱᲇᛳ = AtomicLongFieldUpdater.newUpdater(ᛱᛲᛸᛲ.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater ᛲᛴᲁᛷ = AtomicIntegerFieldUpdater.newUpdater(ᛱᛲᛸᛲ.class, "_isTerminated$volatile");
    public static final ᛸᛲᲈᛴ ᲇᲈᛱᛵ = new ᛸᛲᲈᛴ("NOT_IN_STACK", 1);

    public ᛱᛲᛸᛲ(long j, String str, int i, int i2) {
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = i2;
        this.ᲁᲈᲁᛶ = j;
        this.ᛸᛳᛱᛷ = str;
        if (i < 1) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Core pool size ", i, " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.ᲀᛵᛵᲁ = new ᛷᲀᛱᲀ();
        this.ᛷᲈᛸᲀ = new ᛷᲀᛱᲀ();
        this.ᲁᲈᛳᛸ = new ᲁᲀᲁᛲ((i + 1) << 1);
        this.controlState$volatile = ((long) i) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void ᛸᛲᛵᲁ(ᛱᛲᛸᛲ r1, Runnable runnable, int i) {
        r1.ᲇᛲᛲᛳ(runnable, false, (i & 4) == 0);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i;
        ᛸᲀᛳᛲ r1;
        if (ᛲᛴᲁᛷ.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            ᛴᲁᛷᲀ r0 = threadCurrentThread instanceof ᛴᲁᛷᲀ ? (ᛴᲁᛷᲀ) threadCurrentThread : null;
            if (r0 == null || r0.ᛶᛲᲁᲀ != this) {
                r0 = null;
            }
            synchronized (this.ᲁᲈᛳᛸ) {
                i = (int) (ᲁᛱᲇᛳ.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    ᛴᲁᛷᲀ r5 = (ᛴᲁᛷᲀ) this.ᲁᲈᛳᛸ.ᲈᛵᲇᛶ(i2);
                    if (r5 != r0) {
                        while (r5.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(r5);
                            r5.join(10000L);
                        }
                        ᲈᛳᛳᛶ r6 = r5.ᛴᛱᛲᛵ;
                        ᛷᲀᛱᲀ r7 = this.ᛷᲈᛸᲀ;
                        r6.getClass();
                        ᛸᲀᛳᛲ r8 = (ᛸᲀᛳᛲ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getAndSetObject(r6, ᲈᛳᛳᛶ.ᛴᛱᛲᛵ, (Object) null);
                        if (r8 != null) {
                            r7.ᛶᛴᛵᲁ(r8);
                        }
                        while (true) {
                            ᛸᲀᛳᛲ r9 = r6.ᲇᛲᛲᛳ();
                            if (r9 == null) {
                                break;
                            } else {
                                r7.ᛶᛴᛵᲁ(r9);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ();
            this.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ();
            while (true) {
                if (r0 != null) {
                    r1 = r0.ᛶᛴᛵᲁ(true);
                    if (r1 == null) {
                        r1 = (ᛸᲀᛳᛲ) this.ᲀᛵᛵᲁ.ᛸᛲᛵᲁ();
                        if (r1 == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    r1 = (ᛸᲀᛳᛲ) this.ᲀᛵᛵᲁ.ᛸᛲᛵᲁ();
                    if (r1 == null && (r1 = (ᛸᲀᛳᛲ) this.ᛷᲈᛸᲀ.ᛸᛲᛵᲁ()) == null) {
                        break;
                    }
                }
                try {
                    r1.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (r0 != null) {
                r0.ᲁᲈᲁᛶ(5);
            }
            ᛶᛲᲁᲀ.set(this, 0L);
            ᲁᛱᲇᛳ.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ᛸᛲᛵᲁ(this, runnable, 6);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        ᲁᲀᲁᛲ r1 = this.ᲁᲈᛳᛸ;
        int i = r1.ᛶᛴᛵᲁ();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < i; i7++) {
            ᛴᲁᛷᲀ r10 = (ᛴᲁᛷᲀ) r1.ᲈᛵᲇᛶ(i7);
            if (r10 != null) {
                ᲈᛳᛳᛶ r11 = r10.ᛴᛱᛲᛵ;
                r11.getClass();
                Object objectVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r11, ᲈᛳᛳᛶ.ᛴᛱᛲᛵ);
                int i8 = r11.ᲈᛵᲇᛶ();
                if (objectVolatile != null) {
                    i8++;
                }
                int i9 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r10.ᲁᲈᲁᛶ);
                if (i9 == 0) {
                    i2++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i8);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (i9 == 1) {
                    i3++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i8);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i9 == 2) {
                    i4++;
                } else if (i9 == 3) {
                    i5++;
                    if (i8 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i8);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i9 != 4) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return null;
                    }
                    i6++;
                }
            }
        }
        long j = ᲁᛱᲇᛳ.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.ᛸᛳᛱᛷ);
        sb4.append('@');
        sb4.append(ᛳᛲᛵᲁ.ᛷᲈᛸᲀ(this));
        sb4.append("[Pool Size {core = ");
        int i10 = this.ᛴᛱᛲᛵ;
        sb4.append(i10);
        sb4.append(", max = ");
        sb4.append(this.ᛲᛲᛸᲈ);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i2);
        sb4.append(", blocking = ");
        sb4.append(i3);
        sb4.append(", parked = ");
        sb4.append(i4);
        sb4.append(", dormant = ");
        sb4.append(i5);
        sb4.append(", terminated = ");
        sb4.append(i6);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.ᛷᲈᛸᲀ.ᲇᛲᛲᛳ());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i10 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public final boolean ᛴᛱᛲᛵ(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.ᛴᛱᛲᛵ;
        if (i < i2) {
            int i3 = ᲈᛵᲇᛶ();
            if (i3 == 1 && i2 > 1) {
                ᲈᛵᲇᛶ();
            }
            if (i3 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean ᲀᛵᛵᲁ() {
        ᛱᛲᛸᛲ r0;
        ᛸᛲᲈᛴ r9;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ᛶᛲᲁᲀ;
            long j = atomicLongFieldUpdater.get(this);
            ᛴᲁᛷᲀ r6 = (ᛴᲁᛷᲀ) this.ᲁᲈᛳᛸ.ᲈᛵᲇᛶ((int) (2097151 & j));
            if (r6 == null) {
                r6 = null;
                r0 = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object obj = r6.ᲇᛲᛲᛳ();
                while (true) {
                    r9 = ᲇᲈᛱᛵ;
                    if (obj == r9) {
                        i = -1;
                        break;
                    }
                    if (obj == null) {
                        i = 0;
                        break;
                    }
                    ᛴᲁᛷᲀ r1 = (ᛴᲁᛷᲀ) obj;
                    i = r1.ᲈᛵᲇᛶ();
                    if (i != 0) {
                        break;
                    }
                    obj = r1.ᲇᛲᛲᛳ();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    ᛱᛲᛸᛲ r2 = this;
                    boolean zCompareAndSet = atomicLongFieldUpdater.compareAndSet(r2, j, j2 | ((long) i));
                    r0 = r2;
                    if (zCompareAndSet) {
                        r6.ᛲᛲᛸᲈ(r9);
                    }
                    this = r0;
                } else {
                    continue;
                }
            }
            if (r6 == null) {
                return false;
            }
            if (ᛴᲁᛷᲀ.ᲁᛱᲇᛳ.compareAndSet(r6, -1, 0)) {
                LockSupport.unpark(r6);
                return true;
            }
            this = r0;
        }
    }

    public final void ᲇᛲᛲᛳ(Runnable runnable, boolean z, boolean z2) {
        ᛸᲀᛳᛲ r11;
        int i;
        ᛳᛲᲇᲀ.ᛴᛱᛲᛵ.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof ᛸᲀᛳᛲ) {
            r11 = (ᛸᲀᛳᛲ) runnable;
            r11.ᛴᛱᛲᛵ = jNanoTime;
            r11.ᛲᛲᛸᲈ = z;
        } else {
            r11 = new ᲀᛶᛲᲁ(runnable, jNanoTime, z);
        }
        boolean z3 = r11.ᛲᛲᛸᲈ;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ᲁᛱᲇᛳ;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        ᛴᲁᛷᲀ r3 = threadCurrentThread instanceof ᛴᲁᛷᲀ ? (ᛴᲁᛷᲀ) threadCurrentThread : null;
        if (r3 == null || r3.ᛶᛲᲁᲀ != this) {
            r3 = null;
        }
        if (r3 != null && (i = r3.ᲁᲈᲁᛶ) != 5 && (r11.ᛲᛲᛸᲈ || i != 2)) {
            r3.ᲁᲈᛳᛸ = true;
            ᲈᛳᛳᛶ r6 = r3.ᛴᛱᛲᛵ;
            if (z2) {
                r11 = r6.ᛶᛴᛵᲁ(r11);
            } else {
                r6.getClass();
                ᛸᲀᛳᛲ r12 = (ᛸᲀᛳᛲ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getAndSetObject(r6, ᲈᛳᛳᛶ.ᛴᛱᛲᛵ, r11);
                r11 = r12 == null ? null : r6.ᛶᛴᛵᲁ(r12);
            }
        }
        if (r11 != null) {
            if (!(r11.ᛲᛲᛸᲈ ? this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ(r11) : this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ(r11))) {
                throw new RejectedExecutionException(ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(), this.ᛸᛳᛱᛷ, " was terminated"));
            }
        }
        boolean z4 = z2 && r3 != null;
        if (z3) {
            if (z4 || ᲀᛵᛵᲁ() || ᛴᛱᛲᛵ(jAddAndGet)) {
                return;
            }
            ᲀᛵᛵᲁ();
            return;
        }
        if (z4 || ᲀᛵᛵᲁ() || ᛴᛱᛲᛵ(atomicLongFieldUpdater.get(this))) {
            return;
        }
        ᲀᛵᛵᲁ();
    }

    public final void ᲇᛸᛵᛶ(ᛴᲁᛷᲀ r9, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ᛶᛲᲁᲀ;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object obj = r9.ᲇᛲᛲᛳ();
                    while (true) {
                        if (obj == ᲇᲈᛱᛵ) {
                            i3 = -1;
                            break;
                        }
                        if (obj == null) {
                            i3 = 0;
                            break;
                        }
                        ᛴᲁᛷᲀ r1 = (ᛴᲁᛷᲀ) obj;
                        int i4 = r1.ᲈᛵᲇᛶ();
                        if (i4 != 0) {
                            i3 = i4;
                            break;
                        }
                        obj = r1.ᲇᛲᛲᛳ();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | ((long) i3);
                ᛱᛲᛸᛲ r2 = this;
                if (atomicLongFieldUpdater.compareAndSet(r2, j, j3)) {
                    return;
                } else {
                    this = r2;
                }
            }
        }
    }

    public final int ᲈᛵᲇᛶ() {
        synchronized (this.ᲁᲈᛳᛸ) {
            if (ᛲᛴᲁᛷ.get(this) != 0) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = ᲁᛱᲇᛳ;
            long j = atomicLongFieldUpdater.get(this);
            int i = (int) (j & 2097151);
            int i2 = i - ((int) ((j & 4398044413952L) >> 21));
            if (i2 < 0) {
                i2 = 0;
            }
            if (i2 >= this.ᛴᛱᛲᛵ) {
                return 0;
            }
            if (i >= this.ᛲᛲᛸᲈ) {
                return 0;
            }
            int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
            if (i3 <= 0 || this.ᲁᲈᛳᛸ.ᲈᛵᲇᛶ(i3) != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            ᛴᲁᛷᲀ r5 = new ᛴᲁᛷᲀ(this, i3);
            this.ᲁᲈᛳᛸ.ᲇᛲᛲᛳ(i3, r5);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            r5.start();
            return i4;
        }
    }
}
