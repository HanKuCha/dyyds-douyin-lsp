package yyds;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᛵᛳᲁ {
    public static final /* synthetic */ long ᛶᛴᛵᲁ;
    public static final /* synthetic */ int ᲇᛲᛲᛳ = 0;
    public static final /* synthetic */ long ᲈᛵᲇᛶ;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        ᛶᛴᛵᲁ = unsafe.objectFieldOffset(ᲁᛵᛳᲁ.class.getDeclaredField("_next$volatile"));
        ᲈᛵᲇᛶ = unsafe.objectFieldOffset(ᲁᛵᛳᲁ.class.getDeclaredField("_prev$volatile"));
    }

    public ᲁᛵᛳᲁ(ᛱᲁᲇᛱ r1) {
        this._prev$volatile = r1;
    }

    public abstract boolean ᛸᛲᛵᲁ();

    public final ᲁᛵᛳᲁ ᲇᛲᛲᛳ() {
        Object objectVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᛶᛴᛵᲁ);
        if (objectVolatile == ᛶᛸᛵᛶ.ᛶᛴᛵᲁ) {
            return null;
        }
        return (ᲁᛵᛳᲁ) objectVolatile;
    }

    public final void ᲇᛸᛵᛶ() {
        ᲁᛵᛳᲁ r5;
        Unsafe unsafe;
        if (ᲇᛲᛲᛳ() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᲈᛵᲇᛶ;
            ᲁᛵᛳᲁ r0 = (ᲁᛵᛳᲁ) unsafe2.getObjectVolatile(this, j);
            while (r0 != null && r0.ᛸᛲᛵᲁ()) {
                r0 = (ᲁᛵᛳᲁ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r0, j);
            }
            ᲁᛵᛳᲁ r3 = ᲇᛲᛲᛳ();
            do {
                r5 = r3;
                if (!r5.ᛸᛲᛵᲁ()) {
                    break;
                } else {
                    r3 = r5.ᲇᛲᛲᛳ();
                }
            } while (r3 != null);
            while (true) {
                Object objectVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r5, j);
                ᲁᛵᛳᲁ r9 = ((ᲁᛵᛳᲁ) objectVolatile) == null ? null : r0;
                while (true) {
                    unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    if (unsafe.compareAndSwapObject(r5, ᲈᛵᲇᛶ, objectVolatile, r9)) {
                        break;
                    } else if (unsafe.getObjectVolatile(r5, j) != objectVolatile) {
                    }
                }
            }
            if (r0 != null) {
                unsafe.putObjectVolatile(r0, ᛶᛴᛵᲁ, r5);
            }
            if (!r5.ᛸᛲᛵᲁ() || r5.ᲇᛲᛲᛳ() == null) {
                if (r0 == null || !r0.ᛸᛲᛵᲁ()) {
                    return;
                }
            }
        }
    }

    public final void ᲈᛵᲇᛶ() {
        ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.putObjectVolatile(this, ᲈᛵᲇᛶ, (Object) null);
    }
}
