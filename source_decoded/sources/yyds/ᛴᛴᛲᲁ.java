package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᛲᲁ {
    public float ᛶᛴᛵᲁ;
    public float ᲇᛲᛲᛳ;
    public double ᲈᛵᲇᛶ;

    public final long ᛶᛴᛵᲁ(float f, float f2, long j) {
        double dSin;
        double dCos;
        double dExp;
        double dExp2;
        float f3 = f - this.ᛶᛴᛵᲁ;
        double d = j / 1000.0d;
        float f4 = this.ᲇᛲᛲᛳ;
        double d2 = ((double) f4) * ((double) f4);
        double d3 = this.ᲈᛵᲇᛶ;
        double d4 = ((double) (-f4)) * d3;
        if (f4 <= 1.0f) {
            if (f4 == 1.0f) {
                double d5 = f3;
                double d6 = (d3 * d5) + ((double) f2);
                double d7 = (-d3) * d;
                double d8 = (d * d6) + d5;
                dSin = Math.exp(d7) * d8;
                dExp = Math.exp(d7) * d8 * (-this.ᲈᛵᲇᛶ);
                dExp2 = Math.exp(d7) * d6;
            } else {
                double dSqrt = Math.sqrt(1.0d - d2) * d3;
                double d9 = f3;
                double d10 = (((-d4) * d9) + ((double) f2)) * (1.0d / dSqrt);
                double d11 = dSqrt * d;
                double d12 = d * d4;
                dSin = ((Math.sin(d11) * d10) + (Math.cos(d11) * d9)) * Math.exp(d12);
                dCos = (((Math.cos(d11) * dSqrt * d10) + (Math.sin(d11) * (-dSqrt) * d9)) * Math.exp(d12)) + (d4 * dSin);
            }
            return (((long) Float.floatToRawIntBits((float) (dSin + ((double) this.ᛶᛴᛵᲁ)))) << 32) | (((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L);
        }
        double dSqrt2 = Math.sqrt(d2 - 1.0d) * d3;
        double d13 = d4 + dSqrt2;
        double d14 = d4 - dSqrt2;
        double d15 = f3;
        double d16 = ((d14 * d15) - ((double) f2)) / (d14 - d13);
        double d17 = d15 - d16;
        double d18 = d14 * d;
        double d19 = d * d13;
        dSin = (Math.exp(d19) * d16) + (Math.exp(d18) * d17);
        dExp = Math.exp(d18) * d17 * d14;
        dExp2 = Math.exp(d19) * d16 * d13;
        dCos = dExp2 + dExp;
        return (((long) Float.floatToRawIntBits((float) (dSin + ((double) this.ᛶᛴᛵᲁ)))) << 32) | (((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L);
    }
}
