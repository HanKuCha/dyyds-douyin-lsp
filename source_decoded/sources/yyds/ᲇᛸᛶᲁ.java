package yyds;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛸᛶᲁ extends ᲈᛶᛱᲁ {
    public final ᛶᛴᛲᛵ ᲀᛵᛵᲁ;

    public ᲇᛸᛶᲁ(ᛶᛴᛲᛵ r1) {
        this.ᲀᛵᛵᲁ = r1;
    }

    @Override // yyds.ᲈᛶᛱᲁ
    public final void ᛶᛲᲁᲀ(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        ᛱᲈᲀᲈ r15 = this.ᛸᛳᛱᛷ;
        if (r15 == null) {
            r15 = null;
        }
        ᛶᛴᛲᛵ r14 = this.ᲀᛵᛵᲁ;
        Throwable th2 = r14.ᛸᛳᛶᲁ(r15);
        if (r14.ᛲᲀᛳᛶ()) {
            ᛴᛷᛴᛸ r1 = (ᛴᛷᛴᛸ) r14.ᛸᛳᛱᛷ;
            long j = ᛴᛷᛴᛸ.ᛶᛲᲁᲀ;
            loop0: while (true) {
                Object objectVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r1, j);
                ᛸᛲᲈᛴ r4 = ᛴᛸᛳᛶ.ᲇᛲᛲᛳ;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(objectVolatile, r4)) {
                    do {
                        unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        if (unsafe.compareAndSwapObject(r1, ᛴᛷᛴᛸ.ᛶᛲᲁᲀ, r4, th2)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(r1, j) == r4);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        if (unsafe2.compareAndSwapObject(r1, ᛴᛷᛴᛸ.ᛶᛲᲁᲀ, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(r1, j) == objectVolatile);
                }
            }
        }
        r14.ᛲᛴᲁᛷ(th2);
        if (r14.ᛲᲀᛳᛶ()) {
            return;
        }
        r14.ᲇᲈᛱᛵ();
    }

    @Override // yyds.ᲈᛶᛱᲁ
    public final boolean ᲁᲈᛳᛸ() {
        return true;
    }
}
