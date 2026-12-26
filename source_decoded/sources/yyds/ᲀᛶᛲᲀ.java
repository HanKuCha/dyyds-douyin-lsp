package yyds;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲀᛶᛲᲀ extends ᛲᛲᛷᛲ {
    public final ᲁᲇᛷᛱ ᛲᛲᛸᲈ;
    public transient ᛲᛲᛷ ᲁᲈᲁᛶ;

    public ᲀᛶᛲᲀ(ᛲᛲᛷ r2) {
        this(r2, r2 != null ? r2.ᛶᛴᛵᲁ() : null);
    }

    @Override // yyds.ᛲᛲᛷ
    public ᲁᲇᛷᛱ ᛶᛴᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final void ᲇᲈᛱᛵ() {
        Unsafe unsafe;
        long j;
        ᛲᛲᛷ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null && r0 != this) {
            ((ᛴᛶᛲᛳ) ᛶᛴᛵᲁ().ᛳᲈᲁᛲ(ᛱᲇᛵ.ᲁᲈᲁᛶ)).getClass();
            ᛴᛷᛴᛸ r1 = (ᛴᛷᛴᛸ) r0;
            do {
                unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                j = ᛴᛷᛴᛸ.ᛶᛲᲁᲀ;
            } while (unsafe.getObjectVolatile(r1, j) == ᛴᛸᛳᛶ.ᲇᛲᛲᛳ);
            Object objectVolatile = unsafe.getObjectVolatile(r1, j);
            ᛶᛴᛲᛵ r2 = objectVolatile instanceof ᛶᛴᛲᛵ ? (ᛶᛴᛲᛵ) objectVolatile : null;
            if (r2 != null) {
                r2.ᲇᲈᛱᛵ();
            }
        }
        this.ᲁᲈᲁᛶ = ᲇᲀᛵᛱ.ᛲᛲᛸᲈ;
    }

    public ᲀᛶᛲᲀ(ᛲᛲᛷ r1, ᲁᲇᛷᛱ r2) {
        super(r1);
        this.ᛲᛲᛸᲈ = r2;
    }
}
