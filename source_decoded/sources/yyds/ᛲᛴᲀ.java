package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᲀ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᛳᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ long ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲇᛷᛳᲀ ᲀᛵᛵᲁ;
    public final /* synthetic */ long ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛴᲀ(ᛳᛱ r1, long j, long j2, ᲇᛷᛳᲀ r6) {
        super(1);
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = j;
        this.ᛸᛳᛱᛷ = j2;
        this.ᲀᛵᛵᲁ = r6;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        long j = this.ᲁᲈᲁᛶ;
        long j2 = this.ᛸᛳᛱᛷ;
        ((ᛵᲈᛸᛶ) obj).getClass();
        ᛳᛱ r9 = this.ᛲᛲᛸᲈ;
        ᛵᲈᛸᛶ.ᛴᛱᛲᛵ(r9);
        r9.ᛶᛱᛸᛲ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ((((long) (((int) (j >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) (((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L), r9.ᲀᛵᛵᲁ), 0.0f, this.ᲀᛵᛵᲁ);
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
