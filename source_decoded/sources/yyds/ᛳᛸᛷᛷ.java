package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛸᛷᛷ {
    public final float[] ᛴᛱᛲᛵ;
    public final byte ᛶᛴᛵᲁ;
    public final float[] ᛸᛲᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public final float[] ᲇᛸᛵᛶ;
    public final ᲇᛳᛱᛲ[] ᲈᛵᲇᛶ;

    public ᛳᛸᛷᛷ() {
        byte b;
        int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(1);
        if (i == 0) {
            b = 3;
        } else {
            if (i != 1) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                throw null;
            }
            b = 2;
        }
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = new ᲇᛳᛱᛲ[20];
        this.ᛸᛲᛵᲁ = new float[20];
        this.ᲇᛸᛵᛶ = new float[20];
        this.ᛴᛱᛲᛵ = new float[3];
    }

    public final void ᛶᛴᛵᲁ(long j, float f) {
        int i = (this.ᲇᛲᛲᛳ + 1) % 20;
        this.ᲇᛲᛲᛳ = i;
        ᲇᛳᛱᛲ[] r2 = this.ᲈᛵᲇᛶ;
        ᲇᛳᛱᛲ r1 = r2[i];
        if (r1 != null) {
            r1.ᛶᛴᛵᲁ = j;
            r1.ᲈᛵᲇᛶ = f;
        } else {
            ᲇᛳᛱᛲ r3 = new ᲇᛳᛱᛲ();
            r3.ᛶᛴᛵᲁ = j;
            r3.ᲈᛵᲇᛶ = f;
            r2[i] = r3;
        }
    }

    public final float ᲈᛵᲇᛶ(float f) {
        float[] fArr;
        float[] fArr2;
        float f2;
        float f3;
        float fSignum;
        float f4 = 0.0f;
        if (f <= 0.0f) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("maximumVelocity should be a positive value. You specified=" + f);
        }
        int i = this.ᲇᛲᛲᛳ;
        ᲇᛳᛱᛲ[] r4 = this.ᲈᛵᲇᛶ;
        ᲇᛳᛱᛲ r5 = r4[i];
        if (r5 == null) {
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            int i2 = 0;
            ᲇᛳᛱᛲ r7 = r5;
            while (true) {
                ᲇᛳᛱᛲ r8 = r4[i];
                fArr = this.ᛸᛲᛵᲁ;
                fArr2 = this.ᲇᛸᛵᛶ;
                if (r8 != null) {
                    long j = r5.ᛶᛴᛵᲁ;
                    long j2 = r8.ᛶᛴᛵᲁ;
                    float f5 = j - j2;
                    f2 = f4;
                    int i3 = i;
                    float fAbs = Math.abs(j2 - r7.ᛶᛴᛵᲁ);
                    if (f5 <= 100.0f && fAbs <= 40.0f) {
                        fArr[i2] = r8.ᲈᛵᲇᛶ;
                        fArr2[i2] = -f5;
                        i = (i3 == 0 ? 20 : i3) - 1;
                        i2++;
                        if (i2 >= 20) {
                            break;
                        }
                        r7 = r8;
                        f4 = f2;
                    } else {
                        break;
                    }
                } else {
                    f2 = f4;
                    break;
                }
            }
            if (i2 >= this.ᛶᛴᛵᲁ) {
                int i4 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(1);
                if (i4 == 0) {
                    try {
                        float[] fArr3 = this.ᛴᛱᛲᛵ;
                        ᛴᛸᛳᛶ.ᲈᛶᛱᛳ(fArr2, fArr, i2, fArr3);
                        fSignum = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = f2;
                    }
                } else {
                    if (i4 != 1) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return f2;
                    }
                    int i5 = i2 - 1;
                    float f6 = fArr2[i5];
                    int i6 = i5;
                    float fAbs2 = f2;
                    while (i6 > 0) {
                        int i7 = i6 - 1;
                        float f7 = fArr2[i7];
                        if (f6 != f7) {
                            float f8 = (fArr[i6] - fArr[i7]) / (f6 - f7);
                            fAbs2 += Math.abs(f8) * (f8 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f))));
                            if (i6 == i5) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i6--;
                        f6 = f7;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f));
                }
                f3 = fSignum * 1000.0f;
            } else {
                f3 = f2;
            }
        }
        if (f3 == f2 || Float.isNaN(f3)) {
            return f2;
        }
        if (f3 <= f2) {
            float f9 = -f;
            if (f3 < f9) {
                return f9;
            }
        } else if (f3 > f) {
            f3 = f;
        }
        return f3;
    }
}
