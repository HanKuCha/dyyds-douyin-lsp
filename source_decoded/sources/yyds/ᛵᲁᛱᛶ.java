package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲁᛱᛶ extends ᛵᲁᛴᛳ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ boolean ᛲᛲᛸᲈ;
    public final /* synthetic */ String ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲇᛱᛳᛶ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᲁᛱᛶ(boolean z, ᲇᛱᛳᛶ r2, String str) {
        super(0);
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = str;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        if (this.ᛲᛲᛸᲈ) {
            ᲇᛱᛳᛶ r0 = this.ᲁᲈᲁᛶ;
            String str = this.ᛸᛳᛱᛷ;
            ᲇᲀᛲᛱ r1 = (ᲇᲀᛲᛱ) r0.ᛲᛲᛸᲈ;
            synchronized (r1.ᲇᛲᛲᛳ) {
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
