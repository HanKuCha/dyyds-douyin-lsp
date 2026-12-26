package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᛴ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ long ᛶᛲᲁᲀ;
    public /* synthetic */ Object ᛷᲈᛸᲀ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲁᲁᲀᛶ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛸᛴ(ᲁᲁᲀᛶ r1, long j, ᛲᛲᛷ r4) {
        super(2, r4);
        this.ᲁᲈᛳᛸ = r1;
        this.ᛶᛲᲁᲀ = j;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        boolean z = this.ᲀᛵᛵᲁ;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛷᲈᛱᲈ r6 = (ᛷᲈᛱᲈ) this.ᛷᲈᛸᲀ;
            ᛱᲀᛶᲁ r0 = this.ᲁᲈᛳᛸ.ᛴᛸᲁᛷ;
            ᛳᛵᛸᛲ r2 = new ᛳᛵᛸᛲ(this.ᛶᛲᲁᲀ);
            this.ᲀᛵᛵᲁ = true;
            Object obj2 = r0.ᲇᛸᛵᛶ(r6, r2, this);
            ᛱᲇᛶ r7 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj2 == r7) {
                return r7;
            }
        } else {
            if (!z) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛵᛸᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r6) {
        ᛵᛸᛴ r0 = new ᛵᛸᛴ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r6);
        r0.ᛷᲈᛸᲀ = obj;
        return r0;
    }
}
