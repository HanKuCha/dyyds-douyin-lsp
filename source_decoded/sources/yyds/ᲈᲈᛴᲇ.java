package yyds;

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᛴᲇ {
    public static final /* synthetic */ long ᛲᛲᛸᲈ;
    public static final /* synthetic */ long ᛴᛱᛲᛵ;
    public static final ᛸᛲᲈᛴ ᲇᛸᛵᛶ;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int ᛶᛴᛵᲁ;
    public final /* synthetic */ AtomicReferenceArray ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final boolean ᲈᛵᲇᛶ;

    static {
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        ᛴᛱᛲᛵ = unsafe.objectFieldOffset(ᲈᲈᛴᲇ.class.getDeclaredField("_next$volatile"));
        ᛲᛲᛸᲈ = unsafe.objectFieldOffset(ᲈᲈᛴᲇ.class.getDeclaredField("_state$volatile"));
        ᲇᛸᛵᛶ = new ᛸᛲᲈᛴ("REMOVE_FROZEN", (byte) 1);
    }

    public ᲈᲈᛴᲇ(int i, boolean z) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = z;
        int i2 = i - 1;
        this.ᲇᛲᛲᛳ = i2;
        this.ᛸᛲᛵᲁ = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
        throw null;
    }

    public final int ᛶᛴᛵᲁ(Runnable runnable) {
        ᲈᲈᛴᲇ r1 = this;
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛲᛲᛸᲈ;
            long longVolatile = unsafe.getLongVolatile(r1, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                return (longVolatile & 2305843009213693952L) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = r1.ᲇᛲᛲᛳ;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = r1.ᲈᛵᲇᛶ;
            AtomicReferenceArray atomicReferenceArray = r1.ᛸᛲᛵᲁ;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                if (unsafe.compareAndSwapLong(r1, ᛲᛲᛸᲈ, longVolatile, ((-1152921503533105153L) & longVolatile) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i3 & i2, runnable);
                    ᲈᲈᛴᲇ r0 = this;
                    while ((ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(r0, j) & 1152921504606846976L) != 0) {
                        r0 = r0.ᲇᛲᛲᛳ();
                        AtomicReferenceArray atomicReferenceArray2 = r0.ᛸᛲᛵᲁ;
                        int i4 = r0.ᲇᛲᛲᛳ & i2;
                        Object obj = atomicReferenceArray2.get(i4);
                        if ((obj instanceof ᛸᛵᲁᛸ) && ((ᛸᛵᲁᛸ) obj).ᛶᛴᛵᲁ == i2) {
                            atomicReferenceArray2.set(i4, runnable);
                        } else {
                            r0 = null;
                        }
                        if (r0 == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                r1 = this;
            } else {
                int i5 = r1.ᛶᛴᛵᲁ;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final Object ᛸᛲᛵᲁ() {
        ᲈᲈᛴᲇ r1 = this;
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛲᛲᛸᲈ;
            long longVolatile = unsafe.getLongVolatile(r1, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                return ᲇᛸᛵᛶ;
            }
            int i = (int) (longVolatile & 1073741823);
            int i2 = r1.ᲇᛲᛲᛳ;
            int i3 = ((int) ((1152921503533105152L & longVolatile) >> 30)) & i2;
            int i4 = i2 & i;
            if (i3 != i4) {
                AtomicReferenceArray atomicReferenceArray = r1.ᛸᛲᛵᲁ;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = r1.ᲈᛵᲇᛶ;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof ᛸᛵᲁᛸ)) {
                    long j2 = (i + 1) & 1073741823;
                    if (unsafe.compareAndSwapLong(r1, j, longVolatile, (longVolatile & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    r1 = this;
                    if (z) {
                        while (true) {
                            Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                            long j3 = ᛲᛲᛸᲈ;
                            long longVolatile2 = unsafe2.getLongVolatile(r1, j3);
                            int i5 = (int) (longVolatile2 & 1073741823);
                            if ((longVolatile2 & 1152921504606846976L) != 0) {
                                r1 = r1.ᲇᛲᛲᛳ();
                            } else {
                                if (unsafe2.compareAndSwapLong(r1, j3, longVolatile2, (longVolatile2 & (-1073741824)) | j2)) {
                                    r1.ᛸᛲᛵᲁ.set(i5 & r1.ᲇᛲᛲᛳ, null);
                                    r1 = null;
                                } else {
                                    continue;
                                }
                            }
                            if (r1 == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }

    public final ᲈᲈᛴᲇ ᲇᛲᛲᛳ() {
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Unsafe unsafe2;
        do {
            unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            j = ᛲᛲᛸᲈ;
            longVolatile = unsafe.getLongVolatile(this, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                j2 = longVolatile;
                break;
            }
            j2 = 1152921504606846976L | longVolatile;
        } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        while (true) {
            Unsafe unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j3 = ᛴᛱᛲᛵ;
            ᲈᲈᛴᲇ r0 = (ᲈᲈᛴᲇ) unsafe3.getObjectVolatile(this, j3);
            if (r0 == null) {
                ᲈᲈᛴᲇ r5 = new ᲈᲈᛴᲇ(this.ᛶᛴᛵᲁ << 1, this.ᲈᛵᲇᛶ);
                int i = (int) (1073741823 & j2);
                int i2 = (int) ((1152921503533105152L & j2) >> 30);
                while (true) {
                    int i3 = this.ᲇᛲᛲᛳ;
                    int i4 = i & i3;
                    if (i4 == (i3 & i2)) {
                        break;
                    }
                    Object obj = this.ᛸᛲᛵᲁ.get(i4);
                    if (obj == null) {
                        obj = new ᛸᛵᲁᛸ(i);
                    }
                    r5.ᛸᛲᛵᲁ.set(r5.ᲇᛲᛲᛳ & i, obj);
                    i++;
                }
                ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.putLongVolatile(r5, ᛲᛲᛸᲈ, j2 & (-1152921504606846977L));
                do {
                    unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    if (unsafe2.compareAndSwapObject(this, ᛴᛱᛲᛵ, (Object) null, r5)) {
                        break;
                    }
                } while (unsafe2.getObjectVolatile(this, j3) == null);
            } else {
                return r0;
            }
        }
    }

    public final boolean ᲈᛵᲇᛶ() {
        while (true) {
            long longVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(this, ᛲᛲᛸᲈ);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            ᲈᲈᛴᲇ r4 = this;
            if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.compareAndSwapLong(r4, ᛲᛲᛸᲈ, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = r4;
        }
    }
}
