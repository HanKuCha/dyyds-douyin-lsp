package yyds;

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲀᛴᲀ extends ᛱᲁᲇᛱ {
    public final ᲁᲁᛴ ᛲᛲᛸᲈ;
    public final /* synthetic */ AtomicReferenceArray ᲁᲈᲁᛶ;

    public ᛲᲀᛴᲀ(long j, ᛲᲀᛴᲀ r3, ᲁᲁᛴ r4, int i) {
        super(j, r3, i);
        this.ᛲᛲᛸᲈ = r4;
        this.ᲁᲈᲁᛶ = new AtomicReferenceArray(ᲁᛶᛸᛶ.ᲈᛵᲇᛶ << 1);
    }

    @Override // yyds.ᛱᲁᲇᛱ
    public final int ᛲᛲᛸᲈ() {
        return ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
    }

    public final void ᛲᛴᲁᛷ(int i, ᛸᛲᲈᛴ r2) {
        this.ᲁᲈᲁᛶ.set((i << 1) + 1, r2);
    }

    public final void ᛶᛲᲁᲀ(int i, boolean z) {
        Unsafe unsafe;
        long longVolatile;
        Unsafe unsafe2;
        long longVolatile2;
        if (z) {
            long j = (this.ᛸᛲᛵᲁ * ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ)) + ((long) i);
            long j2 = ᲁᲁᛴ.ᲇᲈᛱᛵ;
            ᲁᲁᛴ r6 = this.ᛲᛲᛸᲈ;
            if (!r6.ᲈᛴᛱᲇ()) {
                while (r6.ᲀᛵᛵᲁ() <= j) {
                }
                int i2 = ᲁᛶᛸᛶ.ᲇᛲᛲᛳ;
                for (int i3 = 0; i3 < i2; i3++) {
                    long j3 = r6.ᲀᛵᛵᲁ();
                    if (j3 != (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(r6, j2) & 4611686018427387903L) || j3 != r6.ᲀᛵᛵᲁ()) {
                    }
                }
                do {
                    unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    longVolatile = unsafe.getLongVolatile(r6, j2);
                } while (!unsafe.compareAndSwapLong(r6, ᲁᲁᛴ.ᲇᲈᛱᛵ, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L)));
                while (true) {
                    long j4 = r6.ᲀᛵᛵᲁ();
                    Unsafe unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    long longVolatile3 = unsafe3.getLongVolatile(r6, j2);
                    long j5 = longVolatile3 & 4611686018427387903L;
                    boolean z2 = (longVolatile3 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == r6.ᲀᛵᛵᲁ()) {
                        break;
                    } else if (!z2) {
                        unsafe3.compareAndSwapLong(r6, ᲁᲁᛴ.ᲇᲈᛱᛵ, longVolatile3, 4611686018427387904L + j5);
                    }
                }
                do {
                    unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    longVolatile2 = unsafe2.getLongVolatile(r6, j2);
                } while (!unsafe2.compareAndSwapLong(r6, ᲁᲁᛴ.ᲇᲈᛱᛵ, longVolatile2, longVolatile2 & 4611686018427387903L));
            }
        }
        ᛸᛳᛱᛷ();
    }

    public final boolean ᛷᲈᛸᲀ(Object obj, int i, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i << 1) + 1;
        do {
            atomicReferenceArray = this.ᲁᲈᲁᛶ;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final void ᲁᛱᲇᛳ(int i, Object obj) {
        this.ᲁᲈᲁᛶ.set(i << 1, obj);
    }

    public final Object ᲁᲈᛳᛸ(int i) {
        return this.ᲁᲈᲁᛶ.get((i << 1) + 1);
    }

    @Override // yyds.ᛱᲁᲇᛱ
    public final void ᲁᲈᲁᛶ(int i, ᲁᲇᛷᛱ r6) {
        ᲁᲁᛴ r2;
        int i2 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.ᲁᲈᲁᛶ.get(i << 1);
        while (true) {
            Object obj = ᲁᲈᛳᛸ(i);
            boolean z2 = obj instanceof ᲁᛳᛵᛶ;
            r2 = this.ᛲᛲᛸᲈ;
            if (z2 || (obj instanceof ᛴᛱᛱᲀ)) {
                if (ᛷᲈᛸᲀ(obj, i, z ? ᲁᛶᛸᛶ.ᲀᛵᛵᲁ : ᲁᛶᛸᛶ.ᛷᲈᛸᲀ)) {
                    ᲁᛱᲇᛳ(i, null);
                    ᛶᛲᲁᲀ(i, !z);
                    if (z) {
                        r2.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (obj == ᲁᛶᛸᛶ.ᲀᛵᛵᲁ || obj == ᲁᛶᛸᛶ.ᛷᲈᛸᲀ) {
                    break;
                }
                if (obj != ᲁᛶᛸᛶ.ᛲᛲᛸᲈ && obj != ᲁᛶᛸᛶ.ᛴᛱᛲᛵ) {
                    if (obj == ᲁᛶᛸᛶ.ᛸᛳᛱᛷ || obj == ᲁᛶᛸᛶ.ᛸᛲᛵᲁ || obj == ᲁᛶᛸᛶ.ᲁᲈᛳᛸ) {
                        return;
                    }
                    ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(obj, "unexpected state: ");
                    return;
                }
            }
        }
        ᲁᛱᲇᛳ(i, null);
        if (z) {
            r2.getClass();
        }
    }
}
