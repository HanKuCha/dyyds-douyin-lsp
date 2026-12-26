package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛵᛶ {
    public final ᲀᛶᛵᲈ ᛶᛴᛵᲁ;
    public final /* synthetic */ ᲀᛳᛶᲁ ᲇᛲᛲᛳ;
    public final ᛳᛷᲀᛴ ᲈᛵᲇᛶ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(null);

    public ᛱᛲᛵᛶ(ᲀᛳᛶᲁ r1, ᲀᛶᛵᲈ r2, String str) {
        this.ᲇᛲᛲᛳ = r1;
        this.ᛶᛴᛵᲁ = r2;
    }

    public final ᛴᛱᲀᲀ ᛶᛴᛵᲁ(ᲀᛸᲁᛱ r9, ᲀᛸᲁᛱ r10) {
        ᛳᛷᲀᛴ r0 = this.ᲈᛵᲇᛶ;
        ᛴᛱᲀᲀ r1 = (ᛴᛱᲀᲀ) r0.getValue();
        ᲀᛳᛶᲁ r2 = this.ᲇᛲᛲᛳ;
        if (r1 == null) {
            Object obj = r10.ᲁᲈᲁᛶ(r2.ᲇᛲᛲᛳ());
            Object obj2 = r10.ᲁᲈᲁᛶ(r2.ᲇᛲᛲᛳ());
            ᲀᛶᛵᲈ r6 = this.ᛶᛴᛵᲁ;
            ᛴᛸᲁᛴ r5 = (ᛴᛸᲁᛴ) r6.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(obj2);
            r5.ᛸᛲᛵᲁ();
            ᲈᲈᲁᛲ r3 = new ᲈᲈᲁᛲ(r2, obj, r5, r6);
            r1 = new ᛴᛱᲀᲀ(this, r3, r9, r10);
            r0.setValue(r1);
            r2.ᛸᛳᛱᛷ.add(r3);
        }
        r1.ᲁᲈᲁᛶ = r10;
        r1.ᛲᛲᛸᲈ = r9;
        r1.ᛶᛴᛵᲁ(r2.ᛴᛱᛲᛵ());
        return r1;
    }
}
