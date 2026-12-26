package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛱᛵᛶ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ long ᛷᲈᛸᲀ;
    public byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛴᛶᛵᲁ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛴᛱᛵᛶ(long j, ᛴᛶᛵᲁ r3, ᛲᛲᛷ r4) {
        super(2, r4);
        this.ᛷᲈᛸᲀ = j;
        this.ᲁᲈᛳᛸ = r3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if (yyds.ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(8, r10) == r7) goto L14;
     */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        long j = this.ᛷᲈᛸᲀ;
        ᛱᲇᛶ r7 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (b == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            this.ᲀᛵᛵᲁ = (byte) 1;
            if (ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(j - 8, this) != r7) {
            }
            return r7;
        }
        if (b == 1) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        } else {
            if (b != 2) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        ᛶᛴᛲᛵ r10 = this.ᲁᲈᛳᛸ.ᲁᲈᲁᛶ;
        if (r10 != null) {
            r10.ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(new ᛳᛲᛵᛴ(j)));
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        this.ᲀᛵᛵᲁ = (byte) 2;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛴᛱᛵᛶ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        return new ᛴᛱᛵᛶ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, r4);
    }
}
