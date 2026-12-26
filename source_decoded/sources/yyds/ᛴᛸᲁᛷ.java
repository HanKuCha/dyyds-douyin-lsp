package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛸᲁᛷ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛸᛳᛶᛱ ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛳᛲᛸᲁ ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛶᛵᲁᛵ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛴᛸᲁᛷ(ᛶᛵᲁᛵ r1, ᛸᛳᛶᛱ r2, ᛳᛲᛸᲁ r3, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = r1;
        this.ᛶᛲᲁᲀ = r2;
        this.ᲁᛱᲇᛳ = r3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (r3.ᛶᛴᛵᲁ(r9, r10) == r6) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        if (r3.ᛶᛴᛵᲁ(r9, r10) == r6) goto L29;
     */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛳᛲᛸᲁ r2 = this.ᲁᛱᲇᛳ;
        ᛶᛵᲁᛵ r3 = this.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r6 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        ᛸᛳᛶᛱ r9 = this.ᛶᛲᲁᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                byte b2 = this.ᛷᲈᛸᲀ;
                if (b2 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    long j = ᛵᛴᛵ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = (byte) 1;
                    if (ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(j, this) != r6) {
                    }
                    return r6;
                }
                if (b2 == 1) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                } else {
                    if (b2 != 2) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                }
                r2.ᲀᲈᛳᲁ = r9;
                return r1;
                this.ᛷᲈᛸᲀ = (byte) 2;
                break;
            default:
                byte b3 = this.ᛷᲈᛸᲀ;
                if (b3 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    long j2 = ᛵᛴᛵ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = (byte) 1;
                    if (ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(j2, this) != r6) {
                    }
                    return r6;
                }
                if (b3 == 1) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                } else {
                    if (b3 != 2) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                }
                r2.ᲇᲀᛴᛸ = r9;
                return r1;
                this.ᛷᲈᛸᲀ = (byte) 2;
                break;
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
        return ((ᛴᛸᲁᛷ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r9) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛴᛸᲁᛷ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r9, (byte) 0);
            default:
                return new ᛴᛸᲁᛷ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r9, (byte) 1);
        }
    }
}
