package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛸᛲᛸ extends ᛸᛶᛶᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ String ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛶᛲᲈᲁ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲀᛸᲁᛱ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᛸᛲᛸ(ᛶᛲᲈᲁ r1, String str, ᲀᛸᲁᛱ r3, ᛲᛲᛷ r4) {
        super(1, r4);
        this.ᲀᛵᛵᲁ = r1;
        this.ᛷᲈᛸᲀ = str;
        this.ᲁᲈᛳᛸ = r3;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᛷᛱᲁᛵ r2 = this.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(this.ᛷᲈᛸᲀ);
        try {
            Object obj2 = this.ᲁᲈᛳᛸ.ᲁᲈᲁᛶ(r2);
            ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r2, null);
            return obj2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r2, th);
                throw th2;
            }
        }
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        String str = this.ᛷᲈᛸᲀ;
        ᲀᛸᲁᛱ r2 = this.ᲁᲈᛳᛸ;
        return new ᛶᛸᛲᛸ(this.ᲀᛵᛵᲁ, str, r2, (ᛲᛲᛷ) obj).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }
}
