package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᛵᛸ extends ᛸᛶᛶᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᲀᛷᛶᛳ ᛷᲈᛸᲀ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲈᛶᛶᛱ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛸᛵᛸ(ᲀᛷᛶᛳ r1, ᲈᛶᛶᛱ r2, ᛲᛲᛷ r3) {
        super(1, r3);
        this.ᛷᲈᛸᲀ = r1;
        this.ᲁᲈᛳᛸ = r2;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        boolean z = this.ᲀᛵᛵᲁ;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᲇᛸᛲᲁ r4 = ᲇᛸᛲᲁ.ᛶᛴᛵᲁ;
            this.ᲀᛵᛵᲁ = true;
            obj = r4.ᲇᛲᛲᛳ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this);
            ᛱᲇᛶ r3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r3) {
                return r3;
            }
        } else {
            if (!z) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        String str = (String) obj;
        if (str != null) {
            return new ᛱᲀᛱᲇ(str);
        }
        return null;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        return new ᛱᛸᛵᛸ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, (ᛲᛲᛷ) obj).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }
}
