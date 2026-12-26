package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲇᛸᲇ extends ᛴᲇᛴᲇ {
    public final /* synthetic */ byte[] ᛸᛲᛵᲁ;
    public final /* synthetic */ int ᲇᛲᛲᛳ;
    public final /* synthetic */ ᛱᛷᲀᲇ ᲈᛵᲇᛶ;

    public ᛴᲇᛸᲇ(ᛱᛷᲀᲇ r1, int i, byte[] bArr) {
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = bArr;
    }

    @Override // yyds.ᛴᲇᛴᲇ
    public final long ᛶᛴᛵᲁ() {
        return this.ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛴᲇᛴᲇ
    public final void ᲇᛲᛲᛳ(ᛵᛵᛲᛴ r3) {
        if (r3.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
        } else {
            r3.ᛲᛲᛸᲈ.ᲇᲀᛴᛸ(this.ᲇᛲᛲᛳ, this.ᛸᛲᛵᲁ);
            r3.ᲈᛵᲇᛶ();
        }
    }

    @Override // yyds.ᛴᲇᛴᲇ
    public final ᛱᛷᲀᲇ ᲈᛵᲇᛶ() {
        return this.ᲈᛵᲇᛶ;
    }
}
