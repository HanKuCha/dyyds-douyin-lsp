package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᛵᲇ implements ᛱᲀᛶᲁ {
    public final /* synthetic */ boolean ᛲᛲᛸᲈ;
    public final /* synthetic */ ᲁᛸᲁᛸ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛷᛲᲁᛶ ᲁᲈᲁᛶ;

    public ᲈᛳᛵᲇ(ᲁᛸᲁᛸ r1, boolean z, ᛷᛲᲁᛶ r3) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = r3;
    }

    @Override // yyds.ᛱᲀᛶᲁ
    public final Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) {
        ᛶᲁᲀᲁ r5 = (ᛶᲁᲀᲁ) obj2;
        ((Number) obj3).intValue();
        r5.ᛷᲀᛸᛶ(-1525724089);
        Object obj4 = r5.ᛶᛲᲈᲈ();
        if (obj4 == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
            obj4 = new ᛶᛵᲁᛵ();
            r5.ᲇᛴᲈᲈ(obj4);
        }
        ᛶᛵᲁᛵ r4 = (ᛶᛵᲁᛵ) obj4;
        ᛶᲁᛵᛸ r3 = ᛲᛶᲁᛳ.ᛶᛴᛵᲁ(r4, this.ᛴᛱᛲᛵ).ᲇᛲᛲᛳ(new ᛷᲁᛱᛲ(r4, null, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ));
        r5.ᲇᲈᛱᛵ(false);
        return r3;
    }
}
