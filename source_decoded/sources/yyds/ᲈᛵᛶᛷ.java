package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᛶᛷ extends ᛸᛶᛶᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Float ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛸᛵᛳᛳ ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᛵᛶᛷ(ᛸᛵᛳᛳ r1, Float f, ᛲᛲᛷ r3) {
        super(1, r3);
        this.ᲀᛵᛵᲁ = r1;
        this.ᛷᲈᛸᲀ = f;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᛸᛵᛳᛳ r4 = this.ᲀᛵᛵᲁ;
        ᛲᲈᲇᛷ r0 = r4.ᛶᛴᛵᲁ;
        r0.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ();
        r0.ᛸᛳᛱᛷ = Long.MIN_VALUE;
        r4.ᲈᛵᲇᛶ.setValue(Boolean.FALSE);
        Object obj2 = r4.ᲈᛵᲇᛶ(this.ᛷᲈᛸᲀ);
        r0.ᛲᛲᛸᲈ.setValue(obj2);
        r4.ᲇᛲᛲᛳ.setValue(obj2);
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        ᲈᛵᛶᛷ r0 = new ᲈᛵᛶᛷ(this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, (ᛲᛲᛷ) obj);
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        r0.ᛲᛴᲁᛷ(r2);
        return r2;
    }
}
