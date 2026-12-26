package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛲᲇᛵ implements ᛸᛴᲇᲈ {
    public final ᛸᲈᲈᛳ ᛶᛴᛵᲁ;
    public final ᛸᲈᲈᛳ ᛸᛲᛵᲁ;
    public final ᛸᲈᲈᛳ ᲇᛲᛲᛳ;
    public final ᛸᲈᲈᛳ ᲈᛵᲇᛶ;

    public ᲇᛲᲇᛵ(ᛸᲈᲈᛳ r1, ᛸᲈᲈᛳ r2, ᛸᲈᲈᛳ r3, ᛸᲈᲈᛳ r4) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = r4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛲᲇᛵ)) {
            return false;
        }
        ᲇᛲᲇᛵ r3 = (ᲇᛲᲇᛵ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛸᛲᛵᲁ.hashCode() + ((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.ᛶᛴᛵᲁ + ", topEnd = " + this.ᲈᛵᲇᛶ + ", bottomEnd = " + this.ᲇᛲᛲᛳ + ", bottomStart = " + this.ᛸᛲᛵᲁ + ')';
    }

    @Override // yyds.ᛸᛴᲇᲈ
    public final ᛱᲈᛳᛲ ᛶᛴᛵᲁ(long j, ᲀᲈᲈᲁ r31, ᛵᲇᛳᲀ r32) {
        float f = this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(j, r32);
        float f2 = this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(j, r32);
        float f3 = this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ(j, r32);
        float f4 = this.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(j, r32);
        float f5 = ᛶᲁᛲᛵ.ᛶᛴᛵᲁ(j);
        float f6 = f + f4;
        if (f6 > f5) {
            float f7 = f5 / f6;
            f *= f7;
            f4 *= f7;
        }
        float f8 = f2 + f3;
        if (f8 > f5) {
            float f9 = f5 / f8;
            f2 *= f9;
            f3 *= f9;
        }
        if (f < 0.0f || f2 < 0.0f || f3 < 0.0f || f4 < 0.0f) {
            ᲁᲀᲀᲈ.ᛶᛴᛵᲁ("Corner size in Px can't be negative(topStart = " + f + ", topEnd = " + f2 + ", bottomEnd = " + f3 + ", bottomStart = " + f4 + ")!");
        }
        if (f + f2 + f3 + f4 == 0.0f) {
            return new ᛱᛷᲀᛴ(ᛳᛱᛶᛸ.ᛸᛲᛵᲁ(0L, j));
        }
        ᲀᛸᛱᲇ r1 = ᛳᛱᛶᛸ.ᛸᛲᛵᲁ(0L, j);
        ᲀᲈᲈᲁ r2 = ᲀᲈᲈᲁ.ᛴᛱᛲᛵ;
        float f10 = r31 == r2 ? f : f2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        if (r31 == r2) {
            f = f2;
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        float f11 = r31 == r2 ? f3 : f4;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
        if (r31 != r2) {
            f4 = f3;
        }
        return new ᛷᲀᛴᛳ(new ᛸᛷᛶᲈ(r1.ᛶᛴᛵᲁ, r1.ᲈᛵᲇᛶ, r1.ᲇᛲᛲᛳ, r1.ᛸᛲᛵᲁ, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L)));
    }
}
