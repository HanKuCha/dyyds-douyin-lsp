package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᛶᛵ extends ᛵᲁᛴᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛶᲁᛵᛸ ᛲᛲᛸᲈ;
    public final /* synthetic */ int ᛸᛳᛱᛷ;
    public final /* synthetic */ boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᲀᲇᲁ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ᛸᛲᛶᛵ(ᛶᲁᛵᛸ r1, ᛶᲀᲇᲁ r2, int i, int i2) {
        super(2);
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = i;
        this.ᲀᛵᛵᲁ = i2;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(this.ᛸᛳᛱᛷ | 1);
        boolean z = this.ᲀᛵᛵᲁ;
        ᛸᲁᲇᛱ.ᲇᛲᛲᛳ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, (ᛶᲁᲀᲁ) obj, i, z ? 1 : 0);
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
