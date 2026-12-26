package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛷᲇ {
    public static final ᛱᛷᲇ ᛷᲈᛸᲀ;
    public final float[] ᛲᛲᛸᲈ;
    public final float ᛴᛱᛲᛵ;
    public final float ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public final float ᛸᛳᛱᛷ;
    public final float ᲀᛵᛵᲁ;
    public final float ᲁᲈᲁᛶ;
    public final float ᲇᛲᛲᛳ;
    public final float ᲇᛸᛵᛶ;
    public final float ᲈᛵᲇᛶ;

    static {
        float[] fArr = ᛸᛴᛷᛷ.ᲇᛲᛲᛳ;
        float f = (float) ((((double) ᛸᛴᛷᛷ.ᲇᲀᛴᛸ()) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = ᛸᛴᛷᛷ.ᛶᛴᛵᲁ;
        float f2 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f3 = fArr3[0] * f2;
        float f4 = fArr[1];
        float f5 = (fArr3[1] * f4) + f3;
        float f6 = fArr[2];
        float f7 = (fArr3[2] * f6) + f5;
        float[] fArr4 = fArr2[1];
        float f8 = (fArr4[2] * f6) + (fArr4[1] * f4) + (fArr4[0] * f2);
        float[] fArr5 = fArr2[2];
        float f9 = (f6 * fArr5[2]) + (f4 * fArr5[1]) + (f2 * fArr5[0]);
        float fExp = (1.0f - (((float) Math.exp(((-f) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d = fExp;
        if (d > 1.0d) {
            fExp = 1.0f;
        } else if (d < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f7) * fExp) + 1.0f) - fExp, (((100.0f / f8) * fExp) + 1.0f) - fExp, (((100.0f / f9) * fExp) + 1.0f) - fExp};
        float f10 = 1.0f / ((5.0f * f) + 1.0f);
        float f11 = f10 * f10 * f10 * f10;
        float f12 = 1.0f - f11;
        float fCbrt = (0.1f * f12 * f12 * ((float) Math.cbrt(((double) f) * 5.0d))) + (f11 * f);
        float f13 = ᛸᛴᛷᛷ.ᲇᲀᛴᛸ() / fArr[1];
        double d2 = f13;
        float fSqrt = ((float) Math.sqrt(d2)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d2, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f7)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f8)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f9)) / 100.0d, 0.42d)};
        float f14 = fArr7[0];
        float f15 = (f14 * 400.0f) / (f14 + 27.13f);
        float f16 = fArr7[1];
        float f17 = (f16 * 400.0f) / (f16 + 27.13f);
        float f18 = fArr7[2];
        float[] fArr8 = {f15, f17, (400.0f * f18) / (f18 + 27.13f)};
        ᛷᲈᛸᲀ = new ᛱᛷᲇ(f13, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * fPow, fPow, fPow, 0.69f, 1.0f, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public ᛱᛷᲇ(float f, float f2, float f3, float f4, float f5, float f6, float[] fArr, float f7, float f8, float f9) {
        this.ᛴᛱᛲᛵ = f;
        this.ᛶᛴᛵᲁ = f2;
        this.ᲈᛵᲇᛶ = f3;
        this.ᲇᛲᛲᛳ = f4;
        this.ᛸᛲᛵᲁ = f5;
        this.ᲇᛸᛵᛶ = f6;
        this.ᛲᛲᛸᲈ = fArr;
        this.ᲁᲈᲁᛶ = f7;
        this.ᛸᛳᛱᛷ = f8;
        this.ᲀᛵᛵᲁ = f9;
    }
}
