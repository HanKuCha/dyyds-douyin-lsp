package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛴᛷᲇ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ boolean ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛷᛲᲁᛶ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᛴᛷᲇ(boolean z, ᛷᛲᲁᛶ r2) {
        super(1);
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = r2;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        ᛱᲇᛶᛲ r2 = (ᛱᲇᛶᛲ) obj;
        boolean z = !this.ᛲᛲᛸᲈ && ((Boolean) this.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ()).booleanValue();
        if (r2.ᛵᛷᛶ != z) {
            r2.ᛴᛱᛲᛵ |= 16384;
            r2.ᛵᛷᛶ = z;
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
