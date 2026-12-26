package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛳᛲᛱ {
    public static final ᛷᛳᛲᛱ ᲀᛵᛵᲁ;
    public final double[] ᛲᛲᛸᲈ;
    public final double ᛴᛱᛲᛵ;
    public final double ᛶᛴᛵᲁ;
    public final double ᛸᛲᛵᲁ;
    public final double ᛸᛳᛱᛷ;
    public final double ᲁᲈᲁᛶ;
    public final double ᲇᛲᛲᛳ;
    public final double ᲇᛸᛵᛶ;
    public final double ᲈᛵᲇᛶ;

    static {
        double[] dArr = ᛳᛴᛱᛸ.ᲈᛵᲇᛶ;
        double[][] dArr2 = ᛸᲁᲇᛱ.ᛶᛴᛵᲁ;
        double d = dArr[0];
        double[] dArr3 = dArr2[0];
        double d2 = dArr3[0] * d;
        double d3 = dArr[1];
        double d4 = (dArr3[1] * d3) + d2;
        double d5 = dArr[2];
        double d6 = (dArr3[2] * d5) + d4;
        double[] dArr4 = dArr2[1];
        double d7 = (dArr4[2] * d5) + (dArr4[1] * d3) + (dArr4[0] * d);
        double[] dArr5 = dArr2[2];
        double d8 = (d5 * dArr5[2]) + (d3 * dArr5[1]) + (d * dArr5[0]);
        double d9 = ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(0.8450896328492113d, 0.0d, 1.0d);
        double[] dArr6 = {(((100.0d / d6) * d9) + 1.0d) - d9, (((100.0d / d7) * d9) + 1.0d) - d9, (((100.0d / d8) * d9) + 1.0d) - d9};
        double d10 = 18.418651851244416d / dArr[1];
        double dSqrt = Math.sqrt(d10) + 1.48d;
        double dPow = 0.725d / Math.pow(d10, 0.2d);
        double[] dArr7 = {Math.pow(((dArr6[0] * 0.3884814537800353d) * d6) / 100.0d, 0.42d), Math.pow(((dArr6[1] * 0.3884814537800353d) * d7) / 100.0d, 0.42d), Math.pow(((dArr6[2] * 0.3884814537800353d) * d8) / 100.0d, 0.42d)};
        double d11 = dArr7[0];
        double d12 = (d11 * 400.0d) / (d11 + 27.13d);
        double d13 = dArr7[1];
        double d14 = (d13 * 400.0d) / (d13 + 27.13d);
        double d15 = dArr7[2];
        double[] dArr8 = {d12, d14, (400.0d * d15) / (d15 + 27.13d)};
        ᲀᛵᛵᲁ = new ᛷᛳᛲᛱ(d10, ((dArr8[2] * 0.05d) + (dArr8[0] * 2.0d) + dArr8[1]) * dPow, dPow, dPow, 0.69d, 1.0d, dArr6, 0.3884814537800353d, Math.pow(0.3884814537800353d, 0.25d), dSqrt);
    }

    public ᛷᛳᛲᛱ(double d, double d2, double d3, double d4, double d5, double d6, double[] dArr, double d7, double d8, double d9) {
        this.ᛶᛴᛵᲁ = d;
        this.ᲈᛵᲇᛶ = d2;
        this.ᲇᛲᛲᛳ = d3;
        this.ᛸᛲᛵᲁ = d4;
        this.ᲇᛸᛵᛶ = d5;
        this.ᛴᛱᛲᛵ = d6;
        this.ᛲᛲᛸᲈ = dArr;
        this.ᲁᲈᲁᛶ = d7;
        this.ᛸᛳᛱᛷ = d9;
    }
}
