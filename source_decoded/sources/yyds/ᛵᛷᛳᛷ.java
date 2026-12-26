package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛷᛳᛷ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛱᛶᛸᲁ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲈᛱᛴᲀ ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛱᲀᛶᲁ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛵᛷᛳᛷ(ᛱᲀᛶᲁ r1, ᛱᛶᛸᲁ r2, ᲈᛱᛴᲀ r3, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = r1;
        this.ᛶᛲᲁᲀ = r2;
        this.ᲁᛱᲇᛳ = r3;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲈᛱᛴᲀ r2 = this.ᲁᛱᲇᛳ;
        ᛱᛶᛸᲁ r3 = this.ᛶᛲᲁᲀ;
        ᛱᲀᛶᲁ r4 = this.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r7 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean z = this.ᛷᲈᛸᲀ;
                if (!z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛳᛵᛸᛲ r10 = new ᛳᛵᛸᛲ(r2.ᲇᛲᛲᛳ);
                    this.ᛷᲈᛸᲀ = true;
                    return r4.ᲇᛸᛵᛶ(r3, r10, this) == r7 ? r7 : r1;
                }
                if (z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r1;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.ᛷᲈᛸᲀ;
                if (!z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛳᛵᛸᛲ r11 = new ᛳᛵᛸᛲ(r2.ᲇᛲᛲᛳ);
                    this.ᛷᲈᛸᲀ = true;
                    return r4.ᲇᛸᛵᛶ(r3, r11, this) == r7 ? r7 : r1;
                }
                if (z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r1;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return ((ᛵᛷᛳᛷ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r9) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛵᛷᛳᛷ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r9, (byte) 0);
            default:
                return new ᛵᛷᛳᛷ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r9, (byte) 1);
        }
    }
}
