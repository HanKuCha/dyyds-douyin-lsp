package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᛳᛷ {
    public final ᛱᛲᛱᲀ ᛶᛴᛵᲁ;
    public long ᛸᛲᛵᲁ;
    public long ᲇᛲᛲᛳ;
    public long ᲈᛵᲇᛶ;

    public ᛵᛸᛳᛷ() {
        ᛱᛲᛱᲀ r0 = ᲁᲁᲈᛲ.ᛶᛴᛵᲁ;
        this.ᛶᛴᛵᲁ = new ᛱᛲᛱᲀ();
        this.ᲈᛵᲇᛶ = 0L;
        this.ᲇᛲᛲᛳ = 0L;
    }

    public final boolean ᛶᛴᛵᲁ(long j, long j2, float[] fArr, int i, int i2) {
        boolean z;
        if (ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(j2, this.ᲈᛵᲇᛶ)) {
            z = false;
        } else {
            this.ᲈᛵᲇᛶ = j2;
            z = true;
        }
        if (!ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(j, this.ᲇᛲᛲᛳ)) {
            this.ᲇᛲᛲᛳ = j;
            z = true;
        }
        if (fArr != null) {
            z = true;
        }
        long j3 = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (j3 == this.ᛸᛲᛵᲁ) {
            return z;
        }
        this.ᛸᛲᛵᲁ = j3;
        return true;
    }
}
