package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲀᲁᲈ extends ᛸᛶᛶᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ArrayList ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛲᲀᲁᲈ(ArrayList arrayList, ᛲᛲᛷ r2, byte b) {
        super(1, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = arrayList;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲇᛸᛲᲁ r3 = ᲇᛸᛲᲁ.ᛶᛴᛵᲁ;
                ᛳᛵᛶᲁ r4 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
                ᛳᛵᛳ r2 = (ᛳᛵᛳ) ᲈᛴᛱᛵ.ᛸᛷᛶᛳ(arrayList);
                if (r2 != null) {
                    return new ᲁᲈᲀᛳ(r2);
                }
                return null;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲇᛸᛲᲁ r5 = ᲇᛸᛲᲁ.ᛶᛴᛵᲁ;
                ᛳᛵᛶᲁ r6 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
                ᛷᲇᲁᲇ r7 = (ᛷᲇᲁᲇ) ᲈᛴᛱᛵ.ᛸᛷᛶᛳ(arrayList);
                if (r7 != null) {
                    return new ᛷᛵᲈᲈ(r7);
                }
                return null;
        }
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛲᲀᲁᲈ(arrayList, r4, (byte) 0).ᛲᛴᲁᛷ(r1);
            default:
                return new ᛲᲀᲁᲈ(arrayList, r4, (byte) 1).ᛲᛴᲁᛷ(r1);
        }
    }
}
