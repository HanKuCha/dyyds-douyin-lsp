package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᛶᛸ extends ᛳᛳᲀᛵ {
    public final float ᛶᛴᛵᲁ;

    public ᲈᲈᛶᛸ(float f) {
        this.ᛶᛴᛵᲁ = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        ᲈᲈᛶᛸ r3 = obj instanceof ᲈᲈᛶᛸ ? (ᲈᲈᛶᛸ) obj : null;
        return r3 != null && this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ;
    }

    public final int hashCode() {
        return (Float.hashCode(this.ᛶᛴᛵᲁ) * 31) + 1231;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᲁᛶᲀᛶ r0 = new ᲁᛶᲀᛶ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r0.ᛵᲇᛴᲇ = true;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r1) {
        ᲁᛶᲀᛶ r2 = (ᲁᛶᲀᛶ) r1;
        r2.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r2.ᛵᲇᛴᲇ = true;
    }
}
