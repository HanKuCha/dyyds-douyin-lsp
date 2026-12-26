package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛶᲇᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛸᛵᛳᛳ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲀᛶᲇᲈ(ᛸᛵᛳᛳ r1, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛸᛵᛳᛳ r4 = this.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r7 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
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
                Float f = new Float(1.0f);
                ᲈᛸᛸᛵ r0 = ᛳᲁᛲᲁ.ᛱᛸᛷᛸ(300, new ᛴᛶᛲᲀ((byte) 25), 2);
                this.ᛷᲈᛸᲀ = true;
                return ᛸᛵᛳᛳ.ᛶᛴᛵᲁ(r4, f, r0, this) == r7 ? r7 : r1;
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
                Float f2 = new Float(0.0f);
                ᲈᛸᛸᛵ r2 = ᛳᲁᛲᲁ.ᛱᛸᛷᛸ(250, new ᛴᛶᛲᲀ((byte) 25), 2);
                this.ᛷᲈᛸᲀ = true;
                return ᛸᛵᛳᛳ.ᛶᛴᛵᲁ(r4, f2, r2, this) == r7 ? r7 : r1;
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
        return ((ᲀᛶᲇᲈ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲀᛶᲇᲈ(this.ᲁᲈᛳᛸ, r3, (byte) 0);
            default:
                return new ᲀᛶᲇᲈ(this.ᲁᲈᛳᛸ, r3, (byte) 1);
        }
    }
}
