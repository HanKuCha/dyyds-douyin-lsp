package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᛵᛲᲁᲈ extends ᛳᛳᲀᛵ {
    public final int ᛶᛴᛵᲁ;

    public ᛵᛲᲁᲈ(int i) {
        this.ᛶᛴᛵᲁ = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛵᛲᲁᲈ) {
            return this.ᛶᛴᛵᲁ == ((ᛵᛲᲁᲈ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(this.ᛶᛴᛵᲁ) * 31) + 1065353216;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᲁᲇᛶᛲ r0 = new ᲁᲇᛶᛲ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r0.ᛵᲇᛴᲇ = 1.0f;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r1) {
        ᲁᲇᛶᛲ r2 = (ᲁᲇᛶᛲ) r1;
        r2.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r2.ᛵᲇᛴᲇ = 1.0f;
    }
}
