package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛸᛱᲇ {
    public static final ᲀᛸᛱᲇ ᲇᛸᛵᛶ = new ᲀᛸᛱᲇ(0.0f, 0.0f, 0.0f, 0.0f);
    public final float ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public final float ᲇᛲᛲᛳ;
    public final float ᲈᛵᲇᛶ;

    public ᲀᛸᛱᲇ(float f, float f2, float f3, float f4) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = f3;
        this.ᛸᛲᛵᲁ = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲀᛸᛱᲇ)) {
            return false;
        }
        ᲀᛸᛱᲇ r5 = (ᲀᛸᛱᲇ) obj;
        return Float.compare(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) == 0 && Float.compare(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) == 0 && Float.compare(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) == 0 && Float.compare(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛸᛲᛵᲁ) + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(this.ᛶᛴᛵᲁ) + ", " + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(this.ᲈᛵᲇᛶ) + ", " + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(this.ᲇᛲᛲᛳ) + ", " + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(this.ᛸᛲᛵᲁ) + ')';
    }

    public final long ᛶᛴᛵᲁ() {
        float f = this.ᲇᛲᛲᛳ;
        float f2 = this.ᛶᛴᛵᲁ;
        float f3 = ((f - f2) / 2.0f) + f2;
        float f4 = this.ᛸᛲᛵᲁ;
        float f5 = this.ᲈᛵᲇᛶ;
        float f6 = ((f4 - f5) / 2.0f) + f5;
        return (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
    }

    public final ᲀᛸᛱᲇ ᛸᛲᛵᲁ(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new ᲀᛸᛱᲇ(Float.intBitsToFloat(i) + this.ᛶᛴᛵᲁ, Float.intBitsToFloat(i2) + this.ᲈᛵᲇᛶ, Float.intBitsToFloat(i) + this.ᲇᛲᛲᛳ, Float.intBitsToFloat(i2) + this.ᛸᛲᛵᲁ);
    }

    public final ᲀᛸᛱᲇ ᲇᛲᛲᛳ(float f, float f2) {
        return new ᲀᛸᛱᲇ(this.ᛶᛴᛵᲁ + f, this.ᲈᛵᲇᛶ + f2, this.ᲇᛲᛲᛳ + f, this.ᛸᛲᛵᲁ + f2);
    }

    public final long ᲈᛵᲇᛶ() {
        float f = this.ᲇᛲᛲᛳ - this.ᛶᛴᛵᲁ;
        float f2 = this.ᛸᛲᛵᲁ - this.ᲈᛵᲇᛶ;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }
}
