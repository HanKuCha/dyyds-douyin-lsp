package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲀᲇᲀ extends ᲁᛱᛵᲁ implements ᛶᲀᛲᛶ {
    public float ᛵᲇᛴᲇ;
    public float ᲈᛶᛱᛳ;

    @Override // yyds.ᛶᲀᛲᛶ
    public final ᛸᛳᛸᛷ ᲇᛸᛵᛶ(ᛶᛷᛶᲁ r5, ᛲᲈᲀᲇ r6, long j) {
        int i;
        int i2;
        if (Float.isNaN(this.ᲈᛶᛱᛳ) || ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j) != 0) {
            i = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j);
        } else {
            int i3 = r5.ᛲᲀᛳᛶ(this.ᲈᛶᛱᛳ);
            i = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
            if (i3 < 0) {
                i3 = 0;
            }
            if (i3 <= i) {
                i = i3;
            }
        }
        int i4 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
        if (Float.isNaN(this.ᛵᲇᛴᲇ) || ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j) != 0) {
            i2 = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j);
        } else {
            int i5 = r5.ᛲᲀᛳᛶ(this.ᛵᲇᛴᲇ);
            i2 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
            int i6 = i5 >= 0 ? i5 : 0;
            if (i6 <= i2) {
                i2 = i6;
            }
        }
        ᛳᛱ r4 = r6.ᲇᛸᛵᛶ(ᛴᛸᛶᛶ.ᛶᛴᛵᲁ(i, i4, i2, ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j)));
        return r5.ᲀᛱᛶ(r4.ᛴᛱᛲᛵ, r4.ᛲᛲᛸᲈ, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᛳᛱᛱᛷ(r4, (byte) 3));
    }
}
