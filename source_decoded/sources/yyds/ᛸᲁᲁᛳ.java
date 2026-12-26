package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲁᲁᛳ extends ᛶᛶᛶᲁ {
    public Object ᲇᛲᛲᛳ;

    public ᛸᲁᲁᛳ(long j, Object obj) {
        super(j);
        this.ᲇᛲᛲᛳ = obj;
    }

    @Override // yyds.ᛶᛶᛶᲁ
    public final void ᛶᛴᛵᲁ(ᛶᛶᛶᲁ r1) {
        this.ᲇᛲᛲᛳ = ((ᛸᲁᲁᛳ) r1).ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛶᛶᛶᲁ
    public final ᛶᛶᛶᲁ ᲈᛵᲇᛶ(long j) {
        return new ᛸᲁᲁᛳ(ᛲᲁᲈᲇ.ᲁᲈᲁᛶ().ᛲᛲᛸᲈ(), this.ᲇᛲᛲᛳ);
    }
}
