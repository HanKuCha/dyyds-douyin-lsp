package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛲᛸᲇ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲈᛲᛸᲇ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        long j;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛴᛴᲀᛳ) this.ᛲᛲᛸᲈ).cancel();
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                ᛶᛳᛶᛳ r6 = (ᛶᛳᛶᛳ) obj;
                synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                    j = ᛲᲁᲈᲇ.ᲇᛸᛵᛶ;
                    ᛲᲁᲈᲇ.ᲇᛸᛵᛶ = 1 + j;
                }
                return new ᛷᛱᛷᛸ(j, r6, (ᲀᛸᲁᛱ) this.ᛲᛲᛸᲈ);
            case 2:
                ᲀᛷᛳᲇ r7 = (ᲀᛷᛳᲇ) obj;
                long j2 = r7.ᛶᛴᛵᲁ;
                ((ᛶᛴᛶᛵ) this.ᛲᛲᛸᲈ).setValue(r7);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                return Boolean.valueOf(((ᛱᛷᛴᛷ) obj).ᛶᛴᛵᲁ == ((ᛱᛷᛴᛷ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ);
        }
    }
}
