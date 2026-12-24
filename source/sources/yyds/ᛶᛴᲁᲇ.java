package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛴᲁᲇ {
    public volatile boolean ᛶᛴᛵᲁ;
    public volatile ᛸᛸᲇᛴ ᲈᛵᲇᛶ;

    public final void ᛶᛴᛵᲁ(ᛸᛸᲇᛴ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-693225446182912L);
        this.ᲈᛵᲇᛶ = r3;
        if (this.ᛶᛴᛵᲁ) {
            r3.ᲇᛲᛲᛳ();
        }
    }

    public final void ᲇᛲᛲᛳ(ᛸᛸᲇᛴ r2) {
        if (r2 == null || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r2)) {
            this.ᲈᛵᲇᛶ = null;
        }
    }

    public final void ᲈᛵᲇᛶ() {
        this.ᛶᛴᛵᲁ = true;
        ᛸᛸᲇᛴ r1 = this.ᲈᛵᲇᛶ;
        if (r1 != null) {
            r1.ᲇᛲᛲᛳ();
        }
    }
}
