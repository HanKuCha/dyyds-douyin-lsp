package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛷᛲᲇ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᲈᲈᛴ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛶᛷᛲᲇ(ᛶᲈᲈᛴ r1, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws Throwable {
        byte b = this.ᲀᛵᛵᲁ;
        ᛶᲈᲈᛴ r1 = this.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean z = this.ᛷᲈᛸᲀ;
                if (!z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    this.ᛷᲈᛸᲀ = true;
                    Object obj2 = r1.ᲇᛴᲈᲈ(this);
                    return obj2 == r3 ? r3 : obj2;
                }
                if (z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return obj;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.ᛷᲈᛸᲀ;
                if (!z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    this.ᛷᲈᛸᲀ = true;
                    Object obj3 = r1.ᲇᛴᲈᲈ(this);
                    return obj3 == r3 ? r3 : obj3;
                }
                if (z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return obj;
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
        return ((ᛶᛷᛲᲇ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛶᲈᲈᛴ r1 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛶᛷᛲᲇ(r1, r3, (byte) 0);
            default:
                return new ᛶᛷᛲᲇ(r1, r3, (byte) 1);
        }
    }
}
