package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛳᲈᲀ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛷᛷᛳᛸ ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛷᛳᛳᲀ ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛷᛳᲈᲀ(ᛷᛳᛳᲀ r1, ᛷᛷᛳᛸ r2, ᛷᛷᛳᛸ r3, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = r1;
        this.ᲁᲈᛳᛸ = r2;
        this.ᛶᛲᲁᲀ = r3;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᛷᛳᛸ r2 = this.ᛶᛲᲁᲀ;
        ᛷᛷᛳᛸ r3 = this.ᲁᲈᛳᛸ;
        ᛷᛳᛳᲀ r4 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                int i = r3.ᛴᛱᛲᛵ;
                r4.ᲈᛵᲇᛶ(i, r2.ᛴᛱᛲᛵ);
                r4.ᲇᛲᛲᛳ(i);
                break;
            case 1:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                int i2 = r3.ᛴᛱᛲᛵ;
                r4.ᲈᛵᲇᛶ(i2, r2.ᛴᛱᛲᛵ);
                r4.ᲇᛲᛲᛳ(i2);
                break;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                int i3 = r3.ᛴᛱᛲᛵ;
                r4.ᲈᛵᲇᛶ(i3, r2.ᛴᛱᛲᛵ);
                r4.ᲇᛲᛲᛳ(i3);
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
                ((ᛷᛳᲈᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
            case 1:
                ((ᛷᛳᲈᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
            default:
                ((ᛷᛳᲈᲀ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
        }
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r9) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛷᛳᲈᲀ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r9, (byte) 0);
            case 1:
                return new ᛷᛳᲈᲀ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r9, (byte) 1);
            default:
                return new ᛷᛳᲈᲀ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r9, (byte) 2);
        }
    }
}
