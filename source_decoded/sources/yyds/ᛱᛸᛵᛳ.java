package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᛵᛳ extends ᛶᛶᛶᲁ {
    public int ᲇᛲᛲᛳ;

    public ᛱᛸᛵᛳ(int i, long j) {
        super(j);
        this.ᲇᛲᛲᛳ = i;
    }

    @Override // yyds.ᛶᛶᛶᲁ
    public final void ᛶᛴᛵᲁ(ᛶᛶᛶᲁ r1) {
        this.ᲇᛲᛲᛳ = ((ᛱᛸᛵᛳ) r1).ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛶᛶᛶᲁ
    public final ᛶᛶᛶᲁ ᲈᛵᲇᛶ(long j) {
        return new ᛱᛸᛵᛳ(this.ᲇᛲᛲᛳ, j);
    }
}
