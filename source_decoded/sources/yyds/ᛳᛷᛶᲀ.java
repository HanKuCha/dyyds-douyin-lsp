package yyds;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᛶᲀ extends ᲈᛱᛱᛶ {
    @Override // yyds.ᲈᛱᛱᛶ
    public final void ᲇᛲᛲᛳ(Object obj, Object obj2) {
        ᛶᛷᲀᲁ r1 = (ᛶᛷᲀᲁ) obj;
        r1.getClass();
        ArrayDeque arrayDeque = ᛶᛷᲀᲁ.ᲈᛵᲇᛶ;
        synchronized (arrayDeque) {
            arrayDeque.offer(r1);
        }
    }
}
