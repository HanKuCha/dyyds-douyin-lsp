package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲀᛳᛷ extends ᲁᛱᛵᲁ implements ᛳᛸᲇᛱ {
    public long ᛵᲇᛴᲇ;
    public ᲀᛸᲁᛱ ᲈᛶᛱᛳ;

    @Override // yyds.ᲁᛱᛵᲁ
    public final boolean ᛸᲀᲇᛲ() {
        return true;
    }

    @Override // yyds.ᛳᛸᲇᛱ
    public final void ᲇᛲᛲᛳ(long j) {
        if (ᛸᲇᛵᛶ.ᛶᛴᛵᲁ(this.ᛵᲇᛴᲇ, j)) {
            return;
        }
        this.ᲈᛶᛱᛳ.ᲁᲈᲁᛶ(new ᛸᲇᛵᛶ(j));
        this.ᛵᲇᛴᲇ = j;
    }
}
