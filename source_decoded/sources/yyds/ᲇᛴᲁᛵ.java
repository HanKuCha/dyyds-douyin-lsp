package yyds;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛴᲁᛵ extends ᲈᛸᲇᛴ {
    public final AtomicReference ᛶᛴᛵᲁ = new AtomicReference(null);

    @Override // yyds.ᲈᛸᲇᛴ
    public final boolean ᛶᛴᛵᲁ(ᲈᲇᛱᲀ r1) {
        AtomicReference atomicReference = this.ᛶᛴᛵᲁ;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(ᲀᛷᛷᛱ.ᛶᛴᛵᲁ);
        return true;
    }

    @Override // yyds.ᲈᛸᲇᛴ
    public final ᛲᛲᛷ[] ᲈᛵᲇᛶ(ᲈᲇᛱᲀ r1) {
        this.ᛶᛴᛵᲁ.set(null);
        return ᛶᛱᛱᛸ.ᛶᛴᛵᲁ;
    }
}
