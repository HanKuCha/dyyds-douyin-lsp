package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲈᲈᛷ {
    public long ᛶᛴᛵᲁ;
    public final Object ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public ᛵᲈᲈᛷ(ᲇᲈᲁᲈ r3, long j, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-751722900754432L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-751744375590912L);
        this.ᲈᛵᲇᛶ = r3;
        this.ᛶᛴᛵᲁ = j;
        this.ᲇᛲᛲᛳ = str;
    }

    public final void ᛶᛴᛵᲁ(long j, long j2) {
        ((ᛳᛸᛷᛷ) this.ᲈᛵᲇᛶ).ᛶᛴᛵᲁ(j, Float.intBitsToFloat((int) (j2 >> 32)));
        ((ᛳᛸᛷᛷ) this.ᲇᛲᛲᛳ).ᛶᛴᛵᲁ(j, Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public ᛵᲈᲈᛷ() {
        this.ᲈᛵᲇᛶ = new ᛳᛸᛷᛷ();
        this.ᲇᛲᛲᛳ = new ᛳᛸᛷᛷ();
    }
}
