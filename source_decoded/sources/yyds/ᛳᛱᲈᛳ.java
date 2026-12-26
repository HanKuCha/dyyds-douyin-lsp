package yyds;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛱᲈᛳ extends ᛵᲁᛴᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛳᛱᲈᛳ(Object obj, byte b) {
        super(2);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = obj;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛱᛴᲀ r3 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj3 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᲁᲀᲁ r6 = (ᛶᲁᲀᲁ) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (r6.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((ᛷᲀᛸᛶ) obj3).ᛶᛴᛵᲁ(r6, 0);
                } else {
                    r6.ᛶᛱᛸᛲ();
                }
                return r3;
            case 1:
                ᛶᲁᲀᲁ r7 = (ᛶᲁᲀᲁ) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (r7.ᛶᛵ(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object obj4 = r7.ᛶᛲᲈᲈ();
                    if (obj4 == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                        obj4 = ᲀᛷᛱᲁ.ᛷᲈᛸᲀ;
                        r7.ᲇᛴᲈᲈ(obj4);
                    }
                    AtomicInteger atomicInteger = ᛲᲇᲈᛷ.ᛶᛴᛵᲁ;
                    ᲀᛷᛷᛱ.ᲇᛲᛲᛳ(new ᛷᛳᲈᲇ((ᲀᛸᲁᛱ) obj4), (ᛶᲀᲇᲁ) ((ᛶᛴᛶᛵ) obj3).getValue(), r7, 0);
                } else {
                    r7.ᛶᛱᛸᛲ();
                }
                return r3;
            case 2:
                ((Number) obj2).intValue();
                ((ᛱᛶᛶᲈ) obj3).ᛶᛴᛵᲁ((ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(1));
                return r3;
            case 3:
                ᛶᲁᛵᛸ r8 = (ᛶᲁᛵᛸ) obj;
                ᛶᲁᛵᛸ r9 = (ᛸᲇᛲᛴ) obj2;
                ᛶᲁᲀᲁ r5 = (ᛶᲁᲀᲁ) obj3;
                if (r9 instanceof ᛱᲇᛲᛷ) {
                    ᛱᲀᛶᲁ r10 = ((ᛱᲇᛲᛷ) r9).ᛶᛴᛵᲁ;
                    ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(3, r10);
                    r9 = ᛳᛴᛱᛸ.ᲁᛵᲀᛵ(r5, (ᛶᲁᛵᛸ) r10.ᲇᛸᛵᛶ(ᲇᛲᲁᛸ.ᛶᛴᛵᲁ, r5, 0));
                }
                return r8.ᲇᛲᛲᛳ(r9);
            default:
                ((Number) obj2).intValue();
                ((ᛲᛴᲁᛴ) obj3).ᛶᛴᛵᲁ((ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(1));
                return r3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛳᛱᲈᛳ(ᛷᲀᛸᛶ r1, int i, byte b) {
        super(2);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = r1;
    }
}
