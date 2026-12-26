package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛶᲇᛶ extends ᲀᛶᛲᲀ {
    public final /* synthetic */ ᛲᛲᛷ ᛷᲈᛸᲀ;
    public byte ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛶᲀᲇᲁ ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛶᲇᛶ(ᛲᛲᛷ r1, ᲁᲇᛷᛱ r2, ᛶᲀᲇᲁ r3, ᛲᛲᛷ r4) {
        super(r1, r2);
        this.ᲀᛵᛵᲁ = r3;
        this.ᛷᲈᛸᲀ = r4;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᛸᛳᛱᛷ;
        if (b == 0) {
            this.ᛸᛳᛱᛷ = (byte) 1;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛶᲀᲇᲁ r4 = this.ᲀᛵᛵᲁ;
            ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, r4);
            return r4.ᛴᛱᛲᛵ(this.ᛷᲈᛸᲀ, this);
        }
        if (b != 1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This coroutine had already completed");
            return null;
        }
        this.ᛸᛳᛱᛷ = (byte) 2;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        return obj;
    }
}
