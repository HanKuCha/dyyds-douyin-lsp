package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛴᲈᲁ extends ᛵᲁᛴᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲁᛷᛷᛴ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛷᛴᲈᲁ(Object obj, Object obj2, ᲁᛷᛷᛴ r3, int i, byte b) {
        super(2);
        this.ᛲᛲᛸᲈ = b;
        this.ᛸᛳᛱᛷ = obj;
        this.ᲀᛵᛵᲁ = obj2;
        this.ᲁᲈᲁᛶ = r3;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲁᛷᛷᛴ r2 = this.ᲁᲈᲁᛶ;
        Object obj3 = this.ᲀᛵᛵᲁ;
        Object obj4 = this.ᛸᛳᛱᛷ;
        byte b2 = 1;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((Number) obj2).intValue();
                ᲀᛷᛷᛱ.ᲈᛵᲇᛶ((ᛷᛲᲁᛶ) obj4, (ᛷᛸᛷᛶ) obj3, r2, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(439));
                break;
            case 1:
                ((Number) obj2).intValue();
                ᛶᛲᲈᲇ.ᛶᛴᛵᲁ((ᲈᛲᛵᛷ) obj4, (ᛴᛶᛲᲀ) obj3, r2, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(1));
                break;
            default:
                ᛶᲁᲀᲁ r10 = (ᛶᲁᲀᲁ) obj;
                int iIntValue = ((Number) obj2).intValue();
                ᛸᛴᲈᲀ r9 = (ᛸᛴᲈᲀ) obj4;
                byte b3 = 0;
                if (!r10.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2)) {
                    r10.ᛶᛱᛸᛲ();
                } else {
                    ᲈᛲᛵᛷ r11 = r9.ᛴᛱᛲᛵ;
                    boolean z = r10.ᲁᲈᲁᛶ(r9);
                    Object obj5 = r10.ᛶᛲᲈᲈ();
                    ᛲᛲᛷ r7 = null;
                    ᛴᛶᛲᲀ r8 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
                    if (z || obj5 == r8) {
                        obj5 = new ᛵᛸᲈᛱ(r9, r7, b3);
                        r10.ᲇᛴᲈᲈ(obj5);
                    }
                    ᛱᛵᲀᛸ.ᛸᛲᛵᲁ(r11, (ᛶᲀᲇᲁ) obj5, r10);
                    boolean z2 = r10.ᲁᲈᲁᛶ(r9);
                    Object obj6 = r10.ᛶᛲᲈᲈ();
                    if (z2 || obj6 == r8) {
                        obj6 = new ᛵᛸᲈᛱ(r9, r7, b2);
                        r10.ᲇᛴᲈᲈ(obj6);
                    }
                    ᛱᛵᲀᛸ.ᛸᛲᛵᲁ(r11, (ᛶᲀᲇᲁ) obj6, r10);
                    ((ᛵᲀᛴᲁ) obj3).ᛶᛴᛵᲁ(r11, r2, r10, 0);
                }
                break;
        }
        return r1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛷᛴᲈᲁ(ᛸᛴᲈᲀ r2, ᛵᲀᛴᲁ r3, ᲁᛷᛷᛴ r4) {
        super(2);
        this.ᛲᛲᛸᲈ = (byte) 2;
        this.ᛸᛳᛱᛷ = r2;
        this.ᲀᛵᛵᲁ = r3;
        this.ᲁᲈᲁᛶ = r4;
    }
}
