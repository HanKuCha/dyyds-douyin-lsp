package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᛲᛱ extends ᲈᲈᛵᛴ {
    public static final ᛸᛲᛲᛱ ᲇᛲᛲᛳ = new ᛸᛲᛲᛱ(0, 0, 3);

    @Override // yyds.ᲈᲈᛵᛴ
    public final void ᛶᛴᛵᲁ(ᲇᛱᲀᲇ r1, ᛸᛴᛶᲀ r2, ᛱᛵᲇᛱ r3, ᲈᲁᛴᛳ r4, ᛱᛷᛵᛱ r5) {
        if (r3.ᲁᛱᲇᛳ != 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Cannot reset when inserting");
        }
        r3.ᲀᲈᛳᲁ();
        r3.ᲈᛶᛱᛳ = 0;
        r3.ᛵᲇᛴᲇ = r3.ᲁᛱᲇᛳ() - r3.ᲁᲈᲁᛶ;
        r3.ᛸᛳᛱᛷ = 0;
        r3.ᲀᛵᛵᲁ = 0;
        r3.ᛲᛴᲁᛷ = 0;
    }
}
