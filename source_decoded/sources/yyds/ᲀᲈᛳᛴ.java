package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᛳᛴ implements ᲁᛱᲈᛷ {
    public final ᛲᛱᛴᛶ ᛶᛴᛵᲁ;
    public boolean ᲈᛵᲇᛶ;

    public ᲀᲈᛳᛴ(ᛲᛱᛴᛶ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // yyds.ᲁᛱᲈᛷ
    public final ᛸᛳᛸᛷ ᛴᛱᛲᛵ(ᛱ r9, List list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size; i++) {
            ᛳᛱ r5 = ((ᛲᲈᲀᲇ) list.get(i)).ᲇᛸᛵᛶ(j);
            iMax = Math.max(iMax, r5.ᛴᛱᛲᛵ);
            iMax2 = Math.max(iMax2, r5.ᛲᛲᛸᲈ);
            arrayList.add(r5);
        }
        boolean z = r9.ᲁᛱᲇᛳ();
        ᛲᛱᛴᛶ r2 = this.ᛶᛴᛵᲁ;
        if (z) {
            this.ᲈᛵᲇᛶ = true;
            r2.ᛶᛴᛵᲁ.setValue(new ᛸᲇᛵᛶ((((long) iMax) << 32) | (((long) iMax2) & 4294967295L)));
        } else if (!this.ᲈᛵᲇᛶ) {
            r2.ᛶᛴᛵᲁ.setValue(new ᛸᲇᛵᛶ((((long) iMax) << 32) | (((long) iMax2) & 4294967295L)));
        }
        return r9.ᲀᛱᛶ(iMax, iMax2, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᛸᛳᛲᛸ(arrayList, (byte) 1));
    }
}
