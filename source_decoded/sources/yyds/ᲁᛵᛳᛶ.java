package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛵᛳᛶ implements ᲇᛳᛲᛵ {
    public final /* synthetic */ ᛷᲈᲁᛱ ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public ᲁᛵᛳᛶ(ᛷᲈᲁᛱ r1, Object obj) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = obj;
        int[] iArr = ᲈᲀᛶᛸ.ᛶᛴᛵᲁ;
        new ᲇᲈᲈᲇ();
    }

    @Override // yyds.ᲇᛳᛲᛵ
    public final void ᛶᛴᛵᲁ() {
        ᛷᲈᲁᛱ r0 = this.ᛶᛴᛵᲁ;
        ᲀᛷᲈᲁ r1 = r0.ᛴᛱᛲᛵ;
        r0.ᲇᛸᛵᛶ();
        ᛴᲀᛶᛷ r2 = r0.ᲁᛱᲇᛳ;
        Object obj = this.ᲈᛵᲇᛶ;
        ᲀᛷᲈᲁ r3 = (ᲀᛷᲈᲁ) r2.ᲀᛵᛵᲁ(obj);
        if (r3 != null) {
            if (r0.ᲁᛵᲀᛵ <= 0) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("No pre-composed items to dispose");
            }
            int i = ((ᛳᛶᛸᲀ) r1.ᛶᛲᲁᲀ()).ᛴᛱᛲᛵ.ᛸᛳᛱᛷ(r3);
            if (i < ((ᛳᛶᛸᲀ) r1.ᛶᛲᲁᲀ()).ᛴᛱᛲᛵ.ᲁᲈᲁᛶ - r0.ᲁᛵᲀᛵ) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Item is not in pre-composed item range");
            }
            r0.ᛸᛳᛶᲁ++;
            r0.ᲁᛵᲀᛵ--;
            int i2 = (((ᛳᛶᛸᲀ) r1.ᛶᛲᲁᲀ()).ᛴᛱᛲᛵ.ᲁᲈᲁᛶ - r0.ᲁᛵᲀᛵ) - r0.ᛸᛳᛶᲁ;
            r0.ᛲᛲᛸᲈ(i, i2);
            r0.ᛸᛲᛵᲁ(i2);
        }
        if (r0.ᛵᛷᛶ.ᲁᲈᲁᛶ(obj)) {
            ᲀᛷᲈᲁ.ᛶᛱᛸᛲ(r1, true, 6);
        }
    }
}
