package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛳᛷᲀ implements ᲁᛸᲇᲁ {
    public final short ᛶᛴᛵᲁ;
    public final long ᛸᛲᛵᲁ = 0;
    public final long ᲇᛲᛲᛳ;
    public final ᛲᛸᛸᛸ ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲁᛳᛷᲀ(int i, ᛲᛸᛸᛸ r4) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = r4;
        this.ᲇᛲᛲᛳ = ((long) i) * 1000000;
    }

    @Override // yyds.ᲁᛸᲇᲁ
    public final long ᛸᛲᛵᲁ(float f, float f2, float f3) {
        return this.ᛸᛲᛵᲁ + this.ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᲁᛸᲇᲁ
    public final float ᲇᛲᛲᛳ(long j, float f, float f2, float f3) {
        long j2 = j - this.ᛸᛲᛵᲁ;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = this.ᲇᛲᛲᛳ;
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 == 0) {
            return f3;
        }
        return (ᲈᛵᲇᛶ(j4, f, f2, f3) - ᲈᛵᲇᛶ(j4 - 1000000, f, f2, f3)) * 1000.0f;
    }

    @Override // yyds.ᲁᛸᲇᲁ
    public final float ᲈᛵᲇᛶ(long j, float f, float f2, float f3) {
        long j2 = j - this.ᛸᛲᛵᲁ;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = this.ᲇᛲᛲᛳ;
        if (j2 > j3) {
            j2 = j3;
        }
        float f4 = this.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(this.ᛶᛴᛵᲁ == 0 ? 1.0f : j2 / j3);
        return (f2 * f4) + ((1.0f - f4) * f);
    }
}
