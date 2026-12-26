package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᲀᲁᛶ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛵᛲᛱᛴ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲁᲀᲁᛶ(int i, ᲀᛸᲁᛱ r2, ᛷᛲᲁᛶ r3, int i2) {
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r3;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj3 = this.ᛸᛳᛱᛷ;
        ᛵᛲᛱᛴ r4 = this.ᲁᲈᲁᛶ;
        int i = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((Integer) obj2).getClass();
                ((ᲁᛷᛷᛴ) r4).ᛸᛲᛵᲁ(obj3, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i) | 1);
                break;
            default:
                ((Integer) obj2).getClass();
                ᛶᛵᲈ.ᛶᛴᛵᲁ(i, (ᲀᛸᲁᛱ) r4, (ᛷᛲᲁᛶ) obj3, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(1));
                break;
        }
        return r1;
    }

    public /* synthetic */ ᲁᲀᲁᛶ(ᲁᛷᛷᛴ r2, Object obj, int i) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = obj;
        this.ᛲᛲᛸᲈ = i;
    }
}
