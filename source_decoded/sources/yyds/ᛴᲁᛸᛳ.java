package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲁᛸᛳ {
    public final /* synthetic */ ᛶᛸᲁᛳ ᛴᛱᛲᛵ;
    public ᲁᛱᛵᲁ ᛶᛴᛵᲁ;
    public ᛵᲈᛴᛳ ᛸᛲᛵᲁ;
    public ᛵᲈᛴᛳ ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public ᛴᲁᛸᛳ(ᛶᛸᲁᛳ r1, ᲁᛱᛵᲁ r2, int i, ᛵᲈᛴᛳ r4, ᛵᲈᛴᛳ r5, boolean z) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛶᛴᛵᲁ = r2;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = r4;
        this.ᛸᛲᛵᲁ = r5;
        this.ᲇᛸᛵᛶ = z;
    }

    public final boolean ᛶᛴᛵᲁ(int i, int i2) {
        ᛵᲈᛴᛳ r0 = this.ᲇᛲᛲᛳ;
        int i3 = this.ᲈᛵᲇᛶ;
        ᛸᲇᛲᛴ r3 = (ᛸᲇᛲᛴ) r0.ᛴᛱᛲᛵ[i + i3];
        ᛸᲇᛲᛴ r2 = (ᛸᲇᛲᛴ) this.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ[i3 + i2];
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3, r2) || r3.getClass() == r2.getClass();
    }
}
