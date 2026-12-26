package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᲈᛸᛴ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᲀᛴᲁ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ float ᛸᛳᛱᛷ;
    public final /* synthetic */ float ᲀᛵᛵᲁ;
    public final /* synthetic */ float ᲁᲈᲁᛶ;

    public /* synthetic */ ᛲᲈᛸᛴ(ᲀᛴᲁ r1, float f, float f2, float f3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = f;
        this.ᛸᛳᛱᛷ = f2;
        this.ᲀᛵᛵᲁ = f3;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        float f = this.ᲀᛵᛵᲁ;
        float f2 = this.ᛸᛳᛱᛷ;
        float f3 = this.ᲁᲈᲁᛶ;
        ᲀᛴᲁ r6 = this.ᛲᛲᛸᲈ;
        ᛲᲁᛷᛷ r7 = (ᛲᲁᛷᛷ) obj;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛲᲁᛷᛷ.ᲁᛳᛵᲀ(r7, r6, f3);
                ᛲᲁᛷᛷ.ᲈᛴᛸᲀ(r7, ᲀᛷᛳᲇ.ᛸᛲᛵᲁ, f2, new ᲀᛶᲇᛳ(f));
                break;
            default:
                ᛲᲁᛷᛷ.ᲁᛳᛵᲀ(r7, r6, f3);
                ᛲᲁᛷᛷ.ᲈᛴᛸᲀ(r7, ᲀᛷᛳᲇ.ᛸᛲᛵᲁ, f2, new ᲀᛶᲇᛳ(f));
                break;
        }
        return r1;
    }
}
