package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛷᲀᛷ extends ᲁᛱᛵᲁ implements ᛶᲀᛲᛶ {
    public float ᛵᲇᛴᲇ;
    public boolean ᛶᛱᛳᛸ;
    public float ᛸᛴᲈᛳ;
    public float ᲈᛴᛱᲇ;
    public float ᲈᛶᛱᛳ;

    @Override // yyds.ᛶᲀᛲᛶ
    public final ᛸᛳᛸᛷ ᲇᛸᛵᛶ(ᛶᛷᛶᲁ r6, ᛲᲈᲀᲇ r7, long j) {
        int i = r6.ᛲᲀᛳᛶ(this.ᛸᛴᲈᛳ) + r6.ᛲᲀᛳᛶ(this.ᲈᛶᛱᛳ);
        int i2 = r6.ᛲᲀᛳᛶ(this.ᲈᛴᛱᲇ) + r6.ᛲᲀᛳᛶ(this.ᛵᲇᛴᲇ);
        ᛳᛱ r8 = r7.ᲇᛸᛵᛶ(ᛴᛸᛶᛶ.ᲁᲈᲁᛶ(-i, -i2, j));
        return r6.ᲀᛱᛶ(ᛴᛸᛶᛶ.ᛴᛱᛲᛵ(r8.ᛴᛱᛲᛵ + i, j), ᛴᛸᛶᛶ.ᲇᛸᛵᛶ(r8.ᛲᛲᛸᲈ + i2, j), ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᛲᛳᛱ((Object) this, (Object) r8, (byte) 2));
    }
}
