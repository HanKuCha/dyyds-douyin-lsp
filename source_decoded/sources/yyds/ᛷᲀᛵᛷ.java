package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲀᛵᛷ extends ᲈᛶᛱᲁ {
    public final Object ᛶᛲᲁᲀ;
    public final ᲁᲇᲇᛶ ᛷᲈᛸᲀ;
    public final ᛱᲈᲀᲈ ᲀᛵᛵᲁ;
    public final ᲁᛶᲁᲈ ᲁᲈᛳᛸ;

    public ᛷᲀᛵᛷ(ᛱᲈᲀᲈ r1, ᲁᲇᲇᛶ r2, ᲁᛶᲁᲈ r3, Object obj) {
        this.ᲀᛵᛵᲁ = r1;
        this.ᛷᲈᛸᲀ = r2;
        this.ᲁᲈᛳᛸ = r3;
        this.ᛶᛲᲁᲀ = obj;
    }

    @Override // yyds.ᲈᛶᛱᲁ
    public final void ᛶᛲᲁᲀ(Throwable th) {
        ᲁᛶᲁᲈ r6 = this.ᲁᲈᛳᛸ;
        ᲁᛶᲁᲈ r0 = ᛱᲈᲀᲈ.ᛳᛱᲈᛳ(r6);
        ᛱᲈᲀᲈ r1 = this.ᲀᛵᛵᲁ;
        ᲁᲇᲇᛶ r2 = this.ᛷᲈᛸᲀ;
        Object obj = this.ᛶᛲᲁᲀ;
        if (r0 == null || !r1.ᛸᲀᲇᛲ(r2, r0, obj)) {
            r2.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(new ᛸᛵᛴᲁ(2), 2);
            ᲁᛶᲁᲈ r7 = ᛱᲈᲀᲈ.ᛳᛱᲈᛳ(r6);
            if (r7 == null || !r1.ᛸᲀᲇᛲ(r2, r7, obj)) {
                r1.ᲁᛵᲀᛵ(r1.ᛶᲈᛸ(r2, obj));
            }
        }
    }

    @Override // yyds.ᲈᛶᛱᲁ
    public final boolean ᲁᲈᛳᛸ() {
        return false;
    }
}
