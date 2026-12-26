package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛸᛳᛴ extends ᛸᛶᛶᛳ implements ᛱᲀᛶᲁ {
    public final /* synthetic */ ᛶᲀᲇᲁ ᛶᛲᲁᲀ;
    public /* synthetic */ ᛷᲁᲈᲈ ᛷᲈᛸᲀ;
    public byte ᲀᛵᛵᲁ;
    public /* synthetic */ Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᛸᛳᛴ(ᛶᲀᲇᲁ r1, ᛲᛲᛷ r2) {
        super(3, r2);
        this.ᛶᛲᲁᲀ = r1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        if (r0.ᛸᛲᛵᲁ(r6, r5) == r4) goto L14;
     */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᛷᲁᲈᲈ r0;
        byte b = this.ᲀᛵᛵᲁ;
        ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (b != 0) {
            if (b == 1) {
                r0 = this.ᛷᲈᛸᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            } else {
                if (b != 2) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            }
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        r0 = this.ᛷᲈᛸᲀ;
        Object obj2 = this.ᲁᲈᛳᛸ;
        this.ᛷᲈᛸᲀ = r0;
        this.ᲀᛵᛵᲁ = (byte) 1;
        obj = this.ᛶᛲᲁᲀ.ᛴᛱᛲᛵ(obj2, this);
        if (obj != r4) {
        }
        return r4;
        this.ᛷᲈᛸᲀ = null;
        this.ᲀᛵᛵᲁ = (byte) 2;
    }

    @Override // yyds.ᛱᲀᛶᲁ
    public final Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) {
        ᛸᛸᛳᛴ r0 = new ᛸᛸᛳᛴ(this.ᛶᛲᲁᲀ, (ᛲᛲᛷ) obj3);
        r0.ᛷᲈᛸᲀ = (ᛷᲁᲈᲈ) obj;
        r0.ᲁᲈᛳᛸ = obj2;
        return r0.ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }
}
