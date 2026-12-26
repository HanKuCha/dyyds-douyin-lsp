package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛷᲇᛵ {
    public final int ᛶᛴᛵᲁ;
    public final double ᛸᛲᛵᲁ;
    public final double ᲇᛲᛲᛳ;
    public final double ᲈᛵᲇᛶ;

    public ᛷᛷᲇᛵ(int i) {
        this.ᛶᛴᛵᲁ = i;
        ᛷᛳᛲᛱ r2 = ᛷᛳᛲᛱ.ᲀᛵᛵᲁ;
        int i2 = i & 255;
        double d = ᛳᛴᛱᛸ.ᛸᛳᛶᲁ((16711680 & i) >> 16);
        double d2 = ᛳᛴᛱᛸ.ᛸᛳᛶᲁ((65280 & i) >> 8);
        double d3 = ᛳᛴᛱᛸ.ᛸᛳᛶᲁ(i2);
        double d4 = (0.18051042d * d3) + (0.35762064d * d2) + (0.41233895d * d);
        double d5 = (0.0722d * d3) + (0.7152d * d2) + (0.2126d * d);
        double d6 = (d3 * 0.95034478d) + (d2 * 0.11916382d) + (d * 0.01932141d);
        double d7 = r2.ᲇᛸᛵᛶ;
        double d8 = r2.ᲈᛵᲇᛶ;
        double[][] dArr = ᛸᲁᲇᛱ.ᛶᛴᛵᲁ;
        double[] dArr2 = dArr[0];
        double d9 = (dArr2[2] * d6) + (dArr2[1] * d5) + (dArr2[0] * d4);
        double[] dArr3 = dArr[1];
        double d10 = (dArr3[2] * d6) + (dArr3[1] * d5) + (dArr3[0] * d4);
        double[] dArr4 = dArr[2];
        double d11 = (d6 * dArr4[2]) + (d5 * dArr4[1]) + (d4 * dArr4[0]);
        double[] dArr5 = r2.ᛲᛲᛸᲈ;
        double d12 = dArr5[0] * d9;
        double d13 = dArr5[1] * d10;
        double d14 = dArr5[2] * d11;
        double d15 = r2.ᲁᲈᲁᛶ;
        double dPow = Math.pow((Math.abs(d12) * d15) / 100.0d, 0.42d);
        double dPow2 = Math.pow((Math.abs(d13) * d15) / 100.0d, 0.42d);
        double dPow3 = Math.pow((Math.abs(d14) * d15) / 100.0d, 0.42d);
        double d16 = ((((double) (d12 < 0.0d ? -1 : d12 == 0.0d ? 0 : 1)) * 400.0d) * dPow) / (dPow + 27.13d);
        double d17 = ((((double) (d13 < 0.0d ? -1 : d13 == 0.0d ? 0 : 1)) * 400.0d) * dPow2) / (dPow2 + 27.13d);
        double d18 = ((((double) (d14 >= 0.0d ? d14 == 0.0d ? 0 : 1 : -1)) * 400.0d) * dPow3) / (dPow3 + 27.13d);
        double d19 = ((((-12.0d) * d17) + (d16 * 11.0d)) + d18) / 11.0d;
        double d20 = ((d16 + d17) - (d18 * 2.0d)) / 9.0d;
        double d21 = d17 * 20.0d;
        double d22 = ((21.0d * d18) + ((d16 * 20.0d) + d21)) / 20.0d;
        double d23 = (((d16 * 40.0d) + d21) + d18) / 20.0d;
        double dAtan2 = (Math.atan2(d20, d19) * 57.29577951308232d) % 360.0d;
        dAtan2 = dAtan2 < 0.0d ? dAtan2 + 360.0d : dAtan2;
        double dSqrt = Math.sqrt((Math.pow((d23 * r2.ᲇᛲᛲᛳ) / d8, r2.ᛸᛳᛱᛷ * d7) * 100.0d) / 100.0d) * Math.pow((Math.hypot(d19, d20) * (((((Math.cos(((dAtan2 < 20.14d ? dAtan2 + 360.0d : dAtan2) * 0.017453292519943295d) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * r2.ᛴᛱᛲᛵ) * r2.ᛸᛲᛵᲁ)) / (d22 + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, r2.ᛶᛴᛵᲁ), 0.73d);
        this.ᲈᛵᲇᛶ = dAtan2;
        this.ᲇᛲᛲᛳ = dSqrt;
        this.ᛸᛲᛵᲁ = (ᛳᛴᛱᛸ.ᲇᲈᛱᛵ(ᛸᛴᛷᛷ.ᛲᛴᲁᛷ(new double[]{ᛳᛴᛱᛸ.ᛸᛳᛶᲁ((i >> 16) & 255), ᛳᛴᛱᛸ.ᛸᛳᛶᲁ((i >> 8) & 255), ᛳᛴᛱᛸ.ᛸᛳᛶᲁ(i2)}, ᛳᛴᛱᛸ.ᛶᛴᛵᲁ)[1] / 100.0d) * 116.0d) - 16.0d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ᛷᛷᲇᛵ) && this.ᛶᛴᛵᲁ == ((ᛷᛷᲇᛵ) obj).ᛶᛴᛵᲁ;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ;
    }

    public final String toString() {
        return ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Hct(argb=", this.ᛶᛴᛵᲁ, ")");
    }

    public final boolean ᛶᛴᛵᲁ() {
        double d = this.ᲈᛵᲇᛶ;
        return d >= 170.0d && d < 207.0d;
    }

    public final boolean ᲈᛵᲇᛶ() {
        double d = this.ᲈᛵᲇᛶ;
        return d >= 105.0d && d < 125.0d;
    }
}
