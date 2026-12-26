package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛵᲇᛶᛴ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛷᛲᲁᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ ᲁᛷᛷᛴ ᲁᲈᲁᛶ;

    public /* synthetic */ ᛵᲇᛶᛴ(ᛷᛲᲁᛶ r2, ᲁᛷᛷᛴ r3) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲁᛷᛷᛴ r2 = this.ᲁᲈᲁᛶ;
        ᛷᛲᲁᛶ r5 = this.ᛲᛲᛸᲈ;
        ᛶᲁᲀᲁ r6 = (ᛶᲁᲀᲁ) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int iIntValue = num.intValue();
                byte b2 = 1;
                if (!r6.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2)) {
                    r6.ᛶᛱᛸᛲ();
                } else {
                    ᛷᛵᛷᛳ.ᛶᛴᛵᲁ(ᲁᛸᲁᛲ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r5), ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(268431129, new ᛴᛷᛲᛶ(r2, b2), r6), r6, 56);
                }
                break;
            default:
                num.getClass();
                ᛷᛵᛷᛳ.ᛸᛲᛵᲁ(r5, r2, r6, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(55));
                break;
        }
        return r1;
    }

    public /* synthetic */ ᛵᲇᛶᛴ(ᛷᛲᲁᛶ r1, ᲁᛷᛷᛴ r2, int i) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = r2;
    }
}
