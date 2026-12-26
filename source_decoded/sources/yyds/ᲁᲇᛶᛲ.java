package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲇᛶᛲ extends ᲁᛱᛵᲁ implements ᛶᲀᛲᛶ {
    public float ᛵᲇᛴᲇ;
    public int ᲈᛶᛱᛳ;

    @Override // yyds.ᛶᲀᛲᛶ
    public final ᛸᛳᛸᛷ ᲇᛸᛵᛶ(ᛶᛷᛶᲁ r6, ᛲᲈᲀᲇ r7, long j) {
        int i;
        int i2;
        int i3;
        int i4;
        if (!ᛴᲁᛸᛵ.ᲇᛲᛲᛳ(j) || this.ᲈᛶᛱᛳ == 1) {
            i = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j);
            i2 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
        } else {
            int iRound = Math.round(ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j) * this.ᛵᲇᛴᲇ);
            int i5 = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j);
            i = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
            if (iRound < i5) {
                iRound = i5;
            }
            if (iRound <= i) {
                i = iRound;
            }
            i2 = i;
        }
        if (!ᛴᲁᛸᛵ.ᲈᛵᲇᛶ(j) || this.ᲈᛶᛱᛳ == 2) {
            int i6 = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j);
            int i7 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
            i3 = i6;
            i4 = i7;
        } else {
            int iRound2 = Math.round(ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j) * this.ᛵᲇᛴᲇ);
            int i8 = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j);
            i3 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
            if (iRound2 < i8) {
                iRound2 = i8;
            }
            if (iRound2 <= i3) {
                i3 = iRound2;
            }
            i4 = i3;
        }
        ᛳᛱ r5 = r7.ᲇᛸᛵᛶ(ᛴᛸᛶᛶ.ᛶᛴᛵᲁ(i, i2, i3, i4));
        return r6.ᲀᛱᛶ(r5.ᛴᛱᛲᛵ, r5.ᛲᛲᛸᲈ, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᛳᛱᛱᛷ(r5, (byte) 0));
    }
}
