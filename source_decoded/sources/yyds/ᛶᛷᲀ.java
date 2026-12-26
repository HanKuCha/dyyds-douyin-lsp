package yyds;

import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᛷᲀ implements Predicate {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ ᲀᛸᲁᛱ ᲈᛵᲇᛶ;

    public /* synthetic */ ᛶᛷᲀ(ᲀᛸᲁᛱ r1, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        byte b = this.ᛶᛴᛵᲁ;
        ᲀᛸᲁᛱ r1 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((Boolean) ((ᛸᛲᲁᲀ) r1).ᲁᲈᲁᛶ(obj)).booleanValue();
            default:
                return ((Boolean) ((ᛱᲈᛳᛸ) r1).ᲁᲈᲁᛶ(obj)).booleanValue();
        }
    }
}
