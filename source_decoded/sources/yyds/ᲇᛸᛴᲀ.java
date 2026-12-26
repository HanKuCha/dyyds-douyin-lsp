package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛸᛴᲀ extends ᛱᲈᛳᛲ {
    public final /* synthetic */ ᛸᲁᲀᛲ ᛲᛴᲁᛷ;
    public boolean ᛶᛲᲁᲀ = false;
    public final /* synthetic */ byte ᲁᛱᲇᛳ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲇᛸᛴᲀ(ᛸᲁᲀᛲ r1, int i) {
        this.ᛲᛴᲁᛷ = r1;
        this.ᲁᛱᲇᛳ = i;
    }

    @Override // yyds.ᛴᛸᛵᛶ
    public final void ᛶᛴᛵᲁ() {
        if (this.ᛶᛲᲁᲀ) {
            return;
        }
        this.ᛲᛴᲁᛷ.ᛶᛴᛵᲁ.setVisibility(this.ᲁᛱᲇᛳ);
    }

    @Override // yyds.ᛱᲈᛳᛲ, yyds.ᛴᛸᛵᛶ
    public final void ᲇᛲᛲᛳ() {
        this.ᛲᛴᲁᛷ.ᛶᛴᛵᲁ.setVisibility(0);
    }

    @Override // yyds.ᛱᲈᛳᛲ, yyds.ᛴᛸᛵᛶ
    public final void ᲈᛵᲇᛶ() {
        this.ᛶᛲᲁᲀ = true;
    }
}
