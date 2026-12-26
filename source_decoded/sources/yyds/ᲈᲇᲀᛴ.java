package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲇᲀᛴ extends ᛵᲁᛴᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ = 1;
    public final /* synthetic */ ᲈᛲᛵᛷ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲁᛷᛷᛴ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛵᲀᛴᲁ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᲇᲀᛴ(ᲈᛲᛵᛷ r2, ᛵᲀᛴᲁ r3, ᲁᛷᛷᛴ r4) {
        super(2);
        this.ᛸᛳᛱᛷ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᲀᛵᛵᲁ = r4;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲁᛷᛷᛴ r3 = this.ᲀᛵᛵᲁ;
        ᲈᛲᛵᛷ r4 = this.ᛸᛳᛱᛷ;
        ᛵᲀᛴᲁ r7 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᲁᲀᲁ r8 = (ᛶᲁᲀᲁ) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!r8.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2)) {
                    r8.ᛶᛱᛸᛲ();
                } else {
                    r8.ᛷᲀᛸᛶ(866651995);
                    ᛶᛲᲈᲇ.ᛶᛴᛵᲁ(r4, r7.ᛷᲈᛸᲀ, r3, r8, 0);
                    r8.ᲇᲈᛱᛵ(false);
                }
                break;
            default:
                ((Number) obj2).intValue();
                r7.ᛶᛴᛵᲁ(r4, r3, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(1));
                break;
        }
        return r1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᲇᲀᛴ(ᛵᲀᛴᲁ r1, ᲈᛲᛵᛷ r2, ᲁᛷᛷᛴ r3, int i) {
        super(2);
        this.ᲁᲈᲁᛶ = r1;
        this.ᛸᛳᛱᛷ = r2;
        this.ᲀᛵᛵᲁ = r3;
    }
}
