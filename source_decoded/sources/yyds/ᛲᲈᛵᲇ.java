package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲈᛵᲇ extends ᛸᛶᛶᛳ implements ᛱᲀᛶᲁ {
    public final /* synthetic */ byte ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛲᲈᛵᲇ(int i, ᛲᛲᛷ r2, byte b) {
        super(i, r2);
        this.ᲀᛵᛵᲁ = b;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r0 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                break;
            case 1:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                break;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                break;
        }
        return r0;
    }

    @Override // yyds.ᛱᲀᛶᲁ
    public final Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r0 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        int i = 3;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                long j = ((ᛳᛵᛸᛲ) obj2).ᛶᛴᛵᲁ;
                new ᛲᲈᛵᲇ(i, (ᛲᛲᛷ) obj3, (byte) 0).ᛲᛴᲁᛷ(r0);
                break;
            case 1:
                ((Number) obj2).floatValue();
                new ᛲᲈᛵᲇ(i, (ᛲᛲᛷ) obj3, (byte) 1).ᛲᛴᲁᛷ(r0);
                break;
            default:
                long j2 = ((ᛳᛵᛸᛲ) obj2).ᛶᛴᛵᲁ;
                new ᛲᲈᛵᲇ(i, (ᛲᛲᛷ) obj3, (byte) 2).ᛲᛴᲁᛷ(r0);
                break;
        }
        return r0;
    }
}
