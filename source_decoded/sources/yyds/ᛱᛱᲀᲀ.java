package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛱᲀᲀ extends ᲀᛶᛲᲀ {
    public int ᛷᲈᛸᲀ;
    public /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲈᛱᛱᛱ ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛱᲀᲀ(ᲈᛱᛱᛱ r1, ᲀᛶᛲᲀ r2) {
        super(r2);
        this.ᲀᛵᛵᲁ = r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        this.ᛸᛳᛱᛷ = obj;
        this.ᛷᲈᛸᲀ |= Integer.MIN_VALUE;
        Object obj2 = this.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(null, null, null, this);
        return obj2 == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj2 : new ᲈᲈᲇᛲ(obj2);
    }
}
