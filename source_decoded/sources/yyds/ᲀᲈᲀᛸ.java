package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᲀᲈᲀᛸ extends ᛳᛳᲀᛵ {
    public final ᛸᲈᛲᛶ ᛶᛴᛵᲁ;

    public ᲀᲈᲀᛸ(ᛸᲈᛲᛶ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        ᲀᲈᲀᛸ r2 = obj instanceof ᲀᲈᲀᛸ ? (ᲀᲈᲀᛸ) obj : null;
        if (r2 == null) {
            return false;
        }
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r2.ᛶᛴᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛱᛵᛶᛸ r0 = new ᛱᛵᛶᛸ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r1) {
        ((ᛱᛵᛶᛸ) r1).ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
    }
}
