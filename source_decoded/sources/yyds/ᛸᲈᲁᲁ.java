package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲈᲁᲁ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛶᛸᲁᛴ ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛸᲈᲁᲁ(ᛶᛸᲁᛴ r1, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛶᛸᲁᛴ r2 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r2.ᲁᲈᲁᛶ(Boolean.TRUE);
                break;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r2.ᲁᲈᲁᛶ(Boolean.FALSE);
                break;
        }
        return r1;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛸᲈᲁᲁ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
            default:
                ((ᛸᲈᲁᲁ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
        }
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛶᛸᲁᛴ r1 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛸᲈᲁᲁ(r1, r3, (byte) 0);
            default:
                return new ᛸᲈᲁᲁ(r1, r3, (byte) 1);
        }
    }
}
