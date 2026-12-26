package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛳᲀᛷ {
    public ᛵᲇᛷᲀ ᛶᛴᛵᲁ;
    public ArrayList ᲈᛵᲇᛶ;

    public static long ᛶᛴᛵᲁ(ᲈᲇᛱᛵ r9, long j) {
        ᛵᲇᛷᲀ r0 = r9.ᛸᛲᛵᲁ;
        ArrayList arrayList = r9.ᛷᲈᛸᲀ;
        if (r0 instanceof ᲈᲀᲇᛲ) {
            return j;
        }
        int size = arrayList.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            ᛸᲈᛵᛷ r6 = (ᛸᲈᛵᛷ) arrayList.get(i);
            if (r6 instanceof ᲈᲇᛱᛵ) {
                ᲈᲇᛱᛵ r7 = (ᲈᲇᛱᛵ) r6;
                if (r7.ᛸᛲᛵᲁ != r0) {
                    jMin = Math.min(jMin, ᛶᛴᛵᲁ(r7, ((long) r7.ᛴᛱᛲᛵ) + j));
                }
            }
        }
        ᲈᲇᛱᛵ r1 = r0.ᛸᛳᛱᛷ;
        ᲈᲇᛱᛵ r2 = r0.ᲁᲈᲁᛶ;
        if (r9 != r1) {
            return jMin;
        }
        long j2 = j - r0.ᲀᛵᛵᲁ();
        return Math.min(Math.min(jMin, ᛶᛴᛵᲁ(r2, j2)), j2 - ((long) r2.ᛴᛱᛲᛵ));
    }

    public static long ᲈᛵᲇᛶ(ᲈᲇᛱᛵ r9, long j) {
        ᛵᲇᛷᲀ r0 = r9.ᛸᛲᛵᲁ;
        ArrayList arrayList = r9.ᛷᲈᛸᲀ;
        if (r0 instanceof ᲈᲀᲇᛲ) {
            return j;
        }
        int size = arrayList.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            ᛸᲈᛵᛷ r6 = (ᛸᲈᛵᛷ) arrayList.get(i);
            if (r6 instanceof ᲈᲇᛱᛵ) {
                ᲈᲇᛱᛵ r7 = (ᲈᲇᛱᛵ) r6;
                if (r7.ᛸᛲᛵᲁ != r0) {
                    jMax = Math.max(jMax, ᲈᛵᲇᛶ(r7, ((long) r7.ᛴᛱᛲᛵ) + j));
                }
            }
        }
        ᲈᲇᛱᛵ r1 = r0.ᲁᲈᲁᛶ;
        ᲈᲇᛱᛵ r2 = r0.ᛸᛳᛱᛷ;
        if (r9 != r1) {
            return jMax;
        }
        long j2 = r0.ᲀᛵᛵᲁ() + j;
        return Math.max(Math.max(jMax, ᲈᛵᲇᛶ(r2, j2)), j2 - ((long) r2.ᛴᛱᛲᛵ));
    }
}
