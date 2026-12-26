package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛳᛱ {
    public static final ᲁᛳᛱ ᲇᛲᛲᛳ = new ᲁᛳᛱ(1.0f, 0.0f);
    public final float ᛶᛴᛵᲁ;
    public final float ᲈᛵᲇᛶ;

    public ᲁᛳᛱ(float f, float f2) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲁᛳᛱ)) {
            return false;
        }
        ᲁᛳᛱ r5 = (ᲁᛳᛱ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲈᛵᲇᛶ) + (Float.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", skewX=");
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}
