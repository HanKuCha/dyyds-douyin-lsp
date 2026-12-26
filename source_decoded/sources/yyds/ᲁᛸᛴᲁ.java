package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᛴᲁ extends ᛸᛶᛶᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᛸᛵᛳᛳ ᛷᲈᛸᲀ;
    public byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛳᛵᛱᛷ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᛸᛴᲁ(ᛸᛵᛳᛳ r1, ᛳᛵᛱᛷ r2, ᛲᛲᛷ r3) {
        super(1, r3);
        this.ᛷᲈᛸᲀ = r1;
        this.ᲁᲈᛳᛸ = r2;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r6 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛱᲇᛶ r9 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (b == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            Float f = new Float(0.0f);
            ᲈᛸᛸᛵ r10 = ᛳᲁᛲᲁ.ᛱᛸᛷᛸ(150, null, 6);
            this.ᲀᛵᛵᲁ = (byte) 1;
            if (ᛸᛵᛳᛳ.ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ, f, r10, this) != r9) {
            }
        }
        if (b != 1) {
            if (b == 2) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return r6;
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᛳᛵᛱᛷ r0 = this.ᲁᲈᛳᛸ;
        float f2 = r0.ᛲᛲᛸᲈ();
        ᲈᛸᛸᛵ r11 = ᛳᲁᛲᲁ.ᛱᛸᛷᛸ(150, null, 6);
        ᲁᲈᛳᛸ r1 = new ᲁᲈᛳᛸ(r0, (byte) 3);
        this.ᲀᛵᛵᲁ = (byte) 2;
        ᲀᛶᛵᲈ r12 = ᛱᲈᛳᛲ.ᛸᛲᛵᲁ;
        Float f3 = new Float(f2);
        Float f4 = new Float(1.0f);
        Float f5 = new Float(0.0f);
        ᲀᛸᲁᛱ r2 = r12.ᛴᛱᛲᛵ;
        ᛴᛸᲁᛴ r3 = (ᛴᛸᲁᛴ) r2.ᲁᲈᲁᛶ(f5);
        if (r3 == null) {
            r3 = ((ᛴᛸᲁᛴ) r2.ᲁᲈᲁᛶ(f3)).ᲇᛲᛲᛳ();
        }
        ᛴᛸᲁᛴ r15 = r3;
        Object obj2 = ᛶᛵᲈ.ᲈᛵᲇᛶ(new ᛲᲈᲇᛷ(f3, r15, 56), new ᲈᛸᛵᲈ(r11, r12, f3, f4, r15), Long.MIN_VALUE, new ᛸᛲᲁᲀ(r1, (byte) 29), this);
        if (obj2 != r9) {
            obj2 = r6;
        }
        if (obj2 != r9) {
            obj2 = r6;
        }
        return obj2 == r9 ? r9 : r6;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        return new ᲁᛸᛴᲁ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, (ᛲᛲᛷ) obj).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }
}
