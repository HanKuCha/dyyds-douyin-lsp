package yyds;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᲁᛸ implements Comparator {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public static final ᛵᛸᲁᛸ ᲈᛵᲇᛶ = new ᛵᛸᲁᛸ(0);
    public static final ᛵᛸᲁᛸ ᲇᛲᛲᛳ = new ᛵᛸᲁᛸ(1);

    public /* synthetic */ ᛵᛸᲁᛸ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            default:
                return ((Comparable) obj2).compareTo((Comparable) obj);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᲇᛲᛲᛳ;
            default:
                return ᲈᛵᲇᛶ;
        }
    }
}
