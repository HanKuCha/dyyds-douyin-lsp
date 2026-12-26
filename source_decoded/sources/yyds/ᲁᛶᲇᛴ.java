package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛶᲇᛴ {
    public final ᲇᛴᲀᲈ ᛶᛴᛵᲁ;
    public final ᛷᛲᛱᲇ ᛸᛲᛵᲁ;
    public final ᛷᛲᛱᲇ ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public final ᲈᛲᛵᛷ ᲈᛵᲇᛶ;

    public ᲁᛶᲇᛴ(ᲇᛴᲀᲈ r1, ᲈᛲᛵᛷ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        int i = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
        this.ᲇᛲᛲᛳ = new ᛷᛲᛱᲇ();
        this.ᛸᛲᛵᲁ = new ᛷᛲᛱᲇ();
    }

    public final void ᛶᛴᛵᲁ() {
        if (this.ᲇᛸᛵᛶ) {
            return;
        }
        ᛵᛷᲈᲇ r1 = new ᛵᛷᲈᲇ(0, this, ᲁᛶᲇᛴ.class, "invalidateNodes", "invalidateNodes()V", 0, (byte) 4);
        ᛸᛱᛴᛸ r9 = this.ᲈᛵᲇᛶ.ᛲᛵᛱᛲ;
        if (r9.ᛲᛲᛸᲈ(r1) < 0) {
            r9.ᛶᛴᛵᲁ(r1);
        }
        this.ᲇᛸᛵᛶ = true;
    }
}
