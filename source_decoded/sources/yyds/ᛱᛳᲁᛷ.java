package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᲁᛷ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛶᛴᛶᛵ ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛸᛵᛳᛳ ᛵᛷᛶ;
    public final /* synthetic */ ᛸᛵᛳᛳ ᛵᲇᛴᲇ;
    public final /* synthetic */ boolean ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛱᲇᛸᛶ ᛸᛳᛶᲁ;
    public final /* synthetic */ ᛶᛴᛶᛵ ᛸᛴᲈᛳ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ boolean ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛵᲇᛳᲀ ᲁᛵᲀᛵ;
    public /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ boolean ᲇᲈᛱᛵ;
    public final /* synthetic */ ᲇᛴᛵᛲ ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛳᲁᛷ(boolean z, boolean z2, ᛶᛴᛶᛵ r3, boolean z3, ᛸᛵᛳᛳ r5, ᛱᲇᛸᛶ r6, ᛵᲇᛳᲀ r7, ᲇᛴᛵᛲ r8, ᛸᛵᛳᛳ r9, ᛶᛴᛶᛵ r10, ᛲᛲᛷ r11) {
        super(2, r11);
        this.ᛶᛲᲁᲀ = z;
        this.ᲁᛱᲇᛳ = z2;
        this.ᛲᛴᲁᛷ = r3;
        this.ᲇᲈᛱᛵ = z3;
        this.ᛵᛷᛶ = r5;
        this.ᛸᛳᛶᲁ = r6;
        this.ᲁᛵᲀᛵ = r7;
        this.ᲈᛶᛱᛳ = r8;
        this.ᛵᲇᛴᲇ = r9;
        this.ᛸᛴᲈᛳ = r10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0107, code lost:
    
        if (r1 == r11) goto L43;
     */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        boolean z;
        ᲇᛴᛵᛲ r2;
        ᛷᲈᛱᲈ r1 = (ᛷᲈᛱᲈ) this.ᲁᲈᛳᛸ;
        byte b = this.ᛷᲈᛸᲀ;
        ᛲᛱᛴᲀ r4 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛶᛴᛶᛵ r5 = this.ᛲᛴᲁᛷ;
        byte b2 = 1;
        ᛸᛵᛳᛳ r8 = this.ᛵᲇᛴᲇ;
        ᛲᛲᛷ r10 = null;
        ᛱᲇᛶ r11 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (b != 0) {
            if (b == 1) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return r4;
            }
            if (b == 2) {
                z = this.ᲀᛵᛵᲁ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            } else {
                if (b != 3) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            }
            r5.setValue(Boolean.FALSE);
            ᛷᛲᲁᛶ r0 = (ᛷᛲᲁᛶ) this.ᛸᛴᲈᛳ.getValue();
            if (r0 != null) {
                r0.ᲈᛵᲇᛶ();
            }
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        boolean z2 = this.ᲁᛱᲇᛳ;
        ᛸᛵᛳᛳ r12 = this.ᛵᛷᛶ;
        boolean z3 = this.ᲇᲈᛱᛵ;
        boolean z4 = this.ᛶᛲᲁᲀ;
        if (z2) {
            r5.setValue(Boolean.TRUE);
            if (z3) {
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r1, new ᲀᛶᲇᲈ(r8, r10, (byte) 0));
            }
            Float f = new Float(1.0f);
            ᛷᲁᲇᛷ r3 = z4 ? ᛳᲁᛲᲁ.ᛲᲀᛳᛶ(0.9f, 438.64905f, null, 4) : new ᛷᲁᲇᛷ(0.88f, 450.0f, new Float(1.0E-4f));
            this.ᲁᲈᛳᛸ = null;
            this.ᲀᛵᛵᲁ = z4;
            this.ᛷᲈᛸᲀ = (byte) 1;
            return ᛸᛵᛳᛳ.ᛶᛴᛵᲁ(r12, f, r3, this) == r11 ? r11 : r4;
        }
        if (((Boolean) r5.getValue()).booleanValue()) {
            if (this.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ().ᛸᛲᛵᲁ > 0 && (r2 = this.ᲈᛶᛱᛳ) != null) {
                ᛴᛲᲈᲀ r6 = ((ᛵᛴᛷᛳ) r2).ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
                r6.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(ᲈᲀᲀᛶ.ᛲᛲᛸᲈ);
                if (r6.ᲇᛸᛵᛶ == null) {
                    ᲀᛱᛶ r9 = new ᲀᛱᛶ(r6, (byte) 21);
                    r6.ᲇᛲᛲᛳ.execute(r9);
                    r6.ᲇᛸᛵᛶ = r9;
                }
            }
            if (z3) {
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r1, new ᲀᛶᲇᲈ(r8, r10, b2));
            }
            Float f2 = new Float(0.0f);
            ᲈᛸᛸᛵ r7 = ᛳᲁᛲᲁ.ᛱᛸᛷᛸ(260, new ᛴᛶᛲᲀ((byte) 25), 2);
            this.ᲁᲈᛳᛸ = null;
            this.ᲀᛵᛵᲁ = z4;
            this.ᛷᲈᛸᲀ = (byte) 2;
            if (ᛸᛵᛳᛳ.ᛶᛴᛵᲁ(r12, f2, r7, this) != r11) {
                z = z4;
            }
        }
        Float f3 = new Float(0.0f);
        this.ᲁᲈᛳᛸ = null;
        this.ᲀᛵᛵᲁ = z;
        this.ᛷᲈᛸᲀ = (byte) 3;
        Object obj2 = ᲀᛷᛷᛱ.ᲁᛱᲇᛳ(new ᲈᲈᛳᛵ(r8.ᛸᛲᛵᲁ, new ᲈᛵᛶᛷ(r8, f3, null), null), this);
        if (obj2 != r11) {
            obj2 = r4;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛱᛳᲁᛷ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r14) {
        ᛱᛳᲁᛷ r0 = new ᛱᛳᲁᛷ(this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, r14);
        r0.ᲁᲈᛳᛸ = obj;
        return r0;
    }
}
