package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛳᛵᲀ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ long ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public ᲈᲇᛲᛶ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᛵᲁᛵ ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛲᛶᛵᛴ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᛳᛵᲀ(ᛲᛶᛵᛴ r1, long j, ᛶᛵᲁᛵ r4, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᲁᲈᛳᛸ = r1;
        this.ᛶᛲᲁᲀ = j;
        this.ᲁᛱᲇᛳ = r4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        if (r2.ᛶᛴᛵᲁ(r0, r7) == r6) goto L18;
     */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᲈᲇᛲᛶ r0;
        byte b = this.ᛷᲈᛸᲀ;
        ᛶᛵᲁᛵ r2 = this.ᲁᛱᲇᛳ;
        ᛱᲇᛶ r6 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (b == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            this.ᛷᲈᛸᲀ = (byte) 1;
            if (this.ᲁᲈᛳᛸ.ᛶᛱᛳᛸ(this) != r6) {
            }
            return r6;
        }
        if (b == 1) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        } else if (b == 2) {
            r0 = this.ᲀᛵᛵᲁ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            this.ᲀᛵᛵᲁ = null;
            this.ᛷᲈᛸᲀ = (byte) 3;
        } else {
            if (b != 3) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛸᛳᛶᛱ r8 = new ᛸᛳᛶᛱ();
        r0 = new ᲈᲇᛲᛶ();
        this.ᲀᛵᛵᲁ = r0;
        this.ᛷᲈᛸᲀ = (byte) 2;
        if (r2.ᛶᛴᛵᲁ(r8, this) != r6) {
            this.ᲀᛵᛵᲁ = null;
            this.ᛷᲈᛸᲀ = (byte) 3;
        }
        return r6;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᲁᛳᛵᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r8) {
        return new ᲁᛳᛵᲀ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r8);
    }
}
