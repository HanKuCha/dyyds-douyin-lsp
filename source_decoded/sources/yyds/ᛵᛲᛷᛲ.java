package yyds;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛲᛷᛲ {
    public static final ᛲᛱᛴ ᛶᛴᛵᲁ;

    static {
        ᛶᛲᲇᛷ r0 = ᛶᛲᲇᛷ.ᲇᛲᛲᛳ;
        ᛲᛱᛴ r1 = r0.ᛶᛴᛵᲁ;
        if (r1 == null) {
            ᛸᲀᲈᛷ r2 = new ᛸᲀᲈᛷ((byte) 28);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ᛶᛲᲇᛷ.ᲈᛵᲇᛶ;
            while (!atomicReferenceFieldUpdater.compareAndSet(r0, null, r2)) {
                if (atomicReferenceFieldUpdater.get(r0) != null) {
                    r1 = ᛶᛲᲇᛷ.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ;
                }
            }
            r1 = r2;
        }
        ᛶᛴᛵᲁ = r1;
    }
}
