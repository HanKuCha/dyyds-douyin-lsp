package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᛱᛳᲀ extends ᛳᛳᲀᛵ {
    public final ᛳᛸᛷᛴ ᛶᛴᛵᲁ;

    public ᛱᛳᲀ(ᛳᛸᛷᛴ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        ᛱᛳᲀ r3 = obj instanceof ᛱᛳᲀ ? (ᛱᛳᲀ) obj : null;
        return r3 != null && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ);
    }

    public final int hashCode() {
        return (this.ᛶᛴᛵᲁ.hashCode() * 31) + 1237;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᲁᲀᛵᛷ r0 = new ᲁᲀᛵᛷ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r1) {
        ((ᲁᲀᛵᛷ) r1).ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
    }
}
