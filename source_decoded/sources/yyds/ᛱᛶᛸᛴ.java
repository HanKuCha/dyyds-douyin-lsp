package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛶᛸᛴ implements ᲀᛴᛲᛴ {
    public ᲇᛶᛸᛴ ᛲᛲᛸᲈ;
    public final ᲀᛸᲁᛱ ᛴᛱᛲᛵ;

    public ᛱᛶᛸᛴ(ᲀᛸᲁᛱ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᲀᛴᛲᛴ
    public final void ᛲᛲᛸᲈ() {
    }

    @Override // yyds.ᲀᛴᛲᛴ
    public final void ᛶᛴᛵᲁ() {
        this.ᛲᛲᛸᲈ = (ᲇᛶᛸᛴ) this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(ᛱᛵᲀᛸ.ᲈᛵᲇᛶ);
    }

    @Override // yyds.ᲀᛴᛲᛴ
    public final void ᲁᲈᲁᛶ() {
        ᲇᛶᛸᛴ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ();
        }
        this.ᛲᛲᛸᲈ = null;
    }
}
