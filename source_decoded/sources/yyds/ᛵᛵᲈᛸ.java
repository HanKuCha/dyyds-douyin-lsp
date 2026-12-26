package yyds;

import android.graphics.Color;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛵᲈᛸ {
    public final float ᛴᛱᛲᛵ;
    public final float ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public final float ᲇᛲᛲᛳ;
    public final float ᲇᛸᛵᛶ;
    public final float ᲈᛵᲇᛶ;

    public ᛵᛵᲈᛸ(float f, float f2, float f3, float f4, float f5, float f6) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = f3;
        this.ᛸᛲᛵᲁ = f4;
        this.ᲇᛸᛵᛶ = f5;
        this.ᛴᛱᛲᛵ = f6;
    }

    public static ᛵᛵᲈᛸ ᛶᛴᛵᲁ(int i) {
        ᛱᛷᲇ r0 = ᛱᛷᲇ.ᛷᲈᛸᲀ;
        float f = ᛸᛴᛷᛷ.ᲁᛱᲇᛳ(Color.red(i));
        float f2 = ᛸᛴᛷᛷ.ᲁᛱᲇᛳ(Color.green(i));
        float f3 = ᛸᛴᛷᛷ.ᲁᛱᲇᛳ(Color.blue(i));
        float[][] fArr = ᛸᛴᛷᛷ.ᛸᛲᛵᲁ;
        float[] fArr2 = fArr[0];
        float f4 = (fArr2[2] * f3) + (fArr2[1] * f2) + (fArr2[0] * f);
        float[] fArr3 = fArr[1];
        float f5 = (fArr3[2] * f3) + (fArr3[1] * f2) + (fArr3[0] * f);
        float[] fArr4 = fArr[2];
        float f6 = (f3 * fArr4[2]) + (f2 * fArr4[1]) + (f * fArr4[0]);
        float[][] fArr5 = ᛸᛴᛷᛷ.ᛶᛴᛵᲁ;
        float[] fArr6 = fArr5[0];
        float f7 = (fArr6[2] * f6) + (fArr6[1] * f5) + (fArr6[0] * f4);
        float[] fArr7 = fArr5[1];
        float f8 = (fArr7[2] * f6) + (fArr7[1] * f5) + (fArr7[0] * f4);
        float[] fArr8 = fArr5[2];
        float f9 = (f6 * fArr8[2]) + (f5 * fArr8[1]) + (f4 * fArr8[0]);
        float[] fArr9 = r0.ᛲᛲᛸᲈ;
        float f10 = r0.ᛸᛳᛱᛷ;
        float f11 = r0.ᛸᛲᛵᲁ;
        float f12 = r0.ᛶᛴᛵᲁ;
        float f13 = fArr9[0] * f7;
        float f14 = fArr9[1] * f8;
        float f15 = fArr9[2] * f9;
        float f16 = r0.ᲁᲈᲁᛶ;
        float fPow = (float) Math.pow(((double) (Math.abs(f13) * f16)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f14) * f16)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f15) * f16)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f13) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f14) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f15) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f17 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d)) / 11.0f;
        float f18 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f19 = fSignum2 * 20.0f;
        float f20 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f19)) / 20.0f;
        float f21 = (((fSignum * 40.0f) + f19) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f18, f17)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f22 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f21 * r0.ᲈᛵᲇᛶ) / f12, f11 * r0.ᲀᛵᛵᲁ)) * 100.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, r0.ᛴᛱᛲᛵ), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * r0.ᲇᛸᛵᛶ) * r0.ᲇᛲᛲᛳ) * ((float) Math.sqrt((f18 * f18) + (f17 * f17)))) / (f20 + 0.305f), 0.9d)) * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float f23 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f10 * fPow5 * 0.0228f) + 1.0f)) * 43.85965f;
        double d2 = f22;
        return new ᛵᛵᲈᛸ(fAtan2, fPow5, fPow4, f23, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static ᛵᛵᲈᛸ ᲈᛵᲇᛶ(float f, float f2, float f3) {
        ᛱᛷᲇ r0 = ᛱᛷᲇ.ᛷᲈᛸᲀ;
        float f4 = r0.ᛸᛲᛵᲁ;
        float f5 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((((double) (r0.ᛸᛳᛱᛷ * f2)) * 0.0228d) + 1.0d)) * 43.85965f;
        double d = (3.1415927f * f3) / 180.0f;
        return new ᛵᛵᲈᛸ(f3, f2, f, f5, fLog * ((float) Math.cos(d)), fLog * ((float) Math.sin(d)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public final int ᲇᛲᛲᛳ(ᛱᛷᲇ r20) {
        float fSqrt;
        float f = this.ᲈᛵᲇᛶ;
        double d = f;
        float f2 = this.ᲇᛲᛲᛳ;
        if (d != 0.0d) {
            double d2 = f2;
            if (d2 != 0.0d) {
                fSqrt = f / ((float) Math.sqrt(d2 / 100.0d));
            } else {
                fSqrt = 0.0f;
            }
        } else {
            fSqrt = 0.0f;
        }
        float f3 = r20.ᛴᛱᛲᛵ;
        float f4 = r20.ᲁᲈᲁᛶ;
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, f3), 0.73d), 1.1111111111111112d);
        double d3 = (this.ᛶᛴᛵᲁ * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d3) + 3.8d)) * 0.25f;
        float fPow2 = r20.ᛶᛴᛵᲁ * ((float) Math.pow(((double) f2) / 100.0d, (1.0d / ((double) r20.ᛸᛲᛵᲁ)) / ((double) r20.ᲀᛵᛵᲁ)));
        float f5 = fCos * 3846.1538f * r20.ᲇᛸᛵᛶ * r20.ᲇᛲᛲᛳ;
        float f6 = fPow2 / r20.ᲈᛵᲇᛶ;
        float fSin = (float) Math.sin(d3);
        float fCos2 = (float) Math.cos(d3);
        float f7 = (((0.305f + f6) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f5 * 23.0f)));
        float f8 = fCos2 * f7;
        float f9 = f7 * fSin;
        float f10 = f6 * 460.0f;
        float f11 = ((288.0f * f9) + ((451.0f * f8) + f10)) / 1403.0f;
        float f12 = ((f10 - (891.0f * f8)) - (261.0f * f9)) / 1403.0f;
        float f13 = ((f10 - (f8 * 220.0f)) - (f9 * 6300.0f)) / 1403.0f;
        float f14 = 100.0f / f4;
        float fSignum = Math.signum(f11) * f14 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f11)) * 27.13d) / (400.0d - ((double) Math.abs(f11)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f12) * f14 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f12)) * 27.13d) / (400.0d - ((double) Math.abs(f12)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f13) * f14 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f13)) * 27.13d) / (400.0d - ((double) Math.abs(f13)))), 2.380952380952381d));
        float[] fArr = r20.ᛲᛲᛸᲈ;
        float f15 = fSignum / fArr[0];
        float f16 = fSignum2 / fArr[1];
        float f17 = fSignum3 / fArr[2];
        float[][] fArr2 = ᛸᛴᛷᛷ.ᲈᛵᲇᛶ;
        float[] fArr3 = fArr2[0];
        float f18 = (fArr3[2] * f17) + (fArr3[1] * f16) + (fArr3[0] * f15);
        float[] fArr4 = fArr2[1];
        float f19 = (fArr4[2] * f17) + (fArr4[1] * f16) + (fArr4[0] * f15);
        float[] fArr5 = fArr2[2];
        return ᛶᛸᛴᲇ.ᛶᛴᛵᲁ(f18, f19, (f17 * fArr5[2]) + (f16 * fArr5[1]) + (f15 * fArr5[0]));
    }
}
