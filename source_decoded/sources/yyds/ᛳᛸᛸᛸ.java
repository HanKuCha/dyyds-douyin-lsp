package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛸᛸᛸ extends ᲁᛱᛵᲁ implements ᛷᛵᲇᲈ {
    public ᛲᛶᛵᛴ ᛲᲀᛳᛶ;
    public ᛲᛶᛵᛴ ᛳᲈᲁᛲ;
    public final long ᛵᲇᛴᲇ;
    public boolean ᛶᛱᛳᛸ;
    public boolean ᛸᛴᲈᛳ;
    public final ᛸᛵᛳᛳ ᲇᲈᛷᲈ = new ᛸᛵᛳᛳ(Float.valueOf(0.0f), Float.valueOf(0.01f));
    public boolean ᲈᛴᛱᲇ;
    public final ᛶᛵᲁᛵ ᲈᛶᛱᛳ;

    public ᛳᛸᛸᛸ(ᛶᛵᲁᛵ r1, long j) {
        this.ᲈᛶᛱᛳ = r1;
        this.ᛵᲇᛴᲇ = j;
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛶᛵᛵᛷ() {
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᛸᲁᛴᲇ(this, null, (byte) 6));
    }

    @Override // yyds.ᛷᛵᲇᲈ
    public final void ᲇᛳᛸᛱ(ᛸᛸᛲᛳ r12) {
        r12.ᛶᛴᛵᲁ();
        float fFloatValue = ((Number) this.ᲇᲈᛷᲈ.ᲇᛲᛲᛳ()).floatValue();
        if (fFloatValue > 0.0f) {
            ᛲᲁᛷᛷ.ᛵᛷᛶ(r12, this.ᛵᲇᛴᲇ, 0L, r12.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ(), fFloatValue, null, 114);
        }
    }
}
