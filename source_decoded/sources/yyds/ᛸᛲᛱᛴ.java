package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᛱᛴ {
    public final double ᛲᛲᛸᲈ;
    public final double ᛴᛱᛲᛵ;
    public final double ᛶᛴᛵᲁ;
    public final double ᛸᛲᛵᲁ;
    public final double ᲇᛲᛲᛳ;
    public final double ᲇᛸᛵᛶ;
    public final double ᲈᛵᲇᛶ;

    public ᛸᛲᛱᛴ(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        this.ᛶᛴᛵᲁ = d;
        this.ᲈᛵᲇᛶ = d2;
        this.ᲇᛲᛲᛳ = d3;
        this.ᛸᛲᛵᲁ = d4;
        this.ᲇᛸᛵᛶ = d5;
        this.ᛴᛱᛲᛵ = d6;
        this.ᛲᛲᛸᲈ = d7;
        if (Double.isNaN(d2) || Double.isNaN(d3) || Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Parameters cannot be NaN");
            throw null;
        }
        if (d == -2.0d || d == -3.0d) {
            return;
        }
        if (d5 < 0.0d || d5 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d5);
        }
        if (d5 == 0.0d && (d2 == 0.0d || d == 0.0d)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Parameter a or g is zero, the transfer function is constant");
            throw null;
        }
        if (d5 >= 1.0d && d4 == 0.0d) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Parameter c is zero, the transfer function is constant");
            throw null;
        }
        if ((d2 == 0.0d || d == 0.0d) && d4 == 0.0d) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Parameter a or g is zero, and c is zero, the transfer function is constant");
            throw null;
        }
        if (d4 < 0.0d) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("The transfer function must be increasing");
            throw null;
        }
        if (d2 < 0.0d || d < 0.0d) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("The transfer function must be positive or increasing");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᛲᛱᛴ)) {
            return false;
        }
        ᛸᛲᛱᛴ r8 = (ᛸᛲᛱᛴ) obj;
        return Double.compare(this.ᛶᛴᛵᲁ, r8.ᛶᛴᛵᲁ) == 0 && Double.compare(this.ᲈᛵᲇᛶ, r8.ᲈᛵᲇᛶ) == 0 && Double.compare(this.ᲇᛲᛲᛳ, r8.ᲇᛲᛲᛳ) == 0 && Double.compare(this.ᛸᛲᛵᲁ, r8.ᛸᛲᛵᲁ) == 0 && Double.compare(this.ᲇᛸᛵᛶ, r8.ᲇᛸᛵᛶ) == 0 && Double.compare(this.ᛴᛱᛲᛵ, r8.ᛴᛱᛲᛵ) == 0 && Double.compare(this.ᛲᛲᛸᲈ, r8.ᛲᛲᛸᲈ) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.ᛲᛲᛸᲈ) + ((Double.hashCode(this.ᛴᛱᛲᛵ) + ((Double.hashCode(this.ᲇᛸᛵᛶ) + ((Double.hashCode(this.ᛸᛲᛵᲁ) + ((Double.hashCode(this.ᲇᛲᛲᛳ) + ((Double.hashCode(this.ᲈᛵᲇᛶ) + (Double.hashCode(this.ᛶᛴᛵᲁ) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.ᛶᛴᛵᲁ + ", a=" + this.ᲈᛵᲇᛶ + ", b=" + this.ᲇᛲᛲᛳ + ", c=" + this.ᛸᛲᛵᲁ + ", d=" + this.ᲇᛸᛵᛶ + ", e=" + this.ᛴᛱᛲᛵ + ", f=" + this.ᛲᛲᛸᲈ + ')';
    }

    public /* synthetic */ ᛸᛲᛱᛴ(double d, double d2, double d3, double d4, double d5) {
        this(d, d2, d3, d4, d5, 0.0d, 0.0d);
    }
}
