package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛲᛵᲁ extends ᲇᲇᛴ implements ᛶᲀᲇᲁ {
    public boolean ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛲᲈᛵᲇ ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛷᲈᛱᲈ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛱᛶᛸᲁ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲀᛸᲁᛱ ᲁᲈᛳᛸ;
    public /* synthetic */ ᛲᛲᛷ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛲᛵᲁ(ᛷᲈᛱᲈ r1, ᛱᛶᛸᲁ r2, ᛲᲈᛵᲇ r3, ᲀᛸᲁᛱ r4, ᛲᛲᛷ r5) {
        super(r5);
        this.ᛸᛳᛱᛷ = r1;
        this.ᲀᛵᛵᲁ = r2;
        this.ᛷᲈᛸᲀ = r3;
        this.ᲁᲈᛳᛸ = r4;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws Throwable {
        boolean z = this.ᛲᛲᛸᲈ;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛴᛶᛵᲁ r2 = (ᛴᛶᛵᲁ) this.ᲁᲈᲁᛶ;
            this.ᛲᛲᛸᲈ = true;
            Object obj2 = ᛴᛵᛶᲁ.ᛲᛲᛸᲈ(r2, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this);
            ᛱᲇᛶ r9 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj2 == r9) {
                return r9;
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
        return ((ᛲᛲᛵᲁ) ᲁᲈᛳᛸ((ᛴᛶᛵᲁ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r8) {
        ᛲᛲᛵᲁ r0 = new ᛲᛲᛵᲁ(this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, r8);
        r0.ᲁᲈᲁᛶ = (ᛲᛲᛷ) obj;
        return r0;
    }
}
