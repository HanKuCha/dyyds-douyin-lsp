package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛳᲇᲇ {
    public ᛴᲀᛶᛷ ᛲᛲᛸᲈ;
    public ᲇᛷᛵᛴ ᛴᛱᛲᛵ;
    public ᲇᛸᲇᛶ ᛶᛴᛵᲁ;
    public ᛶᲀᲇᲁ ᛸᛲᛵᲁ;
    public ᛷᛳᲁᛵ ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public ᛸᛳᲇᲇ(ᲇᛸᲇᛶ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean ᛶᛴᛵᲁ() {
        if (this.ᛶᛴᛵᲁ != null) {
            ᛷᛳᲁᛵ r2 = this.ᲇᛲᛲᛳ;
            if (r2 != null ? r2.ᛶᛴᛵᲁ() : false) {
                return true;
            }
        }
        return false;
    }

    public final void ᛸᛲᛵᲁ(boolean z) {
        int i = this.ᲈᛵᲇᛶ;
        this.ᲈᛵᲇᛶ = z ? i | 32 : i & (-33);
    }

    public final void ᲇᛲᛲᛳ() {
        ᲇᛸᲇᛶ r0 = this.ᛶᛴᛵᲁ;
        if (r0 != null) {
            r0.ᲈᛶᛱᛳ = true;
            r0.ᲈᛴᛱᲇ.ᲈᛶᛱᛳ();
        }
        this.ᛶᛴᛵᲁ = null;
        this.ᛴᛱᛲᛵ = null;
        this.ᛲᛲᛸᲈ = null;
        this.ᛸᛲᛵᲁ = null;
    }

    public final int ᲈᛵᲇᛶ(Object obj) {
        int i;
        ᲇᛸᲇᛶ r0 = this.ᛶᛴᛵᲁ;
        if (r0 == null || (i = r0.ᛸᛳᛶᲁ(this, obj)) == 0) {
            return 1;
        }
        return i;
    }
}
