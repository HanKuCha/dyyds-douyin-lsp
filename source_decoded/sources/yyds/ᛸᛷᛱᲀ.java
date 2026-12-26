package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᛸᛷᛱᲀ extends ᛳᛳᲀᛵ {
    public final float ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public final float ᲇᛲᛲᛳ;
    public final float ᲈᛵᲇᛶ;

    public ᛸᛷᛱᲀ(float f, float f2, float f3, float f4) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = f3;
        this.ᛸᛲᛵᲁ = f4;
        boolean z = true;
        boolean z2 = (f >= 0.0f || Float.isNaN(f)) & (f2 >= 0.0f || Float.isNaN(f2)) & (f3 >= 0.0f || Float.isNaN(f3));
        if (f4 < 0.0f && !Float.isNaN(f4)) {
            z = false;
        }
        if (!z2 || !z) {
            ᛲᛱᛴᛵ.ᛶᛴᛵᲁ("Padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        ᛸᛷᛱᲀ r3 = obj instanceof ᛸᛷᛱᲀ ? (ᛸᛷᛱᲀ) obj : null;
        return r3 != null && ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ, r3.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        return ((Float.hashCode(this.ᛸᛲᛵᲁ) + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31)) * 31) + 1231;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛴᛷᲀᛷ r0 = new ᛴᛷᲀᛷ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r0.ᛵᲇᛴᲇ = this.ᲈᛵᲇᛶ;
        r0.ᛸᛴᲈᛳ = this.ᲇᛲᛲᛳ;
        r0.ᲈᛴᛱᲇ = this.ᛸᛲᛵᲁ;
        r0.ᛶᛱᛳᛸ = true;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r2) {
        ᛴᛷᲀᛷ r3 = (ᛴᛷᲀᛷ) r2;
        r3.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r3.ᛵᲇᛴᲇ = this.ᲈᛵᲇᛶ;
        r3.ᛸᛴᲈᛳ = this.ᲇᛲᛲᛳ;
        r3.ᲈᛴᛱᲇ = this.ᛸᛲᛵᲁ;
        r3.ᛶᛱᛳᛸ = true;
    }
}
