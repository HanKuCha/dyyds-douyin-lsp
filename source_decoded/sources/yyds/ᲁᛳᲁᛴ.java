package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛳᲁᛴ extends ᲀᛱᲈᛴ {
    public static final ᲁᛳᲁᛴ ᲈᛵᲇᛶ = new ᲁᛳᲁᛴ(0);
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public /* synthetic */ ᲁᛳᲁᛴ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // yyds.ᲁᛱᲈᛷ
    public final ᛸᛳᛸᛷ ᛴᛱᛲᛵ(ᛱ r8, List list, long j) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int size = list.size();
                ᛶᲇᛵᲈ r0 = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
                if (size == 0) {
                    return r8.ᲀᛱᛶ(ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j), ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j), r0, ᛵᛵᲁᲁ.ᛸᛳᛱᛷ);
                }
                if (size == 1) {
                    ᛳᛱ r7 = ((ᛲᲈᲀᲇ) list.get(0)).ᲇᛸᛵᛶ(j);
                    return r8.ᲀᛱᛶ(ᛴᛸᛶᛶ.ᛴᛱᛲᛵ(r7.ᛴᛱᛲᛵ, j), ᛴᛸᛶᛶ.ᲇᛸᛵᛶ(r7.ᛲᛲᛸᲈ, j), r0, new ᛷᛲᲁᛳ(r7, (byte) 4));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i = 0; i < size2; i++) {
                    ᛳᛱ r5 = ((ᛲᲈᲀᲇ) list.get(i)).ᲇᛸᛵᛶ(j);
                    iMax = Math.max(r5.ᛴᛱᛲᛵ, iMax);
                    iMax2 = Math.max(r5.ᛲᛲᛸᲈ, iMax2);
                    arrayList.add(r5);
                }
                return r8.ᲀᛱᛶ(ᛴᛸᛶᛶ.ᛴᛱᛲᛵ(iMax, j), ᛴᛸᛶᛶ.ᲇᛸᛵᛶ(iMax2, j), r0, new ᛸᛳᛲᛸ(arrayList, (byte) 2));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
