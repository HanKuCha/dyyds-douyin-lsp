package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲇᛸᛳ extends ᲈᛱᛱᛶ {
    public ᛱᛸᲈ ᛸᛲᛵᲁ;

    @Override // yyds.ᲈᛱᛱᛶ
    public final void ᲇᛲᛲᛳ(Object obj, Object obj2) {
        ᛳᛶᛴᲁ r2 = (ᛳᛶᛴᲁ) obj2;
        ᛱᛸᲈ r0 = this.ᛸᛲᛵᲁ;
        if (r0 == null || r2 == null) {
            return;
        }
        r0.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ(r2, true);
    }

    @Override // yyds.ᲈᛱᛱᛶ
    public final int ᲈᛵᲇᛶ(Object obj) {
        ᛳᛶᛴᲁ r1 = (ᛳᛶᛴᲁ) obj;
        if (r1 == null) {
            return 1;
        }
        return r1.ᲈᛵᲇᛶ();
    }
}
