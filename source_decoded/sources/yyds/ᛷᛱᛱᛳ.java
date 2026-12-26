package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛱᛱᛳ extends ᲇᲇᛴ implements ᛶᲀᲇᲁ {
    public ᛳᛲᛶᛴ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᛴᲀᛵ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public long[] ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛳᛲᛶᛴ ᲁᛱᲇᛳ;
    public /* synthetic */ ᛲᛲᛷ ᲁᲈᛳᛸ;
    public ᛶᛴᲀᛵ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛷᛱᛱᛳ(ᛶᛴᲀᛵ r1, ᛳᛲᛶᛴ r2, ᛲᛲᛷ r3) {
        super(r3);
        this.ᛶᛲᲁᲀ = r1;
        this.ᲁᛱᲇᛳ = r2;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᲈᛴᛳᛲ r5;
        ᛶᛴᲀᛵ r3;
        long[] jArr;
        int i;
        ᛳᛲᛶᛴ r4;
        boolean z = this.ᛷᲈᛸᲀ;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            r5 = (ᲈᛴᛳᛲ) this.ᲁᲈᛳᛸ;
            r3 = this.ᛶᛲᲁᲀ;
            ᲁᲁᛷᛱ r11 = r3.ᛲᛲᛸᲈ;
            jArr = r11.ᲇᛲᛲᛳ;
            i = r11.ᲇᛸᛵᛶ;
            r4 = this.ᲁᛱᲇᛳ;
        } else {
            if (!z) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.ᲀᛵᛵᲁ;
            jArr = this.ᛸᛳᛱᛷ;
            r3 = this.ᲁᲈᲁᛶ;
            r4 = this.ᛲᛲᛸᲈ;
            r5 = (ᲈᛴᛳᛲ) this.ᲁᲈᛳᛸ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        if (i == Integer.MAX_VALUE) {
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
        r4.ᛲᛲᛸᲈ = i;
        Object obj2 = r3.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ[i];
        this.ᲁᲈᛳᛸ = r5;
        this.ᛲᛲᛸᲈ = r4;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = jArr;
        this.ᲀᛵᛵᲁ = i2;
        this.ᛷᲈᛸᲀ = true;
        r5.ᲇᛲᛲᛳ(obj2, this);
        return ᛱᲇᛶ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛷᛱᛱᛳ) ᲁᲈᛳᛸ((ᲈᛴᛳᛲ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        ᛷᛱᛱᛳ r0 = new ᛷᛱᛱᛳ(this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r4);
        r0.ᲁᲈᛳᛸ = (ᛲᛲᛷ) obj;
        return r0;
    }
}
