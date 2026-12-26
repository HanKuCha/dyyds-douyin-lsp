package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲈᲁ extends ᲈᲈᛵᛴ {
    public static final ᲇᲈᲁ ᲇᛲᛲᛳ = new ᲇᲈᲁ(0, 3, 1);

    @Override // yyds.ᲈᲈᛵᛴ
    public final void ᛶᛴᛵᲁ(ᲇᛱᲀᲇ r7, ᛸᛴᛶᲀ r8, ᛱᛵᲇᛱ r9, ᲈᲁᛴᛳ r10, ᛱᛷᛵᛱ r11) {
        ᲇᛱᛳᛶ r4;
        ᛲᛶᲀ r0 = (ᛲᛶᲀ) r7.ᛸᛲᛵᲁ(1);
        ᛷᛳᲁᛵ r2 = (ᛷᛳᲁᛵ) r7.ᛸᛲᛵᲁ(0);
        ᛷᛲᲀᛴ r12 = (ᛷᛲᲀᛴ) r7.ᛸᛲᛵᲁ(2);
        ᛱᛵᲇᛱ r3 = r0.ᛸᛲᛵᲁ();
        if (r11 != null) {
            try {
                r4 = new ᲇᛱᛳᛶ((Object) r11, (Object) r9, (byte) 6);
            } catch (Throwable th) {
                r3.ᲇᛸᛵᛶ(false);
                throw th;
            }
        } else {
            r4 = null;
        }
        if (!r12.ᛴᛱᛲᛵ.ᛵᛱᛲᛴ()) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        r12.ᲇᛸᛵᛶ.ᛷᲀᛴᛱ(r8, r3, r10, r4);
        r3.ᲇᛸᛵᛶ(true);
        r9.ᛸᛲᛵᲁ();
        r2.getClass();
        r9.ᛳᲈᲁᛲ(r0, r0.ᛶᛴᛵᲁ(r2));
        r9.ᲀᛵᛵᲁ();
    }
}
