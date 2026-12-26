package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛷᲇ extends ᲈᲈᛵᛴ {
    public static final ᛶᛷᲇ ᲇᛲᛲᛳ = new ᛶᛷᲇ(0, 2, 1);

    @Override // yyds.ᲈᲈᛵᛴ
    public final void ᛶᛴᛵᲁ(ᲇᛱᲀᲇ r2, ᛸᛴᛶᲀ r3, ᛱᛵᲇᛱ r4, ᲈᲁᛴᛳ r5, ᛱᛷᛵᛱ r6) {
        int i = ((ᲀᛸᲇ) r2.ᛸᛲᛵᲁ(0)).ᛶᛴᛵᲁ;
        List list = (List) r2.ᛸᛲᛵᲁ(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            int i3 = i + i2;
            r3.ᛶᛴᛵᲁ(i3, obj);
            r3.ᛴᛱᛲᛵ(i3, obj);
        }
    }
}
