package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᛴᲀᛸᛱ extends ᛳᛳᲀᛵ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;

    public ᛴᲀᛸᛱ(ᲀᛸᲁᛱ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛴᲀᛸᛱ) {
            return this.ᛶᛴᛵᲁ == ((ᛴᲀᛸᛱ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᲀᛴᲀᲈ r1 = new ᲀᛴᲀᲈ();
        r1.ᛴᛱᛲᛵ = ᛴᛶᛲᲀ.ᲁᲈᛳᛸ;
        return new ᲀᲀᛵᛵ(r1, this.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r1) {
        ᲀᲀᛵᛵ r2 = (ᲀᲀᛵᛵ) r1;
        r2.ᛸᛴᲈᛳ = this.ᛶᛴᛵᲁ;
        r2.ᛸᛸᛶᲈ();
    }
}
