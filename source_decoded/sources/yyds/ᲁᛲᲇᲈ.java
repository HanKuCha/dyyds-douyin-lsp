package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᲁᛲᲇᲈ extends ᛳᛳᲀᛵ {
    public final float ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public final float ᲇᛲᛲᛳ;
    public final boolean ᲇᛸᛵᛶ;
    public final float ᲈᛵᲇᛶ;

    public ᲁᛲᲇᲈ(float f, float f2, int i) {
        this(Float.NaN, (i & 2) != 0 ? Float.NaN : f, (i & 4) != 0 ? Float.NaN : 420.0f, (i & 8) != 0 ? Float.NaN : f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲁᛲᲇᲈ)) {
            return false;
        }
        ᲁᛲᲇᲈ r3 = (ᲁᛲᲇᲈ) obj;
        return ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ, r3.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ == r3.ᲇᛸᛵᛶ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᲇᛸᛵᛶ) + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31), 31);
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᲁᛷᲀᛷ r0 = new ᲁᛷᲀᛷ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r0.ᛵᲇᛴᲇ = this.ᲈᛵᲇᛶ;
        r0.ᛸᛴᲈᛳ = this.ᲇᛲᛲᛳ;
        r0.ᲈᛴᛱᲇ = this.ᛸᛲᛵᲁ;
        r0.ᛶᛱᛳᛸ = this.ᲇᛸᛵᛶ;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r2) {
        ᲁᛷᲀᛷ r3 = (ᲁᛷᲀᛷ) r2;
        r3.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r3.ᛵᲇᛴᲇ = this.ᲈᛵᲇᛶ;
        r3.ᛸᛴᲈᛳ = this.ᲇᛲᛲᛳ;
        r3.ᲈᛴᛱᲇ = this.ᛸᛲᛵᲁ;
        r3.ᛶᛱᛳᛸ = this.ᲇᛸᛵᛶ;
    }

    public ᲁᛲᲇᲈ(float f, float f2, float f3, float f4) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = f3;
        this.ᛸᛲᛵᲁ = f4;
        this.ᲇᛸᛵᛶ = true;
    }
}
