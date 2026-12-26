package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᲇᲈᛵᲈ extends ᛳᛳᲀᛵ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;

    public ᲇᲈᛵᲈ(ᲀᛸᲁᛱ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        ᲇᲈᛵᲈ r3 = obj instanceof ᲇᲈᛵᲈ ? (ᲇᲈᛵᲈ) obj : null;
        return r3 != null && this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ;
    }

    public final int hashCode() {
        return (this.ᛶᛴᛵᲁ.hashCode() * 31) + 1231;
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.ᛶᛴᛵᲁ + ", rtlAware=true)";
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛲᛲᲇᲁ r0 = new ᛲᛲᲇᲁ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r0.ᛵᲇᛴᲇ = true;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r4) {
        ᛲᛲᲇᲁ r5 = (ᛲᛲᲇᲁ) r4;
        ᲀᛸᲁᛱ r0 = r5.ᲈᛶᛱᛳ;
        ᲀᛸᲁᛱ r3 = this.ᛶᛴᛵᲁ;
        if (r0 != r3 || !r5.ᛵᲇᛴᲇ) {
            ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r5).ᛳᲁᲇ(false);
        }
        r5.ᲈᛶᛱᛳ = r3;
        r5.ᛵᲇᛴᲇ = true;
    }
}
