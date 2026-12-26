package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᲀᛱ implements ᲁᛱᲈᛷ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public static final ᛴᲀᲀᛱ ᲈᛵᲇᛶ = new ᛴᲀᲀᛱ(0);
    public static final ᛴᲀᲀᛱ ᲇᛲᛲᛳ = new ᛴᲀᲀᛱ(1);
    public static final ᛴᲀᲀᛱ ᛸᛲᛵᲁ = new ᛴᲀᲀᛱ(2);
    public static final ᲀᛴᲀᲀ ᲇᛸᛵᛶ = new ᲀᛴᲀᲀ((byte) 19);
    public static final ᛴᲀᲀᛱ ᛴᛱᛲᛵ = new ᛴᲀᲀᛱ(3);

    public /* synthetic */ ᛴᲀᲀᛱ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // yyds.ᲁᛱᲈᛷ
    public final ᛸᛳᛸᛷ ᛴᛱᛲᛵ(ᛱ r9, List list, long j) {
        byte b = this.ᛶᛴᛵᲁ;
        ᛶᲇᛵᲈ r1 = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i = 0; i < size; i++) {
                    ᛳᛱ r6 = ((ᛲᲈᲀᲇ) list.get(i)).ᲇᛸᛵᛶ(j);
                    iMax = Math.max(iMax, r6.ᛴᛱᛲᛵ);
                    iMax2 = Math.max(iMax2, r6.ᛲᛲᛸᲈ);
                    arrayList.add(r6);
                }
                if (list.isEmpty()) {
                    iMax = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j);
                    iMax2 = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j);
                }
                return r9.ᲀᛱᛶ(iMax, iMax2, r1, new ᛸᛳᛲᛸ(arrayList, (byte) 0));
            case 1:
                return r9.ᲀᛱᛶ(ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j), ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j), r1, new ᛱᲇᲇᲀ((byte) 9));
            case 2:
                return r9.ᲀᛱᛶ(ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j), ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j), r1, ᲇᛸᛵᛶ);
            default:
                return r9.ᲀᛱᛶ(ᛴᲁᛸᛵ.ᲇᛸᛵᛶ(j) ? ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j) : 0, ᛴᲁᛸᛵ.ᛸᛲᛵᲁ(j) ? ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j) : 0, r1, new ᛳᛵᲀᛸ((byte) 4));
        }
    }
}
