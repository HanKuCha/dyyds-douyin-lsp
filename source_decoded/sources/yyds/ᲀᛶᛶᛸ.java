package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᲀᛶᛶᛸ extends ᛳᛳᲀᛵ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;

    public ᲀᛶᛶᛸ(ᲀᛸᲁᛱ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ᲀᛶᛶᛸ) && ((ᲀᛶᛶᛸ) obj).ᛶᛴᛵᲁ == this.ᛶᛴᛵᲁ;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛴᲁᲁᲀ r0 = new ᛴᲁᲁᲀ();
        r0.ᛸᛴᲈᛳ = this.ᛶᛴᛵᲁ;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r2) {
        ᛴᲁᲁᲀ r3 = (ᛴᲁᲁᲀ) r2;
        ᲀᛸᲁᛱ r0 = r3.ᛸᛴᲈᛳ;
        ᲀᛸᲁᛱ r1 = this.ᛶᛴᛵᲁ;
        if (r1 != r0) {
            r3.ᛸᛴᲈᛳ = r1;
        }
    }
}
