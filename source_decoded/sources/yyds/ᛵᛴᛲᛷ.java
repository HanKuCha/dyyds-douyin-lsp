package yyds;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛴᛲᛷ implements ᲁᛳᛷᛲ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛵᛴᛲᛷ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // yyds.ᲁᛳᛷᛲ
    public final Iterator iterator() {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲈᛴᛸᲀ((Object[]) obj, (byte) 1);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                return new ᛱᛷᲀᛵ(this);
            case 3:
                return ᛶᛵᲈ.ᲁᛵᲀᛵ((ᛶᲀᲇᲁ) obj);
            case 4:
                return (Iterator) obj;
            case 5:
                ArrayList arrayList = ᲇᛸᛴᲇ.ᛲᲁᛷᛶ((ᲇᲈᲇᛴ) obj);
                ᲁᛷᛲᛴ.ᛴᛸᲁᛷ(arrayList, ᛵᛸᲁᛸ.ᲇᛲᛲᛳ);
                return arrayList.iterator();
            default:
                return new ᲈᛵᛱᲀ((CharSequence) obj);
        }
    }
}
