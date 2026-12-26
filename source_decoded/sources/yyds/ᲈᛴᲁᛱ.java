package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛴᲁᛱ extends ᲈᲈᛵᛴ {
    public static final ᲈᛴᲁᛱ ᲇᛲᛲᛳ = new ᲈᛴᲁᛱ(0, 2, 1);

    @Override // yyds.ᲈᲈᛵᛴ
    public final void ᛶᛴᛵᲁ(ᲇᛱᲀᲇ r7, ᛸᛴᛶᲀ r8, ᛱᛵᲇᛱ r9, ᲈᲁᛴᛳ r10, ᛱᛷᛵᛱ r11) {
        int i;
        ᲀᛸᲇ r12 = (ᲀᛸᲇ) r7.ᛸᛲᛵᲁ(0);
        int i2 = r9.ᲇᛲᛲᛳ((ᛷᛳᲁᛵ) r7.ᛸᛲᛵᲁ(1));
        if (r9.ᲈᛶᛱᛳ >= i2) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Check failed");
        }
        ᛸᲁᲇᛱ.ᲇᲈᛷᲈ(r9, r8, i2);
        int i3 = r9.ᲈᛶᛱᛳ;
        int i4 = r9.ᛸᛴᲈᛳ;
        while (i4 >= 0 && !r9.ᛶᛱᛳᛸ(i4)) {
            i4 = r9.ᛱᛸᛷᛸ(r9.ᲈᛵᲇᛶ, i4);
        }
        int i5 = i4 + 1;
        int i6 = 0;
        while (i5 < i3) {
            if (r9.ᛵᲇᛴᲇ(i3, i5)) {
                if (r9.ᛶᛱᛳᛸ(i5)) {
                    i6 = 0;
                }
                i5++;
            } else {
                i6 += r9.ᛶᛱᛳᛸ(i5) ? 1 : r9.ᲈᛵᲇᛶ[(r9.ᛵᛷᛶ(i5) * 5) + 1] & 67108863;
                i5 += r9.ᲈᛶᛱᛳ(i5);
            }
        }
        while (true) {
            i = r9.ᲈᛶᛱᛳ;
            if (i >= i2) {
                break;
            }
            if (r9.ᛵᲇᛴᲇ(i2, i)) {
                int i7 = r9.ᲈᛶᛱᛳ;
                if (i7 < r9.ᛵᲇᛴᲇ && (r9.ᲈᛵᲇᛶ[(r9.ᛵᛷᛶ(i7) * 5) + 1] & 1073741824) != 0) {
                    r8.ᲈᛵᲇᛶ(r9.ᲇᲀᛴᛸ(r9.ᲈᛶᛱᛳ));
                    i6 = 0;
                }
                r9.ᛶᛵ();
            } else {
                i6 += r9.ᛵᛱᛲᛴ();
            }
        }
        if (i != i2) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Check failed");
        }
        r12.ᛶᛴᛵᲁ = i6;
    }
}
