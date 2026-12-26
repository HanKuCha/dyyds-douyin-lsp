package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛷᛸᛶ extends ᛵᲁᛴᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᲁᲀᛸᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᲀᲇᲁ ᛸᛳᛱᛷ;
    public final /* synthetic */ int ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᲁᛵᛸ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛷᛸᛶ(ᲁᲀᛸᛱ r1, ᛶᲁᛵᛸ r2, ᛶᲀᲇᲁ r3, int i) {
        super(2);
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r3;
        this.ᲀᛵᛵᲁ = i;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(this.ᲀᛵᛵᲁ | 1);
        ᛸᲁᲇᛱ.ᛸᛲᛵᲁ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, (ᛶᲁᲀᲁ) obj, i);
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
