package yyds;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᲁᛱᛸ implements Comparator {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛸᲁᛱᛸ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj3 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                for (ᲀᛸᲁᛱ r3 : (ᲀᛸᲁᛱ[]) obj3) {
                    int i = ᛱᛵᲀᛸ.ᲁᲈᛳᛸ((Comparable) r3.ᲁᲈᲁᛶ(obj), (Comparable) r3.ᲁᲈᲁᛶ(obj2));
                    if (i != 0) {
                        return i;
                    }
                }
                return 0;
            default:
                return ((Number) ((ᛶᲀᲇᲁ) obj3).ᛴᛱᛲᛵ(obj, obj2)).intValue();
        }
    }
}
