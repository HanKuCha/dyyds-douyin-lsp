package yyds;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᛳᛶ {
    public static final /* synthetic */ long ᛲᛲᛸᲈ;
    public static final /* synthetic */ long ᛴᛱᛲᛵ;
    public static final /* synthetic */ long ᛸᛲᛵᲁ;
    public static final /* synthetic */ AtomicIntegerFieldUpdater ᲇᛲᛲᛳ;
    public static final /* synthetic */ long ᲇᛸᛵᛶ;
    public static final /* synthetic */ AtomicIntegerFieldUpdater ᲈᛵᲇᛶ;
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;
    public final AtomicReferenceArray ᛶᛴᛵᲁ = new AtomicReferenceArray(128);

    static {
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        ᛴᛱᛲᛵ = unsafe.objectFieldOffset(ᲈᛳᛳᛶ.class.getDeclaredField("lastScheduledTask$volatile"));
        ᲈᛵᲇᛶ = AtomicIntegerFieldUpdater.newUpdater(ᲈᛳᛳᛶ.class, "producerIndex$volatile");
        ᛲᛲᛸᲈ = unsafe.objectFieldOffset(ᲈᛳᛳᛶ.class.getDeclaredField("producerIndex$volatile"));
        ᲇᛸᛵᛶ = unsafe.objectFieldOffset(ᲈᛳᛳᛶ.class.getDeclaredField("consumerIndex$volatile"));
        ᲇᛲᛲᛳ = AtomicIntegerFieldUpdater.newUpdater(ᲈᛳᛳᛶ.class, "blockingTasksInBuffer$volatile");
        ᛸᛲᛵᲁ = unsafe.objectFieldOffset(ᲈᛳᛳᛶ.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final ᛸᲀᛳᛲ ᛶᛴᛵᲁ(ᛸᲀᛳᛲ r5) {
        if (ᲈᛵᲇᛶ() == 127) {
            return r5;
        }
        if (r5.ᛲᛲᛸᲈ) {
            ᲇᛲᛲᛳ.incrementAndGet(this);
        }
        int intVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(this, ᛲᛲᛸᲈ) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.ᛶᛴᛵᲁ;
            if (atomicReferenceArray.get(intVolatile) == null) {
                atomicReferenceArray.lazySet(intVolatile, r5);
                ᲈᛵᲇᛶ.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final ᛸᲀᛳᛲ ᛸᛲᛵᲁ(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.ᛶᛴᛵᲁ;
        ᛸᲀᛳᛲ r1 = (ᛸᲀᛳᛲ) atomicReferenceArray.get(i2);
        if (r1 != null && r1.ᛲᛲᛸᲈ == z) {
            while (!atomicReferenceArray.compareAndSet(i2, r1, null)) {
                if (atomicReferenceArray.get(i2) != r1) {
                }
            }
            if (z) {
                ᲇᛲᛲᛳ.decrementAndGet(this);
            }
            return r1;
        }
        return null;
    }

    public final ᛸᲀᛳᛲ ᲇᛲᛲᛳ() {
        ᛸᲀᛳᛲ r8;
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᲇᛸᛵᛶ;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, ᛲᛲᛸᲈ) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            ᲈᛳᛳᛶ r1 = this;
            if (unsafe.compareAndSwapInt(r1, j, intVolatile, intVolatile + 1) && (r8 = (ᛸᲀᛳᛲ) r1.ᛶᛴᛵᲁ.getAndSet(i, null)) != null) {
                if (r8.ᛲᛲᛸᲈ) {
                    ᲇᛲᛲᛳ.decrementAndGet(r1);
                }
                return r8;
            }
            this = r1;
        }
    }

    public final int ᲈᛵᲇᛶ() {
        return ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(this, ᛲᛲᛸᲈ) - ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(this, ᲇᛸᛵᛶ);
    }
}
