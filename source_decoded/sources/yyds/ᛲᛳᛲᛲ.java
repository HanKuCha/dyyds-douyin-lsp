package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛳᛲᛲ extends ᲈᲈᛵᛴ {
    public static final ᛲᛳᛲᛲ ᲇᛲᛲᛳ = new ᛲᛳᛲᛲ(0, 2, 1);

    @Override // yyds.ᲈᲈᛵᛴ
    public final void ᛶᛴᛵᲁ(ᲇᛱᲀᲇ r3, ᛸᛴᛶᲀ r4, ᛱᛵᲇᛱ r5, ᲈᲁᛴᛳ r6, ᛱᛷᛵᛱ r7) {
        ᛷᛳᲁᛵ r2 = (ᛷᛳᲁᛵ) r3.ᛸᛲᛵᲁ(0);
        Object obj = r3.ᛸᛲᛵᲁ(1);
        if (obj instanceof ᛷᲇᛸᛲ) {
            ᛷᲇᛸᛲ r8 = (ᛷᲇᛸᛲ) obj;
            ((ᛵᲈᛴᛳ) r6.ᲀᛵᛵᲁ).ᲈᛵᲇᛶ(r8);
            ((ᛷᛲᛱᲇ) r6.ᛸᛳᛱᛷ).ᛶᛴᛵᲁ(r8);
        }
        if (r5.ᲁᛱᲇᛳ != 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Can only append a slot if not current inserting");
        }
        int i = r5.ᛸᛳᛱᛷ;
        int i2 = r5.ᲀᛵᛵᲁ;
        int i3 = r5.ᲇᛲᛲᛳ(r2);
        int i4 = r5.ᛴᛱᛲᛵ(r5.ᲈᛵᲇᛶ, r5.ᛵᛷᛶ(i3 + 1));
        r5.ᛸᛳᛱᛷ = i4;
        r5.ᲀᛵᛵᲁ = i4;
        r5.ᲈᛴᛱᲇ(1, i3);
        if (i >= i4) {
            i++;
            i2++;
        }
        r5.ᲇᛲᛲᛳ[i4] = obj;
        r5.ᛸᛳᛱᛷ = i;
        r5.ᲀᛵᛵᲁ = i2;
    }
}
