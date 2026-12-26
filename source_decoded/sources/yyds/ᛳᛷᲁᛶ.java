package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᲁᛶ extends ᛱᲈᛳᛲ {
    public final /* synthetic */ ᛴᲀᛱᛵ ᛲᛴᲁᛷ;
    public boolean ᛶᛲᲁᲀ = false;
    public int ᲁᛱᲇᛳ = 0;

    public ᛳᛷᲁᛶ(ᛴᲀᛱᛵ r1) {
        this.ᛲᛴᲁᛷ = r1;
    }

    @Override // yyds.ᛴᛸᛵᛶ
    public final void ᛶᛴᛵᲁ() {
        int i = this.ᲁᛱᲇᛳ + 1;
        this.ᲁᛱᲇᛳ = i;
        ᛴᲀᛱᛵ r1 = this.ᛲᛴᲁᛷ;
        if (i == r1.ᛶᛴᛵᲁ.size()) {
            ᛱᲈᛳᛲ r0 = r1.ᛸᛲᛵᲁ;
            if (r0 != null) {
                r0.ᛶᛴᛵᲁ();
            }
            this.ᲁᛱᲇᛳ = 0;
            this.ᛶᛲᲁᲀ = false;
            r1.ᲇᛸᛵᛶ = false;
        }
    }

    @Override // yyds.ᛱᲈᛳᛲ, yyds.ᛴᛸᛵᛶ
    public final void ᲇᛲᛲᛳ() {
        if (this.ᛶᛲᲁᲀ) {
            return;
        }
        this.ᛶᛲᲁᲀ = true;
        ᛱᲈᛳᛲ r1 = this.ᛲᛴᲁᛷ.ᛸᛲᛵᲁ;
        if (r1 != null) {
            r1.ᲇᛲᛲᛳ();
        }
    }
}
