package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛵᛴᲀ {
    public final String ᛶᛴᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final long ᲈᛵᲇᛶ;

    public ᛶᛵᛴᲀ(long j, String str, int i) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = j;
        this.ᲇᛲᛲᛳ = i;
        if (str.length() == 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("The name of a color space cannot be null and must contain at least 1 character");
            throw null;
        }
        if (i < -1 || i > 63) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("The id must be between -1 and 63");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ᛶᛵᛴᲀ r3 = (ᛶᛵᛴᲀ) obj;
        if (this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ && this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ)) {
            return ᛳᛲᛵᲁ.ᛲᛲᛸᲈ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ);
        }
        return false;
    }

    public int hashCode() {
        return ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(this.ᛶᛴᛵᲁ.hashCode() * 31, 31, this.ᲈᛵᲇᛶ) + this.ᲇᛲᛲᛳ;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(this.ᛶᛴᛵᲁ);
        sb.append(" (id=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", model=");
        long j = this.ᲈᛵᲇᛶ;
        if (ᛳᛲᛵᲁ.ᛲᛲᛸᲈ(j, 12884901888L)) {
            str = "Rgb";
        } else if (ᛳᛲᛵᲁ.ᛲᛲᛸᲈ(j, 12884901889L)) {
            str = "Xyz";
        } else if (ᛳᛲᛵᲁ.ᛲᛲᛸᲈ(j, 12884901890L)) {
            str = "Lab";
        } else {
            str = ᛳᛲᛵᲁ.ᛲᛲᛸᲈ(j, 17179869187L) ? "Cmyk" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }

    public long ᛴᛱᛲᛵ(float f, float f2, float f3, float f4, ᛶᛵᛴᲀ r16) {
        float[] fArr = ᛱᛴᛶᛸ.ᛸᛲᛵᲁ;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        float f8 = ᛸᲁᲇᛱ.ᛸᛳᛱᛷ(f5);
        float f9 = ᛸᲁᲇᛱ.ᛸᛳᛱᛷ(f6);
        float f10 = ᛸᲁᲇᛱ.ᛸᛳᛱᛷ(f7);
        float[] fArr2 = ᛱᛴᛶᛸ.ᲇᛸᛵᛶ;
        return ᛴᛸᛳᛶ.ᛶᛴᛵᲁ((fArr2[6] * f10) + (fArr2[3] * f9) + (fArr2[0] * f8), (fArr2[7] * f10) + (fArr2[4] * f9) + (fArr2[1] * f8), (fArr2[8] * f10) + (fArr2[5] * f9) + (fArr2[2] * f8), f4, r16);
    }

    public float ᛶᛴᛵᲁ(int i) {
        return i == 0 ? 1.0f : 0.5f;
    }

    public long ᛸᛲᛵᲁ(float f, float f2, float f3) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 < -0.5f) {
            f2 = -0.5f;
        }
        if (f2 > 0.5f) {
            f2 = 0.5f;
        }
        if (f3 < -0.5f) {
            f3 = -0.5f;
        }
        float f4 = f3 <= 0.5f ? f3 : 0.5f;
        float[] fArr = ᛱᛴᛶᛸ.ᛲᛲᛸᲈ;
        float f5 = (fArr[6] * f4) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f4) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f4) + (fArr[5] * f2) + (fArr[2] * f);
        float f8 = f5 * f5 * f5;
        float f9 = f6 * f6 * f6;
        float f10 = f7 * f7 * f7;
        float[] fArr2 = ᛱᛴᛶᛸ.ᛴᛱᛲᛵ;
        return (((long) Float.floatToRawIntBits((fArr2[6] * f10) + ((fArr2[3] * f9) + (fArr2[0] * f8)))) << 32) | (((long) Float.floatToRawIntBits((fArr2[7] * f10) + (fArr2[4] * f9) + (fArr2[1] * f8))) & 4294967295L);
    }

    public boolean ᲇᛲᛲᛳ() {
        return false;
    }

    public float ᲇᛸᛵᛶ(float f, float f2, float f3) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 < -0.5f) {
            f2 = -0.5f;
        }
        if (f2 > 0.5f) {
            f2 = 0.5f;
        }
        if (f3 < -0.5f) {
            f3 = -0.5f;
        }
        float f4 = f3 <= 0.5f ? f3 : 0.5f;
        float[] fArr = ᛱᛴᛶᛸ.ᛲᛲᛸᲈ;
        float f5 = (fArr[6] * f4) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f4) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f4) + (fArr[5] * f2) + (fArr[2] * f);
        float f8 = f5 * f5 * f5;
        float f9 = f6 * f6 * f6;
        float f10 = f7 * f7 * f7;
        float[] fArr2 = ᛱᛴᛶᛸ.ᛴᛱᛲᛵ;
        return (fArr2[8] * f10) + (fArr2[5] * f9) + (fArr2[2] * f8);
    }

    public float ᲈᛵᲇᛶ(int i) {
        return i == 0 ? 0.0f : -0.5f;
    }
}
