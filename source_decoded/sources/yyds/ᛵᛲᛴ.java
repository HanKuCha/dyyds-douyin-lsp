package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛲᛴ {
    public static final /* synthetic */ int ᛶᛴᛵᲁ = 0;

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    static {
        ᛴᛳᛳᛵ[] r20;
        float[] fArr;
        char c;
        int i;
        float[][] fArr2 = {new float[2], new float[2]};
        int i2 = new int[2][0];
        char c2 = 5;
        char c3 = 3;
        int i3 = 1;
        if (i2 == 0) {
            c2 = 3;
        } else if (i2 == 1) {
            c2 = 1;
        } else if (i2 == 2 || i2 == 3) {
            c2 = 2;
        } else if (i2 == 4) {
            c2 = 4;
        } else if (i2 != 5) {
            c2 = 1;
        }
        float[] fArr3 = fArr2[0];
        float[] fArr4 = fArr2[1];
        int length = (fArr3.length % 2) + (fArr3.length / 2);
        ᛴᛳᛳᛵ[] r0 = new ᛴᛳᛳᛵ[length];
        int i4 = 0;
        while (i4 < length) {
            int i5 = i4 << 1;
            float f = fArr3[i5];
            int i6 = i5 + 1;
            float f2 = fArr3[i6];
            float f3 = fArr4[i5];
            float f4 = fArr4[i6];
            ᛴᛳᛳᛵ r10 = new ᛴᛳᛳᛵ((byte) 17);
            float f5 = f3 - f;
            float f6 = f4 - f2;
            if (c2 == c3 || Math.abs(f5) < 0.001f || Math.abs(f6) < 0.001f) {
                r20 = r0;
                fArr = fArr3;
                c = c2;
                i = i3;
            } else {
                float f7 = f2 - f4;
                float[] fArr5 = ᛴᛸᛳᛶ.ᛶᛴᛵᲁ;
                float fHypot = 0.0f;
                int i7 = i3;
                i = i7;
                float f8 = 0.0f;
                float f9 = f7;
                while (true) {
                    double d = (float) (((((double) i7) * 90.0d) / 90.0d) * 0.017453292519943295d);
                    c = c2;
                    float fSin = ((float) Math.sin(d)) * f5;
                    float fCos = ((float) Math.cos(d)) * f7;
                    double d2 = fSin - f8;
                    float f10 = fCos - f9;
                    r20 = r0;
                    fArr = fArr3;
                    fHypot += (float) Math.hypot(d2, f10);
                    fArr5[i7] = fHypot;
                    if (i7 == 90) {
                        break;
                    }
                    i7++;
                    f8 = fSin;
                    fArr3 = fArr;
                    r0 = r20;
                    f9 = fCos;
                    c2 = c;
                }
                int i8 = i;
                while (true) {
                    fArr5[i8] = fArr5[i8] / fHypot;
                    if (i8 == 90) {
                        break;
                    } else {
                        i8++;
                    }
                }
                for (int i9 = 0; i9 < 101; i9++) {
                    int iBinarySearch = Arrays.binarySearch(fArr5, 0, 91, i9 / 100.0f);
                    if (iBinarySearch < 0 && iBinarySearch != -1) {
                        int i10 = -iBinarySearch;
                        float f11 = fArr5[i10 - 2];
                        float f12 = fArr5[i10 - 1];
                    }
                }
            }
            r20[i4] = r10;
            i4++;
            fArr3 = fArr;
            i3 = i;
            c2 = c;
            r0 = r20;
            c3 = 3;
        }
    }
}
