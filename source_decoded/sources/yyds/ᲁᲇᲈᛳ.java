package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᲁᲇᲈᛳ extends ᛳᛳᲀᛵ {
    public final ᛱᲀᛶᲁ ᛶᛴᛵᲁ;

    public ᲁᲇᲈᛳ(ᛱᲀᛶᲁ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᲁᲇᲈᛳ) {
            return this.ᛶᛴᛵᲁ == ((ᲁᲇᲈᛳ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛴᛳᲁᲁ r0 = new ᛴᛳᲁᲁ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r1) {
        ((ᛴᛳᲁᲁ) r1).ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
    }
}
