package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᛶᛳᲈ extends ᛳᛳᲀᛵ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;

    public ᛶᛳᲈ(ᲀᛸᲁᛱ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛶᛳᲈ) {
            return this.ᛶᛴᛵᲁ == ((ᛶᛳᲈ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛸᲀᛳᛷ r0 = new ᛸᲀᛳᛷ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r0.ᛵᲇᛴᲇ = -9223372034707292160L;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r3) {
        ᛸᲀᛳᛷ r4 = (ᛸᲀᛳᛷ) r3;
        r4.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r4.ᛵᲇᛴᲇ = -9223372034707292160L;
    }
}
