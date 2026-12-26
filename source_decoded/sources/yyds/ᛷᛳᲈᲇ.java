package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛳᲈᲇ extends ᛳᛳᲀᛵ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;

    public ᛷᛳᲈᲇ(ᲀᛸᲁᛱ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᛷᛳᲈᲇ) && this.ᛶᛴᛵᲁ == ((ᛷᛳᲈᲇ) obj).ᛶᛴᛵᲁ;
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode() + 38347;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛸᛲᲁᛷ r0 = new ᛸᛲᲁᛷ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r1) {
        ᛸᛲᲁᛷ r2 = (ᛸᛲᲁᛷ) r1;
        r2.getClass();
        r2.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
    }
}
