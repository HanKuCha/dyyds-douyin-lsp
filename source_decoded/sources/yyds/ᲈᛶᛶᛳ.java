package yyds;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛶᛶᛳ extends ᛵᲀᛸᲁ {
    public static final /* synthetic */ AtomicReferenceFieldUpdater ᛸᛳᛱᛷ = AtomicReferenceFieldUpdater.newUpdater(ᲈᛶᛶᛳ.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long ᲀᛵᛵᲁ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᲈᛶᛶᛳ.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public ᲈᛶᛶᛳ() {
        super(1);
        this.owner$volatile = ᛴᛸᛳᛶ.ᛸᛲᛵᲁ;
    }

    public final String toString() {
        return "Mutex@" + ᛳᛲᛵᲁ.ᛷᲈᛸᲀ(this) + "[isLocked=" + ᲇᛲᛲᛳ() + ",owner=" + ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᲀᛵᛵᲁ) + ']';
    }

    public final Object ᛸᛲᛵᲁ(ᲀᛶᛲᲀ r12) {
        ᲈᛶᛶᛳ r6;
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛵᲀᛸᲁ.ᛴᛱᛲᛵ;
            int intVolatile = unsafe.getIntVolatile(this, j);
            byte b = this.ᛶᛴᛵᲁ;
            if (intVolatile > b) {
                while (true) {
                    Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    long j2 = ᛵᲀᛸᲁ.ᛴᛱᛲᛵ;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    byte b2 = this.ᛶᛴᛵᲁ;
                    r6 = this;
                    if (intVolatile2 <= b2 || unsafe2.compareAndSwapInt(r6, j2, intVolatile2, b2)) {
                        break;
                    }
                    this = r6;
                }
            } else {
                r6 = this;
                ᛲᛱᛴᲀ r7 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                if (intVolatile <= 0) {
                    ᛶᛴᛲᛵ r13 = ᛳᛱᛶᛸ.ᲇᲈᛱᛵ(ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r12));
                    try {
                        ᛷᲀᛸᛳ r0 = new ᛷᲀᛸᛳ(r6, r13);
                        while (true) {
                            int andDecrement = ᛵᲀᛸᲁ.ᲇᛸᛵᛶ.getAndDecrement(r6);
                            if (andDecrement <= b) {
                                if (andDecrement > 0) {
                                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ᛸᛳᛱᛷ;
                                    ᲈᛶᛶᛳ r2 = r0.ᛲᛲᛸᲈ;
                                    atomicReferenceFieldUpdater.set(r2, null);
                                    ᛶᛴᛲᛵ r11 = r0.ᛴᛱᛲᛵ;
                                    r11.ᲇᛵᲀᛷ(r7, r11.ᲁᲈᲁᛶ, new ᲁᛵᛲᛸ(new ᛸᛲᲁᲀ(r2, r0), (byte) 2));
                                    break;
                                }
                                if (r6.ᛶᛴᛵᲁ(r0)) {
                                    break;
                                }
                            }
                        }
                        Object obj = r13.ᲁᛵᲀᛵ();
                        ᛱᲇᛶ r14 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                        if (obj != r14) {
                            obj = r7;
                        }
                        return obj == r14 ? obj : r7;
                    } catch (Throwable th) {
                        r13.ᛱᛸᛷᛸ();
                        throw th;
                    }
                }
                if (unsafe.compareAndSwapInt(r6, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(r6, ᲀᛵᛵᲁ, (Object) null);
                    return r7;
                }
            }
            this = r6;
        }
    }

    public final boolean ᲇᛲᛲᛳ() {
        return Math.max(ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(this, ᛵᲀᛸᲁ.ᛴᛱᛲᛵ), 0) == 0;
    }

    public final void ᲇᛸᛵᛶ(Object obj) {
        while (this.ᲇᛲᛲᛳ()) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᲀᛵᛵᲁ;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            ᛸᛲᲈᛴ r8 = ᛴᛸᛳᛶ.ᛸᛲᛵᲁ;
            if (objectVolatile != r8) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    ᲈᛶᛶᛳ r4 = this;
                    if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.compareAndSwapObject(r4, ᲀᛵᛵᲁ, objectVolatile, r8)) {
                        r4.ᲈᛵᲇᛶ();
                        return;
                    } else {
                        if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r4, j) != objectVolatile) {
                            this = r4;
                            break;
                        }
                        this = r4;
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This mutex is not locked");
    }
}
