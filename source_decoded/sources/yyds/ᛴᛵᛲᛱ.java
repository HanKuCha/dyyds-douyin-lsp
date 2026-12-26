package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᛲᛱ extends ᛸᛶᛶᛳ implements ᛱᲀᛶᲁ {
    public final /* synthetic */ ᛵᛱᲇᛷ ᛶᛲᲁᲀ;
    public /* synthetic */ ᛷᲁᲈᲈ ᛷᲈᛸᲀ;
    public byte ᲀᛵᛵᲁ;
    public /* synthetic */ int ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛴᛵᛲᛱ(ᛵᛱᲇᛷ r1, ᛲᛲᛷ r2) {
        super(3, r2);
        this.ᛶᛲᲁᲀ = r1;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e A[PHI: r0
  0x005e: PHI (r0v3 yyds.ᛷᲁᲈᲈ) = (r0v2 yyds.ᛷᲁᲈᲈ), (r0v6 yyds.ᛷᲁᲈᲈ) binds: [B:23:0x005c, B:12:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (r0.ᛸᛲᛵᲁ(yyds.ᛲᛸᛷ.ᛴᛱᛲᛵ, r8) == r7) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        if (r0.ᛸᛲᛵᲁ(yyds.ᛲᛸᛷ.ᲁᲈᲁᛶ, r8) == r7) goto L28;
     */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᛷᲁᲈᲈ r0;
        byte b = this.ᲀᛵᛵᲁ;
        ᛱᲇᛶ r7 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (b == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            r0 = this.ᛷᲈᛸᲀ;
            if (this.ᲁᲈᛳᛸ > 0) {
                this.ᲀᛵᛵᲁ = (byte) 1;
            } else {
                this.ᛷᲈᛸᲀ = r0;
                this.ᲀᛵᛵᲁ = (byte) 2;
                if (ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(0L, this) != r7) {
                    this.ᛷᲈᛸᲀ = r0;
                    this.ᲀᛵᛵᲁ = (byte) 3;
                    if (r0.ᛸᛲᛵᲁ(ᛲᛸᛷ.ᛲᛲᛸᲈ, this) != r7) {
                        this.ᛷᲈᛸᲀ = r0;
                        this.ᲀᛵᛵᲁ = (byte) 4;
                        if (ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(Long.MAX_VALUE, this) != r7) {
                            this.ᛷᲈᛸᲀ = null;
                            this.ᲀᛵᛵᲁ = (byte) 5;
                        }
                    }
                }
            }
            return r7;
        }
        if (b != 1) {
            if (b == 2) {
                r0 = this.ᛷᲈᛸᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                this.ᛷᲈᛸᲀ = r0;
                this.ᲀᛵᛵᲁ = (byte) 3;
                if (r0.ᛸᛲᛵᲁ(ᛲᛸᛷ.ᛲᛲᛸᲈ, this) != r7) {
                    this.ᛷᲈᛸᲀ = r0;
                    this.ᲀᛵᛵᲁ = (byte) 4;
                    if (ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(Long.MAX_VALUE, this) != r7) {
                    }
                }
                return r7;
            }
            if (b == 3) {
                r0 = this.ᛷᲈᛸᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                this.ᛷᲈᛸᲀ = r0;
                this.ᲀᛵᛵᲁ = (byte) 4;
                if (ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(Long.MAX_VALUE, this) != r7) {
                }
                return r7;
            }
            if (b == 4) {
                r0 = this.ᛷᲈᛸᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            } else if (b != 5) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this.ᛷᲈᛸᲀ = null;
            this.ᲀᛵᛵᲁ = (byte) 5;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛱᲀᛶᲁ
    public final Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        ᛴᛵᛲᛱ r0 = new ᛴᛵᛲᛱ(this.ᛶᛲᲁᲀ, (ᛲᛲᛷ) obj3);
        r0.ᛷᲈᛸᲀ = (ᛷᲁᲈᲈ) obj;
        r0.ᲁᲈᛳᛸ = iIntValue;
        return r0.ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }
}
