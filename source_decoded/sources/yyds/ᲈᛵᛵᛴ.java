package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᛵᛴ extends ᲈᲈᛵᛴ {
    public static final ᲈᛵᛵᛴ ᲇᛲᛲᛳ = new ᲈᛵᛵᛴ(1, 0, 2);

    @Override // yyds.ᲈᲈᛵᛴ
    public final void ᛶᛴᛵᲁ(ᲇᛱᲀᲇ r2, ᛸᛴᛶᲀ r3, ᛱᛵᲇᛱ r4, ᲈᲁᛴᛳ r5, ᛱᛷᛵᛱ r6) {
        int i = r2.ᲇᛲᛲᛳ(0);
        int i2 = r4.ᛸᛴᲈᛳ;
        int i3 = r4.ᲇᛱᲈᛵ(r4.ᲈᛵᲇᛶ, r4.ᛵᛷᛶ(i2));
        int i4 = r4.ᛴᛱᛲᛵ(r4.ᲈᛵᲇᛶ, r4.ᛵᛷᛶ(i2 + 1));
        for (int iMax = Math.max(i3, i4 - i); iMax < i4; iMax++) {
            Object obj = r4.ᲇᛲᛲᛳ[r4.ᛲᛲᛸᲈ(iMax)];
            if (obj instanceof ᛷᲇᛸᛲ) {
                r5.ᛸᛲᛵᲁ((ᛷᲇᛸᛲ) obj);
            } else if (obj instanceof ᛸᛳᲇᲇ) {
                ((ᛸᛳᲇᲇ) obj).ᲇᛲᛲᛳ();
            }
        }
        if (i <= 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Check failed");
        }
        int i5 = r4.ᛸᛴᲈᛳ;
        int i6 = r4.ᲇᛱᲈᛵ(r4.ᲈᛵᲇᛶ, r4.ᛵᛷᛶ(i5));
        int i7 = r4.ᛴᛱᛲᛵ(r4.ᲈᛵᲇᛶ, r4.ᛵᛷᛶ(i5 + 1)) - i;
        if (i7 < i6) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Check failed");
        }
        r4.ᲁᛱᲀᲈ(i7, i, i5);
        int i8 = r4.ᛸᛳᛱᛷ;
        if (i8 >= i6) {
            r4.ᛸᛳᛱᛷ = i8 - i;
        }
    }
}
