package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛸᛶᲀ extends ᛶᛶᛶᲁ {
    public int ᛸᛲᛵᲁ;
    public ᛵᛵᛴ ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;

    public ᲀᛸᛶᲀ(long j, ᛵᛵᛴ r3) {
        super(j);
        this.ᲇᛲᛲᛳ = r3;
    }

    @Override // yyds.ᛶᛶᛶᲁ
    public final void ᛶᛴᛵᲁ(ᛶᛶᛶᲁ r3) {
        synchronized (ᛴᛸᛳᛶ.ᲇᛸᛵᛶ) {
            this.ᲇᛲᛲᛳ = ((ᲀᛸᛶᲀ) r3).ᲇᛲᛲᛳ;
            this.ᛸᛲᛵᲁ = ((ᲀᛸᛶᲀ) r3).ᛸᛲᛵᲁ;
            this.ᲇᛸᛵᛶ = ((ᲀᛸᛶᲀ) r3).ᲇᛸᛵᛶ;
        }
    }

    @Override // yyds.ᛶᛶᛶᲁ
    public final ᛶᛶᛶᲁ ᲈᛵᲇᛶ(long j) {
        return new ᲀᛸᛶᲀ(j, this.ᲇᛲᛲᛳ);
    }
}
