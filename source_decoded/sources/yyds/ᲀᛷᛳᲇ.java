package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛷᛳᲇ {
    public static final long ᛲᛲᛸᲈ;
    public static final long ᛴᛱᛲᛵ;
    public static final long ᛸᛲᛵᲁ;
    public static final /* synthetic */ int ᛸᛳᛱᛷ = 0;
    public static final long ᲁᲈᲁᛶ;
    public static final long ᲇᛲᛲᛳ;
    public static final long ᲇᛸᛵᛶ;
    public static final long ᲈᛵᲇᛶ = ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4278190080L);
    public final long ᛶᛴᛵᲁ;

    static {
        ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4282664004L);
        ᲇᛲᛲᛳ = ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4287137928L);
        ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4291611852L);
        ᛸᛲᛵᲁ = ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4294967295L);
        ᲇᛸᛵᛶ = ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4294901760L);
        ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4278255360L);
        ᛴᛱᛲᛵ = ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4278190335L);
        ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4294967040L);
        ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4278255615L);
        ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4294902015L);
        ᛲᛲᛸᲈ = ᛴᛸᛳᛶ.ᲈᛵᲇᛶ(0);
        ᲁᲈᲁᛶ = ᛴᛸᛳᛶ.ᛶᛴᛵᲁ(0.0f, 0.0f, 0.0f, 0.0f, ᲇᛲᲀᲇ.ᛴᛱᛲᛵ);
    }

    public /* synthetic */ ᲀᛷᛳᲇ(long j) {
        this.ᛶᛴᛵᲁ = j;
    }

    public static String ᛲᛲᛸᲈ(long j) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(ᛴᛱᛲᛵ(j));
        sb.append(", ");
        sb.append(ᲇᛸᛵᛶ(j));
        sb.append(", ");
        sb.append(ᛸᛲᛵᲁ(j));
        sb.append(", ");
        sb.append(ᲇᛲᛲᛳ(j));
        sb.append(", ");
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, ᲇᛲᲀᲇ.ᲁᲈᲁᛶ[(int) (j & 63)].ᛶᛴᛵᲁ, ')');
    }

    public static final float ᛴᛱᛲᛵ(long j) {
        int i;
        int i2;
        int i3;
        long j2 = 63 & j;
        long j3 = j >>> 48;
        if (j2 == 0) {
            return ((float) ᲈᲀᛳᛷ.ᲇᛵᲀᛷ(j3 & 255)) / 255.0f;
        }
        short s = (short) (j3 & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - 0.5f;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i4 << 16) | (i3 << 23) | i2);
    }

    public static final long ᛶᛴᛵᲁ(long j, ᛶᛵᛴᲀ r6) {
        ᲈᲀᛳᛴ r7;
        ᛶᛵᛴᲀ r0 = ᲇᛲᲀᲇ.ᲁᲈᲁᛶ[(int) (63 & j)];
        int i = r0.ᲇᛲᛲᛳ;
        int i2 = r6.ᲇᛲᛲᛳ;
        if ((i | i2) < 0) {
            r7 = ᲀᛷᛷᛱ.ᛲᛴᲁᛷ(r0, r6);
        } else {
            ᛱᛲᛱᲀ r3 = ᲈᛵᛳᛶ.ᛶᛴᛵᲁ;
            int i3 = i | (i2 << 6);
            Object obj = r3.ᲈᛵᲇᛶ(i3);
            if (obj == null) {
                obj = ᲀᛷᛷᛱ.ᛲᛴᲁᛷ(r0, r6);
                r3.ᛲᛲᛸᲈ(i3, obj);
            }
            r7 = (ᲈᲀᛳᛴ) obj;
        }
        return r7.ᛶᛴᛵᲁ(j);
    }

    public static final float ᛸᛲᛵᲁ(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) ᲈᲀᛳᛷ.ᲇᛵᲀᛷ((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - 0.5f;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i4 << 16) | (i3 << 23) | i2);
    }

    public static final float ᲇᛲᛲᛳ(long j) {
        float f;
        float f2;
        if ((63 & j) == 0) {
            f = (float) ᲈᲀᛳᛷ.ᲇᛵᲀᛷ((j >>> 56) & 255);
            f2 = 255.0f;
        } else {
            f = (float) ᲈᲀᛳᛷ.ᲇᛵᲀᛷ((j >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return f / f2;
    }

    public static final float ᲇᛸᛵᛶ(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) ᲈᲀᛳᛷ.ᲇᛵᲀᛷ((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - 0.5f;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i4 << 16) | (i3 << 23) | i2);
    }

    public static long ᲈᛵᲇᛶ(long j, float f) {
        return ᛴᛸᛳᛶ.ᛶᛴᛵᲁ(ᛴᛱᛲᛵ(j), ᲇᛸᛵᛶ(j), ᛸᛲᛵᲁ(j), f, ᲇᛲᲀᲇ.ᲁᲈᲁᛶ[(int) (j & 63)]);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᲀᛷᛳᲇ) {
            return this.ᛶᛴᛵᲁ == ((ᲀᛷᛳᲇ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return ᛲᛲᛸᲈ(this.ᛶᛴᛵᲁ);
    }
}
