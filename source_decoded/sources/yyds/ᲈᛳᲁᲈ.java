package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᲁᲈ extends ᛸᛶᛶᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᛶᲀᲇᲁ ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛶᛲᲈᲁ ᛷᲈᛸᲀ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛴᲀᛳᛷ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᛳᲁᲈ(ᛶᛲᲈᲁ r1, ᛴᲀᛳᛷ r2, ᛶᲀᲇᲁ r3, ᛲᛲᛷ r4) {
        super(1, r4);
        this.ᛷᲈᛸᲀ = r1;
        this.ᲁᲈᛳᛸ = r2;
        this.ᛶᛲᲁᲀ = r3;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        boolean z = this.ᲀᛵᛵᲁ;
        if (z) {
            if (z) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return obj;
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        this.ᲀᛵᛵᲁ = true;
        Object obj2 = this.ᛷᲈᛸᲀ.ᛸᛲᛵᲁ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this);
        ᛱᲇᛶ r3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        return obj2 == r3 ? r3 : obj2;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        ᛴᲀᛳᛷ r1 = this.ᲁᲈᛳᛸ;
        ᛶᲀᲇᲁ r2 = this.ᛶᛲᲁᲀ;
        return new ᲈᛳᲁᲈ(this.ᛷᲈᛸᲀ, r1, r2, (ᛲᛲᛷ) obj).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }
}
