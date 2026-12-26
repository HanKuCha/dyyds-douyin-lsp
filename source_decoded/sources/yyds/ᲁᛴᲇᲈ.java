package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛴᲇᲈ extends ᛶᛵᛴᲀ {
    public static final ᛶᲀᲁᛲ ᲇᲈᛱᛵ = new ᛶᲀᲁᛲ();
    public final ᛸᛲᛱᛴ ᛲᛲᛸᲈ;
    public final boolean ᛲᛴᲁᛷ;
    public final float ᛴᛱᛲᛵ;
    public final ᛳᛵᲇᛳ ᛶᛲᲁᲀ;
    public final ᛳᛵᲇᛳ ᛷᲈᛸᲀ;
    public final ᛴᲀᲁᛸ ᛸᛲᛵᲁ;
    public final float[] ᛸᛳᛱᛷ;
    public final float[] ᲀᛵᛵᲁ;
    public final ᲁᲁᛵᛸ ᲁᛱᲇᛳ;
    public final ᲁᲁᛵᛸ ᲁᲈᛳᛸ;
    public final float[] ᲁᲈᲁᛶ;
    public final float ᲇᛸᛵᛶ;

    /* JADX WARN: Code duplicated, block: B:42:0x0185  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    public ᲁᛴᲇᲈ(String str, float[] fArr, ᛴᲀᲁᛸ r38, float[] fArr2, ᛳᛵᲇᛳ r40, ᛳᛵᲇᛳ r41, float f, float f2, ᛸᛲᛱᛴ r44, int i) {
        boolean z;
        float f3;
        float[] fArr3;
        boolean z2;
        ᲁᛴᲇᲈ r1;
        double d;
        super(12884901888L, str, i);
        this.ᛸᛲᛵᲁ = r38;
        this.ᲇᛸᛵᛶ = f;
        this.ᛴᛱᛲᛵ = f2;
        this.ᛲᛲᛸᲈ = r44;
        this.ᛷᲈᛸᲀ = r40;
        this.ᲁᲈᛳᛸ = new ᲁᲁᛵᛸ(this, (byte) 0);
        this.ᛶᛲᲁᲀ = r41;
        this.ᲁᛱᲇᛳ = new ᲁᲁᛵᛸ(this, (byte) 1);
        if (fArr.length != 6 && fArr.length != 9) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
            throw null;
        }
        if (f >= f2) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
        }
        float[] fArr4 = new float[6];
        if (fArr.length == 9) {
            float f4 = fArr[0];
            float f5 = fArr[1];
            float f6 = f4 + f5 + fArr[2];
            fArr4[0] = f4 / f6;
            fArr4[1] = f5 / f6;
            float f7 = fArr[3];
            float f8 = fArr[4];
            float f9 = f7 + f8 + fArr[5];
            fArr4[2] = f7 / f9;
            fArr4[3] = f8 / f9;
            float f10 = fArr[6];
            float f11 = fArr[7];
            float f12 = f10 + f11 + fArr[8];
            fArr4[4] = f10 / f12;
            fArr4[5] = f11 / f12;
        } else {
            System.arraycopy(fArr, 0, fArr4, 0, 6);
        }
        this.ᲁᲈᲁᛶ = fArr4;
        if (fArr2 == null) {
            float f13 = fArr4[0];
            float f14 = fArr4[1];
            float f15 = fArr4[2];
            float f16 = fArr4[3];
            float f17 = fArr4[4];
            float f18 = fArr4[5];
            f3 = 1.0f;
            float f19 = r38.ᛶᛴᛵᲁ;
            z = false;
            float f20 = r38.ᲈᛵᲇᛶ;
            float f21 = 1.0f - f13;
            float f22 = f21 / f14;
            float f23 = 1.0f - f15;
            float f24 = 1.0f - f17;
            float f25 = (1.0f - f19) / f20;
            float f26 = f13 / f14;
            float f27 = (f15 / f16) - f26;
            float f28 = (f19 / f20) - f26;
            float f29 = (f23 / f16) - f22;
            float f30 = (f17 / f18) - f26;
            float f31 = (((f25 - f22) * f27) - (f28 * f29)) / ((((f24 / f18) - f22) * f27) - (f29 * f30));
            float f32 = (f28 - (f30 * f31)) / f27;
            float f33 = (1.0f - f32) - f31;
            float f34 = f33 / f14;
            float f35 = f32 / f16;
            float f36 = f31 / f18;
            fArr3 = new float[]{f13 * f34, f33, (f21 - f14) * f34, f15 * f35, f32, (f23 - f16) * f35, f17 * f36, f31, (f24 - f18) * f36};
            this.ᛸᛳᛱᛷ = fArr3;
        } else {
            z = false;
            f3 = 1.0f;
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.ᛸᛳᛱᛷ = fArr2;
            fArr3 = fArr2;
        }
        this.ᲀᛵᛵᲁ = ᲀᛷᛷᛱ.ᛳᲈᲁᛲ(fArr3);
        float f37 = ᛱᛶᲀᲁ.ᲇᛲᛲᛳ(fArr4);
        float[] fArr5 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
        if (f37 / ᛱᛶᲀᲁ.ᲇᛲᛲᛳ(ᲇᛲᲀᲇ.ᲈᛵᲇᛶ) > 0.9f) {
            float[] fArr6 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
        }
        if (i == 0) {
            z2 = true;
        } else {
            float[] fArr7 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
            if (fArr4 != fArr7) {
                ?? r3 = z;
                while (true) {
                    if (r3 < 6) {
                        if (Float.compare(fArr4[r3], fArr7[r3]) == 0 || Math.abs(fArr4[r3] - fArr7[r3]) <= 0.001f) {
                            r3++;
                        }
                    } else if (ᲀᛷᛷᛱ.ᛶᛲᲁᲀ(r38, ᲈᲀᛳᛷ.ᲀᛵᛵᲁ) && f == 0.0f && f2 == f3) {
                        float[] fArr8 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                        r1 = ᲇᛲᲀᲇ.ᲇᛸᛵᛶ;
                        d = 0.0d;
                        while (true) {
                            if (d <= 1.0d) {
                                z2 = true;
                            } else if (Math.abs(r40.ᛶᛴᛵᲁ(d) - r1.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ(d)) > 0.001d && Math.abs(r41.ᛶᛴᛵᲁ(d) - r1.ᛶᛲᲁᲀ.ᛶᛴᛵᲁ(d)) <= 0.001d) {
                                d += 0.00392156862745098d;
                            }
                        }
                    }
                }
            } else if (ᲀᛷᛷᛱ.ᛶᛲᲁᲀ(r38, ᲈᲀᛳᛷ.ᲀᛵᛵᲁ)) {
                float[] fArr9 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                r1 = ᲇᛲᲀᲇ.ᲇᛸᛵᛶ;
                d = 0.0d;
                while (true) {
                    if (d <= 1.0d) {
                        z2 = true;
                    } else if (Math.abs(r40.ᛶᛴᛵᲁ(d) - r1.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ(d)) > 0.001d) {
                    }
                    d += 0.00392156862745098d;
                }
            }
            z2 = z;
        }
        this.ᛲᛴᲁᛷ = z2;
    }

    @Override // yyds.ᛶᛵᛴᲀ
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ᲁᛴᲇᲈ.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        ᲁᛴᲇᲈ r5 = (ᲁᛴᲇᲈ) obj;
        if (Float.compare(r5.ᲇᛸᛵᛶ, this.ᲇᛸᛵᛶ) != 0 || Float.compare(r5.ᛴᛱᛲᛵ, this.ᛴᛱᛲᛵ) != 0 || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) || !Arrays.equals(this.ᲁᲈᲁᛶ, r5.ᲁᲈᲁᛶ)) {
            return false;
        }
        ᛸᛲᛱᛴ r2 = r5.ᛲᛲᛸᲈ;
        ᛸᛲᛱᛴ r3 = this.ᛲᛲᛸᲈ;
        if (r3 != null) {
            return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3, r2);
        }
        if (r2 == null) {
            return true;
        }
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ, r5.ᛷᲈᛸᲀ)) {
            return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛲᲁᲀ, r5.ᛶᛲᲁᲀ);
        }
        return false;
    }

    @Override // yyds.ᛶᛵᛴᲀ
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.ᲁᲈᲁᛶ) + ((this.ᛸᛲᛵᲁ.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.ᲇᛸᛵᛶ;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.ᛴᛱᛲᛵ;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        ᛸᛲᛱᛴ r1 = this.ᛲᛲᛸᲈ;
        int iHashCode2 = iFloatToIntBits2 + (r1 != null ? r1.hashCode() : 0);
        if (r1 != null) {
            return iHashCode2;
        }
        return this.ᛶᛲᲁᲀ.hashCode() + ((this.ᛷᲈᛸᲀ.hashCode() + (iHashCode2 * 31)) * 31);
    }

    @Override // yyds.ᛶᛵᛴᲀ
    public final long ᛴᛱᛲᛵ(float f, float f2, float f3, float f4, ᛶᛵᛴᲀ r9) {
        float[] fArr = this.ᲀᛵᛵᲁ;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        ᲁᲁᛵᛸ r4 = this.ᲁᲈᛳᛸ;
        return ᛴᛸᛳᛶ.ᛶᛴᛵᲁ((float) r4.ᛶᛴᛵᲁ(f5), (float) r4.ᛶᛴᛵᲁ(f6), (float) r4.ᛶᛴᛵᲁ(f7), f4, r9);
    }

    @Override // yyds.ᛶᛵᛴᲀ
    public final float ᛶᛴᛵᲁ(int i) {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛶᛵᛴᲀ
    public final long ᛸᛲᛵᲁ(float f, float f2, float f3) {
        double d = f;
        ᲁᲁᛵᛸ r5 = this.ᲁᛱᲇᛳ;
        float f4 = (float) r5.ᛶᛴᛵᲁ(d);
        float f5 = (float) r5.ᛶᛴᛵᲁ(f2);
        float f6 = (float) r5.ᛶᛴᛵᲁ(f3);
        float[] fArr = this.ᛸᛳᛱᛷ;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits((fArr[6] * f6) + ((fArr[3] * f5) + (fArr[0] * f4)))) << 32) | (((long) Float.floatToRawIntBits((fArr[7] * f6) + (fArr[4] * f5) + (fArr[1] * f4))) & 4294967295L);
    }

    @Override // yyds.ᛶᛵᛴᲀ
    public final boolean ᲇᛲᛲᛳ() {
        return this.ᛲᛴᲁᛷ;
    }

    @Override // yyds.ᛶᛵᛴᲀ
    public final float ᲇᛸᛵᛶ(float f, float f2, float f3) {
        double d = f;
        ᲁᲁᛵᛸ r4 = this.ᲁᛱᲇᛳ;
        float f4 = (float) r4.ᛶᛴᛵᲁ(d);
        float f5 = (float) r4.ᛶᛴᛵᲁ(f2);
        float f6 = (float) r4.ᛶᛴᛵᲁ(f3);
        float[] fArr = this.ᛸᛳᛱᛷ;
        return (fArr[8] * f6) + (fArr[5] * f5) + (fArr[2] * f4);
    }

    @Override // yyds.ᛶᛵᛴᲀ
    public final float ᲈᛵᲇᛶ(int i) {
        return this.ᲇᛸᛵᛶ;
    }

    public ᲁᛴᲇᲈ(String str, float[] fArr, ᛴᲀᲁᛸ r21, final ᛸᛲᛱᛴ r22, int i) {
        double d;
        ᛳᛵᲇᛳ r4;
        ᛳᛵᲇᛳ r0;
        double d2 = r22.ᛶᛴᛵᲁ;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = d2 == -3.0d;
        double d3 = r22.ᛲᛲᛸᲈ;
        double d4 = r22.ᛴᛱᛲᛵ;
        if (z) {
            d = -3.0d;
            final byte b3 = 4;
            r4 = new ᛳᛵᲇᛳ() { // from class: yyds.ᛳᛳᲇᛸ
                @Override // yyds.ᛳᛵᲇᛳ
                public final double ᛶᛴᛵᲁ(double d5) {
                    byte b4 = b3;
                    ᛸᛲᛱᛴ r1 = r22;
                    switch (b4) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            float[] fArr2 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᛶᛴᛵᲁ(r1, d5);
                        case 1:
                            float[] fArr3 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᲇᛲᛲᛳ(r1, d5);
                        case 2:
                            double d6 = r1.ᲈᛵᲇᛶ;
                            return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d6 * d5) + r1.ᲇᛲᛲᛳ, r1.ᛶᛴᛵᲁ) : r1.ᛸᛲᛵᲁ * d5;
                        case 3:
                            double d7 = r1.ᲈᛵᲇᛶ;
                            double d8 = r1.ᲇᛲᛲᛳ;
                            double d9 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d7 * d5) + d8, r1.ᛶᛴᛵᲁ) + r1.ᛴᛱᛲᛵ : (d9 * d5) + r1.ᛲᛲᛸᲈ;
                        case 4:
                            float[] fArr4 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᲈᛵᲇᛶ(r1, d5);
                        case 5:
                            float[] fArr5 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᛸᛲᛵᲁ(r1, d5);
                        case 6:
                            double d10 = r1.ᲈᛵᲇᛶ;
                            double d11 = r1.ᲇᛲᛲᛳ;
                            double d12 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ * d12 ? (Math.pow(d5, 1.0d / r1.ᛶᛴᛵᲁ) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = r1.ᲈᛵᲇᛶ;
                            double d14 = r1.ᲇᛲᛲᛳ;
                            double d15 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ * d15 ? (Math.pow(d5 - r1.ᛴᛱᛲᛵ, 1.0d / r1.ᛶᛴᛵᲁ) - d14) / d13 : (d5 - r1.ᛲᛲᛸᲈ) / d15;
                    }
                }
            };
        } else {
            d = -3.0d;
            if (d2 == -2.0d) {
                final byte b4 = 5;
                r4 = new ᛳᛵᲇᛳ() { // from class: yyds.ᛳᛳᲇᛸ
                    @Override // yyds.ᛳᛵᲇᛳ
                    public final double ᛶᛴᛵᲁ(double d5) {
                        byte b5 = b4;
                        ᛸᛲᛱᛴ r1 = r22;
                        switch (b5) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                float[] fArr2 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                                return ᲇᛲᲀᲇ.ᛶᛴᛵᲁ(r1, d5);
                            case 1:
                                float[] fArr3 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                                return ᲇᛲᲀᲇ.ᲇᛲᛲᛳ(r1, d5);
                            case 2:
                                double d6 = r1.ᲈᛵᲇᛶ;
                                return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d6 * d5) + r1.ᲇᛲᛲᛳ, r1.ᛶᛴᛵᲁ) : r1.ᛸᛲᛵᲁ * d5;
                            case 3:
                                double d7 = r1.ᲈᛵᲇᛶ;
                                double d8 = r1.ᲇᛲᛲᛳ;
                                double d9 = r1.ᛸᛲᛵᲁ;
                                return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d7 * d5) + d8, r1.ᛶᛴᛵᲁ) + r1.ᛴᛱᛲᛵ : (d9 * d5) + r1.ᛲᛲᛸᲈ;
                            case 4:
                                float[] fArr4 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                                return ᲇᛲᲀᲇ.ᲈᛵᲇᛶ(r1, d5);
                            case 5:
                                float[] fArr5 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                                return ᲇᛲᲀᲇ.ᛸᛲᛵᲁ(r1, d5);
                            case 6:
                                double d10 = r1.ᲈᛵᲇᛶ;
                                double d11 = r1.ᲇᛲᛲᛳ;
                                double d12 = r1.ᛸᛲᛵᲁ;
                                return d5 >= r1.ᲇᛸᛵᛶ * d12 ? (Math.pow(d5, 1.0d / r1.ᛶᛴᛵᲁ) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = r1.ᲈᛵᲇᛶ;
                                double d14 = r1.ᲇᛲᛲᛳ;
                                double d15 = r1.ᛸᛲᛵᲁ;
                                return d5 >= r1.ᲇᛸᛵᛶ * d15 ? (Math.pow(d5 - r1.ᛴᛱᛲᛵ, 1.0d / r1.ᛶᛴᛵᲁ) - d14) / d13 : (d5 - r1.ᛲᛲᛸᲈ) / d15;
                        }
                    }
                };
            } else if (d4 == 0.0d && d3 == 0.0d) {
                final byte b5 = 6;
                r4 = new ᛳᛵᲇᛳ() { // from class: yyds.ᛳᛳᲇᛸ
                    @Override // yyds.ᛳᛵᲇᛳ
                    public final double ᛶᛴᛵᲁ(double d5) {
                        byte b6 = b5;
                        ᛸᛲᛱᛴ r1 = r22;
                        switch (b6) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                float[] fArr2 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                                return ᲇᛲᲀᲇ.ᛶᛴᛵᲁ(r1, d5);
                            case 1:
                                float[] fArr3 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                                return ᲇᛲᲀᲇ.ᲇᛲᛲᛳ(r1, d5);
                            case 2:
                                double d6 = r1.ᲈᛵᲇᛶ;
                                return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d6 * d5) + r1.ᲇᛲᛲᛳ, r1.ᛶᛴᛵᲁ) : r1.ᛸᛲᛵᲁ * d5;
                            case 3:
                                double d7 = r1.ᲈᛵᲇᛶ;
                                double d8 = r1.ᲇᛲᛲᛳ;
                                double d9 = r1.ᛸᛲᛵᲁ;
                                return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d7 * d5) + d8, r1.ᛶᛴᛵᲁ) + r1.ᛴᛱᛲᛵ : (d9 * d5) + r1.ᛲᛲᛸᲈ;
                            case 4:
                                float[] fArr4 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                                return ᲇᛲᲀᲇ.ᲈᛵᲇᛶ(r1, d5);
                            case 5:
                                float[] fArr5 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                                return ᲇᛲᲀᲇ.ᛸᛲᛵᲁ(r1, d5);
                            case 6:
                                double d10 = r1.ᲈᛵᲇᛶ;
                                double d11 = r1.ᲇᛲᛲᛳ;
                                double d12 = r1.ᛸᛲᛵᲁ;
                                return d5 >= r1.ᲇᛸᛵᛶ * d12 ? (Math.pow(d5, 1.0d / r1.ᛶᛴᛵᲁ) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = r1.ᲈᛵᲇᛶ;
                                double d14 = r1.ᲇᛲᛲᛳ;
                                double d15 = r1.ᛸᛲᛵᲁ;
                                return d5 >= r1.ᲇᛸᛵᛶ * d15 ? (Math.pow(d5 - r1.ᛴᛱᛲᛵ, 1.0d / r1.ᛶᛴᛵᲁ) - d14) / d13 : (d5 - r1.ᛲᛲᛸᲈ) / d15;
                        }
                    }
                };
            } else {
                final byte b6 = 7;
                r4 = new ᛳᛵᲇᛳ() { // from class: yyds.ᛳᛳᲇᛸ
                    @Override // yyds.ᛳᛵᲇᛳ
                    public final double ᛶᛴᛵᲁ(double d5) {
                        byte b7 = b6;
                        ᛸᛲᛱᛴ r1 = r22;
                        switch (b7) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                float[] fArr2 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                                return ᲇᛲᲀᲇ.ᛶᛴᛵᲁ(r1, d5);
                            case 1:
                                float[] fArr3 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                                return ᲇᛲᲀᲇ.ᲇᛲᛲᛳ(r1, d5);
                            case 2:
                                double d6 = r1.ᲈᛵᲇᛶ;
                                return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d6 * d5) + r1.ᲇᛲᛲᛳ, r1.ᛶᛴᛵᲁ) : r1.ᛸᛲᛵᲁ * d5;
                            case 3:
                                double d7 = r1.ᲈᛵᲇᛶ;
                                double d8 = r1.ᲇᛲᛲᛳ;
                                double d9 = r1.ᛸᛲᛵᲁ;
                                return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d7 * d5) + d8, r1.ᛶᛴᛵᲁ) + r1.ᛴᛱᛲᛵ : (d9 * d5) + r1.ᛲᛲᛸᲈ;
                            case 4:
                                float[] fArr4 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                                return ᲇᛲᲀᲇ.ᲈᛵᲇᛶ(r1, d5);
                            case 5:
                                float[] fArr5 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                                return ᲇᛲᲀᲇ.ᛸᛲᛵᲁ(r1, d5);
                            case 6:
                                double d10 = r1.ᲈᛵᲇᛶ;
                                double d11 = r1.ᲇᛲᛲᛳ;
                                double d12 = r1.ᛸᛲᛵᲁ;
                                return d5 >= r1.ᲇᛸᛵᛶ * d12 ? (Math.pow(d5, 1.0d / r1.ᛶᛴᛵᲁ) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = r1.ᲈᛵᲇᛶ;
                                double d14 = r1.ᲇᛲᛲᛳ;
                                double d15 = r1.ᛸᛲᛵᲁ;
                                return d5 >= r1.ᲇᛸᛵᛶ * d15 ? (Math.pow(d5 - r1.ᛴᛱᛲᛵ, 1.0d / r1.ᛶᛴᛵᲁ) - d14) / d13 : (d5 - r1.ᛲᛲᛸᲈ) / d15;
                        }
                    }
                };
            }
        }
        if (d2 == d) {
            r0 = new ᛳᛵᲇᛳ() { // from class: yyds.ᛳᛳᲇᛸ
                @Override // yyds.ᛳᛵᲇᛳ
                public final double ᛶᛴᛵᲁ(double d5) {
                    byte b7 = b;
                    ᛸᛲᛱᛴ r1 = r22;
                    switch (b7) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            float[] fArr2 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᛶᛴᛵᲁ(r1, d5);
                        case 1:
                            float[] fArr3 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᲇᛲᛲᛳ(r1, d5);
                        case 2:
                            double d6 = r1.ᲈᛵᲇᛶ;
                            return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d6 * d5) + r1.ᲇᛲᛲᛳ, r1.ᛶᛴᛵᲁ) : r1.ᛸᛲᛵᲁ * d5;
                        case 3:
                            double d7 = r1.ᲈᛵᲇᛶ;
                            double d8 = r1.ᲇᛲᛲᛳ;
                            double d9 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d7 * d5) + d8, r1.ᛶᛴᛵᲁ) + r1.ᛴᛱᛲᛵ : (d9 * d5) + r1.ᛲᛲᛸᲈ;
                        case 4:
                            float[] fArr4 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᲈᛵᲇᛶ(r1, d5);
                        case 5:
                            float[] fArr5 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᛸᛲᛵᲁ(r1, d5);
                        case 6:
                            double d10 = r1.ᲈᛵᲇᛶ;
                            double d11 = r1.ᲇᛲᛲᛳ;
                            double d12 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ * d12 ? (Math.pow(d5, 1.0d / r1.ᛶᛴᛵᲁ) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = r1.ᲈᛵᲇᛶ;
                            double d14 = r1.ᲇᛲᛲᛳ;
                            double d15 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ * d15 ? (Math.pow(d5 - r1.ᛴᛱᛲᛵ, 1.0d / r1.ᛶᛴᛵᲁ) - d14) / d13 : (d5 - r1.ᛲᛲᛸᲈ) / d15;
                    }
                }
            };
        } else if (d2 == -2.0d) {
            r0 = new ᛳᛵᲇᛳ() { // from class: yyds.ᛳᛳᲇᛸ
                @Override // yyds.ᛳᛵᲇᛳ
                public final double ᛶᛴᛵᲁ(double d5) {
                    byte b7 = b2;
                    ᛸᛲᛱᛴ r1 = r22;
                    switch (b7) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            float[] fArr2 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᛶᛴᛵᲁ(r1, d5);
                        case 1:
                            float[] fArr3 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᲇᛲᛲᛳ(r1, d5);
                        case 2:
                            double d6 = r1.ᲈᛵᲇᛶ;
                            return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d6 * d5) + r1.ᲇᛲᛲᛳ, r1.ᛶᛴᛵᲁ) : r1.ᛸᛲᛵᲁ * d5;
                        case 3:
                            double d7 = r1.ᲈᛵᲇᛶ;
                            double d8 = r1.ᲇᛲᛲᛳ;
                            double d9 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d7 * d5) + d8, r1.ᛶᛴᛵᲁ) + r1.ᛴᛱᛲᛵ : (d9 * d5) + r1.ᛲᛲᛸᲈ;
                        case 4:
                            float[] fArr4 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᲈᛵᲇᛶ(r1, d5);
                        case 5:
                            float[] fArr5 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᛸᛲᛵᲁ(r1, d5);
                        case 6:
                            double d10 = r1.ᲈᛵᲇᛶ;
                            double d11 = r1.ᲇᛲᛲᛳ;
                            double d12 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ * d12 ? (Math.pow(d5, 1.0d / r1.ᛶᛴᛵᲁ) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = r1.ᲈᛵᲇᛶ;
                            double d14 = r1.ᲇᛲᛲᛳ;
                            double d15 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ * d15 ? (Math.pow(d5 - r1.ᛴᛱᛲᛵ, 1.0d / r1.ᛶᛴᛵᲁ) - d14) / d13 : (d5 - r1.ᛲᛲᛸᲈ) / d15;
                    }
                }
            };
        } else if (d4 == 0.0d && d3 == 0.0d) {
            final byte b7 = 2;
            r0 = new ᛳᛵᲇᛳ() { // from class: yyds.ᛳᛳᲇᛸ
                @Override // yyds.ᛳᛵᲇᛳ
                public final double ᛶᛴᛵᲁ(double d5) {
                    byte b8 = b7;
                    ᛸᛲᛱᛴ r1 = r22;
                    switch (b8) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            float[] fArr2 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᛶᛴᛵᲁ(r1, d5);
                        case 1:
                            float[] fArr3 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᲇᛲᛲᛳ(r1, d5);
                        case 2:
                            double d6 = r1.ᲈᛵᲇᛶ;
                            return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d6 * d5) + r1.ᲇᛲᛲᛳ, r1.ᛶᛴᛵᲁ) : r1.ᛸᛲᛵᲁ * d5;
                        case 3:
                            double d7 = r1.ᲈᛵᲇᛶ;
                            double d8 = r1.ᲇᛲᛲᛳ;
                            double d9 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d7 * d5) + d8, r1.ᛶᛴᛵᲁ) + r1.ᛴᛱᛲᛵ : (d9 * d5) + r1.ᛲᛲᛸᲈ;
                        case 4:
                            float[] fArr4 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᲈᛵᲇᛶ(r1, d5);
                        case 5:
                            float[] fArr5 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᛸᛲᛵᲁ(r1, d5);
                        case 6:
                            double d10 = r1.ᲈᛵᲇᛶ;
                            double d11 = r1.ᲇᛲᛲᛳ;
                            double d12 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ * d12 ? (Math.pow(d5, 1.0d / r1.ᛶᛴᛵᲁ) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = r1.ᲈᛵᲇᛶ;
                            double d14 = r1.ᲇᛲᛲᛳ;
                            double d15 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ * d15 ? (Math.pow(d5 - r1.ᛴᛱᛲᛵ, 1.0d / r1.ᛶᛴᛵᲁ) - d14) / d13 : (d5 - r1.ᛲᛲᛸᲈ) / d15;
                    }
                }
            };
        } else {
            final byte b8 = 3;
            r0 = new ᛳᛵᲇᛳ() { // from class: yyds.ᛳᛳᲇᛸ
                @Override // yyds.ᛳᛵᲇᛳ
                public final double ᛶᛴᛵᲁ(double d5) {
                    byte b9 = b8;
                    ᛸᛲᛱᛴ r1 = r22;
                    switch (b9) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            float[] fArr2 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᛶᛴᛵᲁ(r1, d5);
                        case 1:
                            float[] fArr3 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᲇᛲᛲᛳ(r1, d5);
                        case 2:
                            double d6 = r1.ᲈᛵᲇᛶ;
                            return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d6 * d5) + r1.ᲇᛲᛲᛳ, r1.ᛶᛴᛵᲁ) : r1.ᛸᛲᛵᲁ * d5;
                        case 3:
                            double d7 = r1.ᲈᛵᲇᛶ;
                            double d8 = r1.ᲇᛲᛲᛳ;
                            double d9 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ ? Math.pow((d7 * d5) + d8, r1.ᛶᛴᛵᲁ) + r1.ᛴᛱᛲᛵ : (d9 * d5) + r1.ᛲᛲᛸᲈ;
                        case 4:
                            float[] fArr4 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᲈᛵᲇᛶ(r1, d5);
                        case 5:
                            float[] fArr5 = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
                            return ᲇᛲᲀᲇ.ᛸᛲᛵᲁ(r1, d5);
                        case 6:
                            double d10 = r1.ᲈᛵᲇᛶ;
                            double d11 = r1.ᲇᛲᛲᛳ;
                            double d12 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ * d12 ? (Math.pow(d5, 1.0d / r1.ᛶᛴᛵᲁ) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = r1.ᲈᛵᲇᛶ;
                            double d14 = r1.ᲇᛲᛲᛳ;
                            double d15 = r1.ᛸᛲᛵᲁ;
                            return d5 >= r1.ᲇᛸᛵᛶ * d15 ? (Math.pow(d5 - r1.ᛴᛱᛲᛵ, 1.0d / r1.ᛶᛴᛵᲁ) - d14) / d13 : (d5 - r1.ᛲᛲᛸᲈ) / d15;
                    }
                }
            };
        }
        this(str, fArr, r21, null, r4, r0, 0.0f, 1.0f, r22, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ᲁᛴᲇᲈ(String str, float[] fArr, ᛴᲀᲁᛸ r19, final double d, float f, float f2, int i) {
        ᛳᛵᲇᛳ r12;
        ᛳᛵᲇᛳ r11;
        if (d == 1.0d) {
            r11 = ᲇᲈᛱᛵ;
            r12 = r11;
        } else {
            final byte b = 0;
            final byte b2 = 1;
            r12 = new ᛳᛵᲇᛳ() { // from class: yyds.ᛳᲁᲈᛴ
                @Override // yyds.ᛳᛵᲇᛳ
                public final double ᛶᛴᛵᲁ(double d2) {
                    switch (b) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
            r11 = new ᛳᛵᲇᛳ() { // from class: yyds.ᛳᲁᲈᛴ
                @Override // yyds.ᛳᛵᲇᛳ
                public final double ᛶᛴᛵᲁ(double d2) {
                    switch (b2) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        this(str, fArr, r19, null, r12, r11, f, f2, new ᛸᛲᛱᛴ(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }
}
