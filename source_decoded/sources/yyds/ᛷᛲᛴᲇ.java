package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᛴᲇ implements ᛵᲇᛳᲀ {
    public final float ᛲᛲᛸᲈ;
    public final float ᛴᛱᛲᛵ;

    public ᛷᛲᛴᲇ(float f, float f2) {
        this.ᛴᛱᛲᛵ = f;
        this.ᛲᛲᛸᲈ = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᛲᛴᲇ)) {
            return false;
        }
        ᛷᛲᛴᲇ r5 = (ᛷᛲᛴᲇ) obj;
        return Float.compare(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ) == 0 && Float.compare(this.ᛲᛲᛸᲈ, r5.ᛲᛲᛸᲈ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛲᛲᛸᲈ) + (Float.hashCode(this.ᛴᛱᛲᛵ) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(", fontScale=");
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᛲᛲᛸᲈ, ')');
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        return this.ᛴᛱᛲᛵ;
    }
}
