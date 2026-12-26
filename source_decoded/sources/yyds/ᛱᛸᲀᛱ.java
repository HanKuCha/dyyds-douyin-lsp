package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛱᛸᲀᛱ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ long ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛱᛸᲀᛱ(long j, ᛳᛵᛱᛷ r4, ᛸᛵᛳᛳ r5) {
        this.ᛲᛲᛸᲈ = j;
        this.ᲁᲈᲁᛶ = r4;
        this.ᛸᛳᛱᛷ = r5;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = this.ᛸᛳᛱᛷ;
        Object obj3 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛲᲁᛷᛷ r15 = (ᛲᲁᛷᛷ) obj;
                r15.ᲁᲈᛳᛸ((ᛸᛲᛲᛲ) obj3, 0L, ᛲᲁᛷᛷ.ᛸᲁᲈᲀ(r15.ᛸᛲᛵᲁ(), 0L), 1.0f, ᛷᲈᛵᛶ.ᲁᲈᛳᛸ);
                ᛲᲁᛷᛷ.ᛵᛷᛶ(r15, this.ᛲᛲᛸᲈ, 0L, 0L, 0.0f, (ᲀᛶᲇᛳ) obj2, 110);
                break;
            default:
                long j = this.ᛲᛲᛸᲈ;
                ᛲᲁᛷᛷ.ᛵᛷᛶ((ᛲᲁᛷᛷ) obj, ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j, ((Number) ((ᛸᛵᛳᛳ) obj2).ᲇᛲᛲᛳ()).floatValue() * ((ᛳᛵᛱᛷ) obj3).ᛲᛲᛸᲈ() * ᲀᛷᛳᲇ.ᲇᛲᛲᛳ(j)), 0L, 0L, 0.0f, null, 126);
                break;
        }
        return r2;
    }

    public /* synthetic */ ᛱᛸᲀᛱ(ᛸᛲᛲᛲ r2, long j, ᲀᛶᲇᛳ r5) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = j;
        this.ᛸᛳᛱᛷ = r5;
    }
}
