package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛸᛳᛶᛱ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᛵᲁᛵ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᛵ(ᛸᛳᛶᛱ r2, ᛶᛵᲁᛵ r3, ᛲᛲᛷ r4) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = (byte) 0;
        this.ᛶᛲᲁᲀ = r2;
        this.ᲁᲈᛳᛸ = r3;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛸᛳᛶᛱ r1 = this.ᛶᛲᲁᲀ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛶᛵᲁᛵ r3 = this.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r6 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean z = this.ᛷᲈᛸᲀ;
                if (!z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᲇᛲᛶ r9 = new ᲈᲇᛲᛶ();
                    this.ᛷᲈᛸᲀ = true;
                    return r3.ᛶᛴᛵᲁ(r9, this) == r6 ? r6 : r2;
                }
                if (z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r2;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.ᛷᲈᛸᲀ;
                if (!z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    this.ᛷᲈᛸᲀ = true;
                    return r3.ᛶᛴᛵᲁ(r1, this) == r6 ? r6 : r2;
                }
                if (z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r2;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.ᛷᲈᛸᲀ;
                if (!z3) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    this.ᛷᲈᛸᲀ = true;
                    return r3.ᛶᛴᛵᲁ(r1, this) == r6 ? r6 : r2;
                }
                if (z3) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r2;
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
            case 1:
                break;
        }
        return ((ᛶᛵ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛸᛳᛶᛱ r0 = this.ᛶᛲᲁᲀ;
        ᛶᛵᲁᛵ r2 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛶᛵ(r0, r2, r4);
            case 1:
                return new ᛶᛵ(r2, r0, r4, (byte) 1);
            default:
                return new ᛶᛵ(r2, r0, r4, (byte) 2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛶᛵ(ᛶᛵᲁᛵ r1, ᛸᛳᛶᛱ r2, ᛲᛲᛷ r3, byte b) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = r1;
        this.ᛶᛲᲁᲀ = r2;
    }
}
