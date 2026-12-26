package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛲᛷᲈ extends ᛳᲀᛳᛲ {
    public boolean ᛶᛴᛵᲁ = false;
    public final /* synthetic */ ᲇᛶᛳᲀ ᲈᛵᲇᛶ;

    public ᲀᛲᛷᲈ(ᲇᛶᛳᲀ r1) {
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // yyds.ᛳᲀᛳᛲ
    public final void ᛶᛴᛵᲁ(int i) {
        if (i == 0 && this.ᛶᛴᛵᲁ) {
            this.ᛶᛴᛵᲁ = false;
            this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ();
        }
    }

    @Override // yyds.ᛳᲀᛳᛲ
    public final void ᲈᛵᲇᛶ(ᛶᲇᛸᛵ r1, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.ᛶᛴᛵᲁ = true;
    }
}
