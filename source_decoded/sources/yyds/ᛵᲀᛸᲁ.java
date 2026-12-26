package yyds;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛵᲀᛸᲁ {
    public static final /* synthetic */ long ᛲᛲᛸᲈ;
    public static final /* synthetic */ long ᛴᛱᛲᛵ;
    public static final /* synthetic */ AtomicLongFieldUpdater ᛸᛲᛵᲁ;
    public static final /* synthetic */ long ᲁᲈᲁᛶ;
    public static final /* synthetic */ AtomicLongFieldUpdater ᲇᛲᛲᛳ;
    public static final /* synthetic */ AtomicIntegerFieldUpdater ᲇᛸᛵᛶ;
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;
    public final byte ᛶᛴᛵᲁ;
    public final ᲁᛵᛲᛸ ᲈᛵᲇᛶ;

    static {
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        ᛲᛲᛸᲈ = unsafe.objectFieldOffset(ᛵᲀᛸᲁ.class.getDeclaredField("head$volatile"));
        ᲇᛲᛲᛳ = AtomicLongFieldUpdater.newUpdater(ᛵᲀᛸᲁ.class, "deqIdx$volatile");
        ᲁᲈᲁᛶ = unsafe.objectFieldOffset(ᛵᲀᛸᲁ.class.getDeclaredField("tail$volatile"));
        ᛸᛲᛵᲁ = AtomicLongFieldUpdater.newUpdater(ᛵᲀᛸᲁ.class, "enqIdx$volatile");
        ᲇᛸᛵᛶ = AtomicIntegerFieldUpdater.newUpdater(ᛵᲀᛸᲁ.class, "_availablePermits$volatile");
        ᛴᛱᛲᛵ = unsafe.objectFieldOffset(ᛵᲀᛸᲁ.class.getDeclaredField("_availablePermits$volatile"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ᛵᲀᛸᲁ(int i) {
        this.ᛶᛴᛵᲁ = i;
        if (i <= 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "The number of acquired permits should be in 0.."));
            throw null;
        }
        ᲇᛴᛴᛵ r0 = new ᲇᛴᛴᛵ(0L, null, 2);
        this.head$volatile = r0;
        this.tail$volatile = r0;
        this._availablePermits$volatile = i;
        this.ᲈᛵᲇᛶ = new ᲁᛵᛲᛸ(this, (byte) 6);
    }

    public final boolean ᛶᛴᛵᲁ(ᲁᛳᛵᛶ r17) {
        Object obj;
        Unsafe unsafe;
        ᛵᲀᛸᲁ r1 = this;
        Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        long j = ᲁᲈᲁᛶ;
        ᲇᛴᛴᛵ r9 = (ᲇᛴᛴᛵ) unsafe2.getObjectVolatile(r1, j);
        long andIncrement = ᛸᛲᛵᲁ.getAndIncrement(r1);
        ᲁᛱᛶᛴ r12 = ᲁᛱᛶᛴ.ᛶᛲᲁᲀ;
        long j2 = andIncrement / ((long) ᛲᛷᛴᛱ.ᛴᛱᛲᛵ);
        loop0: while (true) {
            obj = ᛶᛸᛵᛶ.ᲇᲈᛱᛵ(r9, j2, r12);
            if (ᛱᲈᛳᛲ.ᛸᛳᛶᲁ(obj)) {
                break;
            }
            ᛱᲁᲇᛱ r5 = ᛱᲈᛳᛲ.ᲇᲈᛱᛵ(obj);
            while (true) {
                ᛱᲁᲇᛱ r4 = (ᛱᲁᲇᛱ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r1, j);
                if (r4.ᛸᛲᛵᲁ >= r5.ᛸᛲᛵᲁ) {
                    r1 = this;
                    break loop0;
                }
                if (!r5.ᲀᛵᛵᲁ()) {
                    break;
                }
                do {
                    unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    r1 = this;
                    if (unsafe.compareAndSwapObject(r1, ᲁᲈᲁᛶ, r4, r5)) {
                        if (!r4.ᛴᛱᛲᛵ()) {
                            break loop0;
                        }
                        r4.ᲇᛸᛵᛶ();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(r1, j) == r4);
                if (r5.ᛴᛱᛲᛵ()) {
                    r5.ᲇᛸᛵᛶ();
                }
            }
            r1 = this;
        }
        ᲇᛴᛴᛵ r0 = (ᲇᛴᛴᛵ) ᛱᲈᛳᛲ.ᲇᲈᛱᛵ(obj);
        AtomicReferenceArray atomicReferenceArray = r0.ᛲᛲᛸᲈ;
        int i = (int) (andIncrement % ((long) ᛲᛷᛴᛱ.ᛴᛱᛲᛵ));
        while (!atomicReferenceArray.compareAndSet(i, null, r17)) {
            if (atomicReferenceArray.get(i) != null) {
                ᛸᛲᲈᛴ r6 = ᛲᛷᛴᛱ.ᲈᛵᲇᛶ;
                ᛸᛲᲈᛴ r7 = ᛲᛷᛴᛱ.ᲇᛲᛲᛳ;
                while (!atomicReferenceArray.compareAndSet(i, r6, r7)) {
                    if (atomicReferenceArray.get(i) != r6) {
                        return false;
                    }
                }
                ((ᲀᲀᲈᛶ) r17).ᛶᛲᲁᲀ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ, r1.ᲈᛵᲇᛶ);
                return true;
            }
        }
        r17.ᲈᛵᲇᛶ(r0, i);
        return true;
    }

    public final void ᲈᛵᲇᛶ() {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b;
        Object obj;
        boolean z;
        Unsafe unsafe2;
        do {
            int andIncrement = ᲇᛸᛵᛶ.getAndIncrement(this);
            byte b2 = this.ᛶᛴᛵᲁ;
            if (andIncrement >= b2) {
                do {
                    unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    j = ᛴᛱᛲᛵ;
                    intVolatile = unsafe.getIntVolatile(this, j);
                    b = this.ᛶᛴᛵᲁ;
                    if (intVolatile <= b) {
                        break;
                    }
                } while (!unsafe.compareAndSwapInt(this, j, intVolatile, b));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + ((int) b2)).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j2 = ᛲᛲᛸᲈ;
            ᲇᛴᛴᛵ r8 = (ᲇᛴᛴᛵ) unsafe3.getObjectVolatile(this, j2);
            long andIncrement2 = ᲇᛲᛲᛳ.getAndIncrement(this);
            long j3 = andIncrement2 / ((long) ᛲᛷᛴᛱ.ᛴᛱᛲᛵ);
            ᛳᲈᲇᛵ r13 = ᛳᲈᲇᛵ.ᛶᛲᲁᲀ;
            while (true) {
                obj = ᛶᛸᛵᛶ.ᲇᲈᛱᛵ(r8, j3, r13);
                if (ᛱᲈᛳᛲ.ᛸᛳᛶᲁ(obj)) {
                    break;
                }
                ᛱᲁᲇᛱ r5 = ᛱᲈᛳᛲ.ᲇᲈᛱᛵ(obj);
                while (true) {
                    ᛱᲁᲇᛱ r4 = (ᛱᲁᲇᛱ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, j2);
                    if (r4.ᛸᛲᛵᲁ >= r5.ᛸᛲᛵᲁ) {
                        break;
                    }
                    if (r5.ᲀᛵᛵᲁ()) {
                        do {
                            unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                            if (unsafe2.compareAndSwapObject(this, ᛲᛲᛸᲈ, r4, r5)) {
                                if (!r4.ᛴᛱᛲᛵ()) {
                                    break;
                                }
                                r4.ᲇᛸᛵᛶ();
                                break;
                            }
                        } while (unsafe2.getObjectVolatile(this, j2) == r4);
                        if (r5.ᛴᛱᛲᛵ()) {
                            r5.ᲇᛸᛵᛶ();
                        }
                    }
                }
            }
            ᲇᛴᛴᛵ r0 = (ᲇᛴᛴᛵ) ᛱᲈᛳᛲ.ᲇᲈᛱᛵ(obj);
            r0.ᲈᛵᲇᛶ();
            AtomicReferenceArray atomicReferenceArray = r0.ᛲᛲᛸᲈ;
            z = false;
            if (r0.ᛸᛲᛵᲁ <= j3) {
                int i = (int) (andIncrement2 % ((long) ᛲᛷᛴᛱ.ᛴᛱᛲᛵ));
                Object andSet = atomicReferenceArray.getAndSet(i, ᛲᛷᛴᛱ.ᲈᛵᲇᛶ);
                if (andSet == null) {
                    int i2 = ᛲᛷᛴᛱ.ᛶᛴᛵᲁ;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= i2) {
                            ᛸᛲᲈᛴ r6 = ᛲᛷᛴᛱ.ᲈᛵᲇᛶ;
                            ᛸᛲᲈᛴ r7 = ᛲᛷᛴᛱ.ᛸᛲᛵᲁ;
                            do {
                                if (atomicReferenceArray.compareAndSet(i, r6, r7)) {
                                    z = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i) == r6);
                            z = !z;
                            break;
                        }
                        if (atomicReferenceArray.get(i) == ᛲᛷᛴᛱ.ᲇᛲᛲᛳ) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                } else if (andSet != ᛲᛷᛴᛱ.ᲇᛸᛵᛶ) {
                    if (!(andSet instanceof ᲀᲀᲈᛶ)) {
                        ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(andSet, "unexpected: ");
                        return;
                    }
                    ᲀᲀᲈᛶ r9 = (ᲀᲀᲈᛶ) andSet;
                    ᛸᛲᲈᛴ r1 = r9.ᲈᛶᛱᛳ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ);
                    if (r1 != null) {
                        r9.ᛵᲇᛴᲇ(r1);
                        z = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z);
    }
}
