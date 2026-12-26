package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲈᲁᛵ {
    public final double ᛶᛴᛵᲁ;
    public final double ᛸᛲᛵᲁ;
    public final double ᲇᛲᛲᛳ;
    public final double ᲈᛵᲇᛶ;

    public ᛵᲈᲁᛵ(double d, double d2, double d3, double d4) {
        this.ᛶᛴᛵᲁ = d;
        this.ᲈᛵᲇᛶ = d2;
        this.ᲇᛲᛲᛳ = d3;
        this.ᛸᛲᛵᲁ = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᲈᲁᛵ)) {
            return false;
        }
        ᛵᲈᲁᛵ r8 = (ᛵᲈᲁᛵ) obj;
        return Double.compare(this.ᛶᛴᛵᲁ, r8.ᛶᛴᛵᲁ) == 0 && Double.compare(this.ᲈᛵᲇᛶ, r8.ᲈᛵᲇᛶ) == 0 && Double.compare(this.ᲇᛲᛲᛳ, r8.ᲇᛲᛲᛳ) == 0 && Double.compare(this.ᛸᛲᛵᲁ, r8.ᛸᛲᛵᲁ) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.ᛸᛲᛵᲁ) + ((Double.hashCode(this.ᲇᛲᛲᛳ) + ((Double.hashCode(this.ᲈᛵᲇᛶ) + (Double.hashCode(this.ᛶᛴᛵᲁ) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ContrastCurve(low=" + this.ᛶᛴᛵᲁ + ", normal=" + this.ᲈᛵᲇᛶ + ", medium=" + this.ᲇᛲᛲᛳ + ", high=" + this.ᛸᛲᛵᲁ + ")";
    }

    public final double ᛶᛴᛵᲁ() {
        return (0.0d * this.ᲇᛲᛲᛳ) + (1.0d * this.ᲈᛵᲇᛶ);
    }
}
