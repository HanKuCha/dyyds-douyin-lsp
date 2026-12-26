package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱᛱᛲ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛲᛸᛶᛲ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ = 0;
    public final /* synthetic */ ᛷᲁᲈᲈ ᲁᛱᲇᛳ;
    public /* synthetic */ Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᛱᛱᛲ(ᛲᛸᛶᛲ r2, ᛷᲁᲈᲈ r3, Object obj, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᛶᛲᲁᲀ = r2;
        this.ᲁᛱᲇᛳ = r3;
        this.ᲁᲈᛳᛸ = obj;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean z = this.ᛷᲈᛸᲀ;
                if (z) {
                    if (z) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r1;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛱᲀᛶᲁ r13 = this.ᛶᛲᲁᲀ.ᲀᛵᛵᲁ;
                Object obj2 = this.ᲁᲈᛳᛸ;
                this.ᛷᲈᛸᲀ = true;
                return r13.ᲇᛸᛵᛶ(this.ᲁᛱᲇᛳ, obj2, this) == r4 ? r4 : r1;
            default:
                boolean z2 = this.ᛷᲈᛸᲀ;
                if (z2) {
                    if (z2) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r1;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛷᲈᛱᲈ r8 = (ᛷᲈᛱᲈ) this.ᲁᲈᛳᛸ;
                ᛶᲀᛳᛲ r7 = new ᛶᲀᛳᛲ();
                ᛲᛸᛶᛲ r9 = this.ᛶᛲᲁᲀ;
                ᛴᛲᛲᛱ r14 = r9.ᛸᛳᛱᛷ;
                ᲈᲇᛴᛲ r6 = new ᲈᲇᛴᛲ(r7, r8, r9, this.ᲁᛱᲇᛳ, (byte) 0);
                this.ᛷᲈᛸᲀ = true;
                return r14.ᲁᛱᲇᛳ(r6, this) == r4 ? r4 : r1;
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
        return ((ᛶᛱᛱᛲ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r5) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛷᲁᲈᲈ r1 = this.ᲁᛱᲇᛳ;
        ᛲᛸᛶᛲ r2 = this.ᛶᛲᲁᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛶᛱᛱᛲ(r2, r1, this.ᲁᲈᛳᛸ, r5);
            default:
                ᛶᛱᛱᛲ r3 = new ᛶᛱᛱᛲ(r2, r1, r5);
                r3.ᲁᲈᛳᛸ = obj;
                return r3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᛱᛱᛲ(ᛲᛸᛶᛲ r2, ᛷᲁᲈᲈ r3, ᛲᛲᛷ r4) {
        super(2, r4);
        this.ᛶᛲᲁᲀ = r2;
        this.ᲁᛱᲇᛳ = r3;
    }
}
