package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᛳᛸ {
    public int ᛶᛴᛵᲁ;
    public long ᲈᛵᲇᛶ = 0;

    public ᲈᛳᛳᛸ(int i) {
        this.ᛶᛴᛵᲁ = i;
    }

    public final long ᛶᛴᛵᲁ(long j, float f, boolean z) {
        long j2;
        long j3 = this.ᲈᛵᲇᛶ;
        if (z) {
            j2 = ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(j3, j);
            this.ᲈᛵᲇᛶ = j2;
        } else {
            j2 = ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(j3, j);
        }
        if ((this.ᛶᛴᛵᲁ == 0 ? ᛳᛵᛸᛲ.ᲈᛵᲇᛶ(j2) : Math.abs(ᲈᛵᲇᛶ(j2))) < f) {
            return 9205357640488583168L;
        }
        int i = this.ᛶᛴᛵᲁ;
        long j4 = this.ᲈᛵᲇᛶ;
        if (i == 0) {
            float f2 = ᛳᛵᛸᛲ.ᲈᛵᲇᛶ(j4);
            return ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(j4, ᛳᛵᛸᛲ.ᲇᛸᛵᛶ((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j4 >> 32)) / f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j4 & 4294967295L)) / f2)) & 4294967295L), f));
        }
        float f3 = ᲈᛵᲇᛶ(j4) - (Math.signum(ᲈᛵᲇᛶ(j4)) * f);
        long j5 = this.ᲈᛵᲇᛶ;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.ᛶᛴᛵᲁ == 2 ? j5 & 4294967295L : j5 >> 32));
        if (this.ᛶᛴᛵᲁ == 2) {
            return (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
    }

    public final float ᲈᛵᲇᛶ(long j) {
        return Float.intBitsToFloat((int) (this.ᛶᛴᛵᲁ == 2 ? j >> 32 : j & 4294967295L));
    }
}
