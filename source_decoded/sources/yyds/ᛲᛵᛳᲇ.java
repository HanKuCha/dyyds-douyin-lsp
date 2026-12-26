package yyds;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛵᛳᲇ implements ᲁᛳᛷᛲ {
    public final AtomicReference ᛶᛴᛵᲁ;

    public ᛲᛵᛳᲇ(ᛵᛴᛲᛷ r2) {
        this.ᛶᛴᛵᲁ = new AtomicReference(r2);
    }

    @Override // yyds.ᲁᛳᛷᛲ
    public final Iterator iterator() {
        ᲁᛳᛷᛲ r1 = (ᲁᛳᛷᛲ) this.ᛶᛴᛵᲁ.getAndSet(null);
        if (r1 != null) {
            return r1.iterator();
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This sequence can be consumed only once.");
        return null;
    }
}
