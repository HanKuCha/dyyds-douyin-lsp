package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲇᛴᛷ extends ᛶᛶᛶᲁ {
    public float ᲇᛲᛲᛳ;

    public ᲀᲇᛴᛷ(long j, float f) {
        super(j);
        this.ᲇᛲᛲᛳ = f;
    }

    @Override // yyds.ᛶᛶᛶᲁ
    public final void ᛶᛴᛵᲁ(ᛶᛶᛶᲁ r1) {
        this.ᲇᛲᛲᛳ = ((ᲀᲇᛴᛷ) r1).ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛶᛶᛶᲁ
    public final ᛶᛶᛶᲁ ᲈᛵᲇᛶ(long j) {
        return new ᲀᲇᛴᛷ(j, this.ᲇᛲᛲᛳ);
    }
}
