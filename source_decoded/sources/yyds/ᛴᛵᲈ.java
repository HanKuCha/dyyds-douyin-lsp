package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᲈ {
    public final double ᛶᛴᛵᲁ;
    public final ᛷᛷᲇᛵ ᲇᛲᛲᛳ;
    public final double ᲈᛵᲇᛶ;

    public ᛴᛵᲈ(double d, double d2, ᛷᛷᲇᛵ r5) {
        this.ᛶᛴᛵᲁ = d;
        this.ᲈᛵᲇᛶ = d2;
        this.ᲇᛲᛲᛳ = r5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛴᛵᲈ)) {
            return false;
        }
        ᛴᛵᲈ r5 = (ᛴᛵᲈ) obj;
        return Double.compare(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) == 0 && Double.compare(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) == 0 && this.ᲇᛲᛲᛳ.equals(r5.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        return ((Double.hashCode(this.ᲈᛵᲇᛶ) + (Double.hashCode(this.ᛶᛴᛵᲁ) * 31)) * 31) + this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ;
    }

    public final String toString() {
        return "TonalPalette(hue=" + this.ᛶᛴᛵᲁ + ", chroma=" + this.ᲈᛵᲇᛶ + ", keyColor=" + this.ᲇᛲᛲᛳ + ")";
    }
}
