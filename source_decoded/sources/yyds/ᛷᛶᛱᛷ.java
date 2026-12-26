package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᛷᛶᛱᛷ extends ᛳᛳᲀᛵ {
    public final float ᛶᛴᛵᲁ;
    public final float ᲈᛵᲇᛶ;

    public ᛷᛶᛱᛷ(float f, float f2) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛷᛶᛱᛷ)) {
            return false;
        }
        ᛷᛶᛱᛷ r3 = (ᛷᛶᛱᛷ) obj;
        return ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲈᛵᲇᛶ) + (Float.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛵᲀᲇᲀ r0 = new ᛵᲀᲇᲀ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r0.ᛵᲇᛴᲇ = this.ᲈᛵᲇᛶ;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r2) {
        ᛵᲀᲇᲀ r3 = (ᛵᲀᲇᲀ) r2;
        r3.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r3.ᛵᲇᛴᲇ = this.ᲈᛵᲇᛶ;
    }
}
