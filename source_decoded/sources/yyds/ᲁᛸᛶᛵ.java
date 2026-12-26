package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᛶᛵ implements ᛵᲇᛳᲀ {
    public final float ᛲᛲᛸᲈ;
    public final float ᛴᛱᛲᛵ;
    public final ᲀᛷᛱᛵ ᲁᲈᲁᛶ;

    public ᲁᛸᛶᛵ(float f, float f2, ᲀᛷᛱᛵ r3) {
        this.ᛴᛱᛲᛵ = f;
        this.ᛲᛲᛸᲈ = f2;
        this.ᲁᲈᲁᛶ = r3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲁᛸᛶᛵ)) {
            return false;
        }
        ᲁᛸᛶᛵ r3 = (ᲁᛸᛶᛵ) obj;
        return Float.compare(this.ᛴᛱᛲᛵ, r3.ᛴᛱᛲᛵ) == 0 && Float.compare(this.ᛲᛲᛸᲈ, r3.ᛲᛲᛸᲈ) == 0 && this.ᲁᲈᲁᛶ.equals(r3.ᲁᲈᲁᛶ);
    }

    public final int hashCode() {
        return this.ᲁᲈᲁᛶ.hashCode() + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛲᛲᛸᲈ, Float.hashCode(this.ᛴᛱᛲᛵ) * 31, 31);
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.ᛴᛱᛲᛵ + ", fontScale=" + this.ᛲᛲᛸᲈ + ", converter=" + this.ᲁᲈᲁᛶ + ')';
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛶᛱᛳᛸ(long j) {
        if (ᛲᛴᲈᛶ.ᛶᛴᛵᲁ(ᛲᛲᛳᛸ.ᲈᛵᲇᛶ(j), 4294967296L)) {
            return this.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ(ᛲᛲᛳᛸ.ᲇᛲᛲᛳ(j));
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Only Sp can convert to Px");
        return 0.0f;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᲇᲈᛱᛵ(float f) {
        return ᛴᛸᛳᛶ.ᲁᛵᲀᛵ(4294967296L, this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ(f));
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        return this.ᛴᛱᛲᛵ;
    }
}
