package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛱᛲᲈ extends ᛶᛶᛶᲁ {
    public long ᲇᛲᛲᛳ;

    public ᛷᛱᛲᲈ(long j, long j2) {
        super(j);
        this.ᲇᛲᛲᛳ = j2;
    }

    @Override // yyds.ᛶᛶᛶᲁ
    public final void ᛶᛴᛵᲁ(ᛶᛶᛶᲁ r3) {
        this.ᲇᛲᛲᛳ = ((ᛷᛱᛲᲈ) r3).ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛶᛶᛶᲁ
    public final ᛶᛶᛶᲁ ᲈᛵᲇᛶ(long j) {
        return new ᛷᛱᛲᲈ(j, this.ᲇᛲᛲᛳ);
    }
}
