package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᛵᛱ extends ᛸᛶᛶᛳ implements ᛱᲀᛶᲁ {
    public final /* synthetic */ ᛳᛵᛱᛷ ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛶᛴᛶᛵ ᛶᛲᲁᲀ;
    public final /* synthetic */ boolean ᛷᲈᛸᲀ;
    public /* synthetic */ long ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛵᛴᛲᛳ ᲁᛱᲇᛳ;
    public final /* synthetic */ float ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛳᛵᛱᛷ ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛳᛵᛱ(boolean z, float f, ᛶᛴᛶᛵ r3, ᛵᛴᛲᛳ r4, ᛳᛵᛱᛷ r5, ᛳᛵᛱᛷ r6, ᛲᛲᛷ r7) {
        super(3, r7);
        this.ᛷᲈᛸᲀ = z;
        this.ᲁᲈᛳᛸ = f;
        this.ᛶᛲᲁᲀ = r3;
        this.ᲁᛱᲇᛳ = r4;
        this.ᛲᛴᲁᛷ = r5;
        this.ᲇᲈᛱᛵ = r6;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        long j = this.ᲀᛵᛵᲁ;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        boolean z = this.ᛷᲈᛸᲀ;
        ᛳᛵᛱᛷ r3 = this.ᛲᛴᲁᛷ;
        float f = z ? r3.ᛲᛲᛸᲈ() - Float.intBitsToFloat((int) (j >> 32)) : Float.intBitsToFloat((int) (j >> 32));
        this.ᲇᲈᛱᛵ.ᲁᲈᲁᛶ(f);
        float f2 = r3.ᛲᛲᛸᲈ();
        float f3 = this.ᲁᲈᛳᛸ;
        float f4 = f3 / 2.0f;
        float f5 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ((ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f, f4, f2 - f4) - f4) / (f2 - f3), 0.0f, 1.0f);
        ((ᲀᛸᲁᛱ) this.ᛶᛲᲁᲀ.getValue()).ᲁᲈᲁᛶ(new Float(f5));
        ᛵᛴᛲᛳ r4 = this.ᲁᛱᲇᛳ;
        r4.ᛶᛴᛵᲁ = false;
        r4.ᲈᛵᲇᛶ = f5;
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛱᲀᛶᲁ
    public final Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) {
        long j = ((ᛳᛵᛸᛲ) obj2).ᛶᛴᛵᲁ;
        ᛳᛵᛱᛷ r5 = this.ᛲᛴᲁᛷ;
        ᛳᛵᛱᛷ r6 = this.ᲇᲈᛱᛵ;
        ᛵᛳᛵᛱ r0 = new ᛵᛳᛵᛱ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r5, r6, (ᛲᛲᛷ) obj3);
        r0.ᲀᛵᛵᲁ = j;
        ᛲᛱᛴᲀ r8 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        r0.ᛲᛴᲁᛷ(r8);
        return r8;
    }
}
