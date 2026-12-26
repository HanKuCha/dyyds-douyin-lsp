package yyds;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᛸᛳ implements ᛲᲇᛶᛲ {
    public static final ᛸᲈᛴᛸ ᲈᛵᲇᛶ = ᛸᲈᛴᛸ.ᛶᛴᛵᲁ(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");
    public final ᛶᲀᛸᛱ ᛶᛴᛵᲁ;

    public ᛱᲈᛸᛳ(ᛶᲀᛸᛱ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final ᲀᛱᛸᛷ ᛶᛴᛵᲁ(Object obj, int i, int i2, ᛲᛷᛴᛶ r5) {
        ᲀᲈᛷᲇ r2 = (ᲀᲈᛷᲇ) obj;
        ᛳᛷᛶᲀ r1 = (ᛳᛷᛶᲀ) this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ;
        ᛶᛷᲀᲁ r3 = ᛶᛷᲀᲁ.ᛶᛴᛵᲁ(r2);
        Object obj2 = r1.ᛶᛴᛵᲁ(r3);
        ArrayDeque arrayDeque = ᛶᛷᲀᲁ.ᲈᛵᲇᛶ;
        synchronized (arrayDeque) {
            arrayDeque.offer(r3);
        }
        ᲀᲈᛷᲇ r4 = (ᲀᲈᛷᲇ) obj2;
        if (r4 == null) {
            r1.ᛸᛲᛵᲁ(ᛶᛷᲀᲁ.ᛶᛴᛵᲁ(r2), r2);
        } else {
            r2 = r4;
        }
        return new ᲀᛱᛸᛷ(r2, new ᛸᲁᲈᲈ(r2, ((Integer) r5.ᲇᛲᛲᛳ(ᲈᛵᲇᛶ)).intValue()));
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final boolean ᲈᛵᲇᛶ(Object obj) {
        return true;
    }
}
