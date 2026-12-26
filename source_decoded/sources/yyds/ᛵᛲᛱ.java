package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛲᛱ implements ᛵᲀᛷᛸ {
    public ᲀᛸᲁᛱ ᛴᛱᛲᛵ;

    @Override // yyds.ᛵᲀᛷᛸ
    public final void ᛸᛲᛵᲁ(ᲀᛲᲁᛸ r3) {
        Object obj;
        try {
            this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(r3);
            obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th2 != null) {
            ᛳᛲᛴᲀ.ᛱᛸᛷᛸ("Hook before failed: " + th2.getMessage(), th2);
        }
    }

    @Override // yyds.ᛵᲀᛷᛸ
    public final void ᲁᲈᛳᛸ(ᲀᛶᲀᛶ r1) {
    }
}
