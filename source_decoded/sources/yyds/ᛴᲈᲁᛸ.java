package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲈᲁᛸ {
    public float ᛲᛲᛸᲈ;
    public long ᛴᛱᛲᛵ;
    public short ᛶᛴᛵᲁ;
    public long ᛸᛲᛵᲁ;
    public int ᲁᲈᲁᛶ;
    public float ᲇᛲᛲᛳ;
    public long ᲇᛸᛵᛶ;
    public short ᲈᛵᲇᛶ;

    public final float ᛶᛴᛵᲁ(long j) {
        long j2 = this.ᛸᛲᛵᲁ;
        if (j < j2) {
            return 0.0f;
        }
        long j3 = this.ᛴᛱᛲᛵ;
        if (j3 < 0 || j < j3) {
            return ᛸᛲᲀᛱ.ᲈᛵᲇᛶ((j - j2) / this.ᛶᛴᛵᲁ, 0.0f, 1.0f) * 0.5f;
        }
        float f = this.ᛲᛲᛸᲈ;
        return (ᛸᛲᲀᛱ.ᲈᛵᲇᛶ((j - j3) / this.ᲁᲈᲁᛶ, 0.0f, 1.0f) * f) + (1.0f - f);
    }
}
