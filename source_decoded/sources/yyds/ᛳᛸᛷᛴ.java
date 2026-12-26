package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛸᛷᛴ {
    public final float ᛶᛴᛵᲁ;
    public final float ᲈᛵᲇᛶ;

    public ᛳᛸᛷᛴ(float f, float f2) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᛸᛷᛴ)) {
            return false;
        }
        ᛳᛸᛷᛴ r5 = (ᛳᛸᛷᛴ) obj;
        return Float.compare(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) == 0 && Float.compare(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲈᛵᲇᛶ) + (Float.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", verticalBias=");
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public final long ᛶᛴᛵᲁ(long j, long j2, ᲀᲈᲈᲁ r10) {
        float f = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f2 = (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        ᲀᲈᲈᲁ r7 = ᲀᲈᲈᲁ.ᛴᛱᛲᛵ;
        float f3 = this.ᛶᛴᛵᲁ;
        if (r10 != r7) {
            f3 *= -1.0f;
        }
        return (((long) Math.round((f3 + 1.0f) * f)) << 32) | (((long) Math.round((1.0f + this.ᲈᛵᲇᛶ) * f2)) & 4294967295L);
    }
}
