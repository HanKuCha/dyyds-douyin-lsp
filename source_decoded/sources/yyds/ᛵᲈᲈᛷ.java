package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲈᲈᛷ {
    public long ᛶᛴᛵᲁ;
    public final Object ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public final void ᛶᛴᛵᲁ(long j, long j2) {
        ((ᛳᛸᛷᛷ) this.ᲈᛵᲇᛶ).ᛶᛴᛵᲁ(j, Float.intBitsToFloat((int) (j2 >> 32)));
        ((ᛳᛸᛷᛷ) this.ᲇᛲᛲᛳ).ᛶᛴᛵᲁ(j, Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public ᛵᲈᲈᛷ(ᲇᲈᲁᲈ r3, long j, String str) {
        this.ᲈᛵᲇᛶ = r3;
        this.ᛶᛴᛵᲁ = j;
        this.ᲇᛲᛲᛳ = str;
    }

    public ᛵᲈᲈᛷ() {
        this.ᲈᛵᲇᛶ = new ᛳᛸᛷᛷ();
        this.ᲇᛲᛲᛳ = new ᛳᛸᛷᛷ();
    }
}
