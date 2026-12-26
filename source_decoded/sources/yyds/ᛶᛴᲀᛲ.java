package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᲀᛲ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲀᛸᲁᛱ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛶᛴᲀᛲ(ᛲᛲᛷ r1, ᲀᛸᲁᛱ r2, byte b) {
        super(2, r1);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = r2;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᲀᛸᲁᛱ r1 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                break;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                break;
        }
        return r1.ᲁᲈᲁᛶ(((ᲈᛳᛱᛱ) this.ᛷᲈᛸᲀ).ᛶᛴᛵᲁ());
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲈᛳᛱᛱ r3 = (ᲈᛳᛱᛱ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return ((ᛶᛴᲀᛲ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        byte b = this.ᲀᛵᛵᲁ;
        ᲀᛸᲁᛱ r2 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᛴᲀᛲ r0 = new ᛶᛴᲀᛲ(r4, r2, (byte) 0);
                r0.ᛷᲈᛸᲀ = obj;
                return r0;
            default:
                ᛶᛴᲀᛲ r1 = new ᛶᛴᲀᛲ(r4, r2, (byte) 1);
                r1.ᛷᲈᛸᲀ = obj;
                return r1;
        }
    }
}
