package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛴᛲᛷ implements ᛲᛸᛸᛸ {
    public final float ᛲᛲᛸᲈ;
    public final float ᛴᛱᛲᛵ;
    public final float ᛸᛳᛱᛷ;
    public final float ᲁᲈᲁᛶ;

    public ᲁᛴᛲᛷ(float f, float f2) {
        this.ᛴᛱᛲᛵ = f;
        this.ᛲᛲᛸᲈ = f2;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            ᛴᲀᛵᛶ.ᛶᛴᛵᲁ("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f + ", 0.0, " + f2 + ", 1.0.");
        }
        float[] fArr = new float[5];
        double d = -Math.sqrt(9.0d);
        int i = ᛷᛴᛱᲀ.ᛶᛲᲈᲈ((float) ((-(d + 3.0d)) / (-6.0d)), fArr, 0);
        int i2 = ᛷᛴᛱᲀ.ᛶᛲᲈᲈ((float) ((d - 3.0d) / (-6.0d)), fArr, i) + i;
        if (i2 > 1) {
            float f3 = fArr[0];
            float f4 = fArr[1];
            if (f3 > f4) {
                fArr[0] = f4;
                fArr[1] = f3;
            } else if (f3 == f4) {
                i2--;
            }
        }
        int i3 = ᛷᛴᛱᲀ.ᛶᛲᲈᲈ(0.5f, fArr, i2) + i2;
        float fMax = 1.0f;
        float fMin = 0.0f;
        for (int i4 = 0; i4 < i3; i4++) {
            float f5 = fArr[i4];
            float f6 = ((((((-2.0f) * f5) + 3.0f) * f5) + 0.0f) * f5) + 0.0f;
            fMin = Math.min(fMin, f6);
            fMax = Math.max(fMax, f6);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
        this.ᲁᲈᲁᛶ = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        this.ᛸᛳᛱᛷ = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᲁᛴᛲᛷ)) {
            return false;
        }
        ᲁᛴᛲᛷ r3 = (ᲁᛴᛲᛷ) obj;
        return this.ᛴᛱᛲᛵ == r3.ᛴᛱᛲᛵ && this.ᛲᛲᛸᲈ == r3.ᛲᛲᛸᲈ;
    }

    public final int hashCode() {
        return ((Float.hashCode(this.ᛲᛲᛸᲈ) + (Float.hashCode(this.ᛴᛱᛲᛵ) * 961)) * 31) + 1065353216;
    }

    public final String toString() {
        return "CubicBezierEasing(a=" + this.ᛴᛱᛲᛵ + ", b=0.0, c=" + this.ᛲᛲᛸᲈ + ", d=1.0)";
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0227 A[PHI: r3
  0x0227: PHI (r3v25 float) = (r3v5 float), (r3v12 float), (r3v18 float), (r3v29 float), (r3v35 float) binds: [B:120:0x0225, B:110:0x01f7, B:86:0x01af, B:43:0x00da, B:20:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x0187 A[PHI: r12
  0x0187: PHI (r12v26 float) = (r12v25 float), (r12v37 float) binds: [B:64:0x0157, B:76:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // yyds.ᛲᛸᛸᛸ
    public final float ᲇᛲᛲᛳ(float f) {
        float f2;
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float fMax = Math.max(f, 1.1920929E-7f);
        float f3 = 0.0f - fMax;
        float f4 = this.ᛴᛱᛲᛵ;
        float f5 = f4 - fMax;
        float f6 = this.ᛲᛲᛸᲈ;
        float f7 = f6 - fMax;
        double d = f3;
        double d2 = ((d - (((double) f5) * 2.0d)) + ((double) f7)) * 3.0d;
        double d3 = ((double) (f5 - f3)) * 3.0d;
        double d4 = (((double) (f5 - f7)) * 3.0d) + ((double) (-f3)) + ((double) (1.0f - fMax));
        float f8 = Float.NaN;
        if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
            double d5 = d2 / d4;
            double d6 = d3 / d4;
            double d7 = d / d4;
            double d8 = ((d6 * 3.0d) - (d5 * d5)) / 9.0d;
            double d9 = ((d7 * 27.0d) + ((((2.0d * d5) * d5) * d5) - ((9.0d * d5) * d6))) / 54.0d;
            double d10 = d8 * d8 * d8;
            double d11 = (d9 * d9) + d10;
            double d12 = d5 / 3.0d;
            if (d11 < 0.0d) {
                double dSqrt = Math.sqrt(-d10);
                double d13 = (-d9) / dSqrt;
                if (d13 < -1.0d) {
                    d13 = -1.0d;
                }
                if (d13 > 1.0d) {
                    d13 = 1.0d;
                }
                double dAcos = Math.acos(d13);
                double d14 = ᛸᲁᲇᛱ.ᛸᛳᛱᛷ((float) dSqrt) * 2.0f;
                float fCos = (float) ((Math.cos(dAcos / 3.0d) * d14) - d12);
                float f9 = fCos < 0.0f ? 0.0f : fCos;
                if (f9 > 1.0f) {
                    f9 = 1.0f;
                }
                if (Math.abs(f9 - fCos) > 1.05E-6f) {
                    f9 = Float.NaN;
                }
                if (Float.isNaN(f9)) {
                    float fCos2 = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * d14) - d12);
                    f9 = fCos2 < 0.0f ? 0.0f : fCos2;
                    if (f9 > 1.0f) {
                        f9 = 1.0f;
                    }
                    if (Math.abs(f9 - fCos2) > 1.05E-6f) {
                        f9 = Float.NaN;
                    }
                    if (Float.isNaN(f9)) {
                        float fCos3 = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * d14) - d12);
                        f2 = fCos3 < 0.0f ? 0.0f : fCos3;
                        if (f2 > 1.0f) {
                            f2 = 1.0f;
                        }
                        if (Math.abs(f2 - fCos3) <= 1.05E-6f) {
                            f8 = f2;
                        }
                    } else {
                        f8 = f9;
                    }
                } else {
                    f8 = f9;
                }
            } else if (d11 == 0.0d) {
                float f10 = -ᛸᲁᲇᛱ.ᛸᛳᛱᛷ((float) d9);
                float f11 = (float) d12;
                float f12 = (2.0f * f10) - f11;
                float f13 = f12 < 0.0f ? 0.0f : f12;
                if (f13 > 1.0f) {
                    f13 = 1.0f;
                }
                if (Math.abs(f13 - f12) > 1.05E-6f) {
                    f13 = Float.NaN;
                }
                if (Float.isNaN(f13)) {
                    float f14 = (-f10) - f11;
                    f2 = f14 < 0.0f ? 0.0f : f14;
                    if (f2 > 1.0f) {
                        f2 = 1.0f;
                    }
                    if (Math.abs(f2 - f14) <= 1.05E-6f) {
                        f8 = f2;
                    }
                } else {
                    f8 = f13;
                }
            } else {
                double dSqrt2 = Math.sqrt(d11);
                float f15 = (float) (((double) (ᛸᲁᲇᛱ.ᛸᛳᛱᛷ((float) ((-d9) + dSqrt2)) - ᛸᲁᲇᛱ.ᛸᛳᛱᛷ((float) (d9 + dSqrt2)))) - d12);
                f2 = f15 < 0.0f ? 0.0f : f15;
                if (f2 > 1.0f) {
                    f2 = 1.0f;
                }
                if (Math.abs(f2 - f15) <= 1.05E-6f) {
                    f8 = f2;
                }
            }
        } else if (Math.abs(d2 - 0.0d) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d3 * d3) - ((4.0d * d2) * d));
            double d15 = d2 * 2.0d;
            float f16 = (float) ((dSqrt3 - d3) / d15);
            float f17 = f16 < 0.0f ? 0.0f : f16;
            if (f17 > 1.0f) {
                f17 = 1.0f;
            }
            if (Math.abs(f17 - f16) > 1.05E-6f) {
                f17 = Float.NaN;
            }
            if (Float.isNaN(f17)) {
                float f18 = (float) (((-d3) - dSqrt3) / d15);
                f2 = f18 < 0.0f ? 0.0f : f18;
                if (f2 > 1.0f) {
                    f2 = 1.0f;
                }
                if (Math.abs(f2 - f18) <= 1.05E-6f) {
                    f8 = f2;
                }
            } else {
                f8 = f17;
            }
        } else if (Math.abs(d3 - 0.0d) >= 1.0E-7d) {
            float f19 = (float) ((-d) / d3);
            f2 = f19 < 0.0f ? 0.0f : f19;
            if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            if (Math.abs(f2 - f19) <= 1.05E-6f) {
                f8 = f2;
            }
        }
        if (!Float.isNaN(f8)) {
            float f20 = (((((-0.6666666f) * f8) + 1.0f) * f8) + 0.0f) * 3.0f * f8;
            float f21 = this.ᲁᲈᲁᛶ;
            if (f20 < f21) {
                f20 = f21;
            }
            float f22 = this.ᛸᛳᛱᛷ;
            return f20 > f22 ? f22 : f20;
        }
        throw new IllegalArgumentException("The cubic curve with parameters (" + f4 + ", 0.0, " + f6 + ", 1.0) has no solution at " + f);
    }
}
