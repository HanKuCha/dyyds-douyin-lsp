package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲁᲇ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛸᛳᛶᛱ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛳᛲᛸᲁ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛳᲁᲇ(ᛳᛲᛸᲁ r1, ᛸᛳᛶᛱ r2, ᛲᛲᛷ r3, byte b) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = r1;
        this.ᛶᛲᲁᲀ = r2;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛳᛲᛸᲁ r2 = this.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r5 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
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
                ᛶᛵᲁᛵ r8 = r2.ᛸᛴᲈᛳ;
                if (r8 == null) {
                    return r1;
                }
                ᲇᛳᛷᛸ r0 = new ᲇᛳᛷᛸ();
                this.ᛷᲈᛸᲀ = true;
                return r8.ᛶᛴᛵᲁ(r0, this) == r5 ? r5 : r1;
            case 1:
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
                ᛶᛵᲁᛵ r9 = r2.ᛸᛴᲈᛳ;
                if (r9 == null) {
                    return r1;
                }
                ᲇᛳᛷᛸ r3 = new ᲇᛳᛷᛸ();
                this.ᛷᲈᛸᲀ = true;
                return r9.ᛶᛴᛵᲁ(r3, this) == r5 ? r5 : r1;
            case 2:
                boolean z3 = this.ᛷᲈᛸᲀ;
                if (z3) {
                    if (z3) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r1;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛶᛵᲁᛵ r10 = r2.ᛸᛴᲈᛳ;
                if (r10 == null) {
                    return r1;
                }
                this.ᛷᲈᛸᲀ = true;
                return r10.ᛶᛴᛵᲁ(this.ᛶᛲᲁᲀ, this) == r5 ? r5 : r1;
            default:
                boolean z4 = this.ᛷᲈᛸᲀ;
                if (z4) {
                    if (z4) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r1;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛶᛵᲁᛵ r11 = r2.ᛸᛴᲈᛳ;
                if (r11 == null) {
                    return r1;
                }
                ᲈᲇᛲᛶ r4 = new ᲈᲇᛲᛶ();
                this.ᛷᲈᛸᲀ = true;
                return r11.ᛶᛴᛵᲁ(r4, this) == r5 ? r5 : r1;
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
            case 1:
                break;
            case 2:
                break;
        }
        return ((ᛳᲁᲇ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛸᛳᛶᛱ r0 = this.ᛶᛲᲁᲀ;
        ᛳᛲᛸᲁ r2 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛳᲁᲇ(r2, r0, r4, (byte) 0);
            case 1:
                return new ᛳᲁᲇ(r2, r0, r4, (byte) 1);
            case 2:
                return new ᛳᲁᲇ(r2, r0, r4, (byte) 2);
            default:
                return new ᛳᲁᲇ(r2, r0, r4, (byte) 3);
        }
    }
}
