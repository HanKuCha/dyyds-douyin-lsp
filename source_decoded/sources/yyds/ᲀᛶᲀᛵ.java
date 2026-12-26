package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛶᲀᛵ extends ᛵᲁᛴᛳ implements ᛱᲀᛶᲁ {
    public final /* synthetic */ ᲀᛸᲁᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᲀᛳᛶᲁ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲀᛶᲀᛵ(ᲀᛸᲁᛱ r1, ᲀᛳᛶᲁ r2) {
        super(3);
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = r2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0032  */
    @Override // yyds.ᛱᲀᛶᲁ
    public final Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) {
        long j;
        ᛱ r8 = (ᛱ) obj;
        ᛳᛱ r9 = ((ᛲᲈᲀᲇ) obj2).ᲇᛸᛵᛶ(((ᛴᲁᛸᛵ) obj3).ᛶᛴᛵᲁ);
        if (r8.ᲁᛱᲇᛳ()) {
            if (((Boolean) this.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(this.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ.getValue())).booleanValue()) {
                j = (((long) r9.ᛴᛱᛲᛵ) << 32) | (((long) r9.ᛲᛲᛸᲈ) & 4294967295L);
            } else {
                j = 0;
            }
        } else {
            j = (((long) r9.ᛴᛱᛲᛵ) << 32) | (((long) r9.ᛲᛲᛸᲈ) & 4294967295L);
        }
        return r8.ᲀᛱᛶ((int) (j >> 32), (int) (j & 4294967295L), ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᛷᛲᲁᛳ(r9, (byte) 1));
    }
}
