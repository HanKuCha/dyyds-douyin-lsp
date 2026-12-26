package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᛸᛵ implements ᛷᲁᲈᲈ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final Object ᛸᛳᛱᛷ;
    public final Object ᲁᲈᲁᛶ;

    public ᛳᛶᛸᛵ(ᛷᲁᲈᲈ r3, ᲁᲇᛷᛱ r4) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = r4;
        this.ᲁᲈᲁᛶ = r4.ᲇᛸᛵᛶ(0, ᛲᛸᛸᛲ.ᲇᛸᛵᛶ);
        this.ᛸᛳᛱᛷ = new ᛵᛱᛲᛴ(r3, null, (byte) 16);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // yyds.ᛷᲁᲈᲈ
    public final Object ᛸᛲᛵᲁ(Object obj, ᛲᛲᛷ r13) {
        ᛴᛶᲁᲀ r0;
        ᛷᲁᲈᲈ r11;
        byte b = this.ᛴᛱᛲᛵ;
        ᛱᲇᛶ r1 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = this.ᛸᛳᛱᛷ;
        Object obj3 = this.ᲁᲈᲁᛶ;
        Object obj4 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲀᛳᛶᲁ r4 = (ᲀᛳᛶᲁ) obj3;
                ((ᲇᲁᛵᲈ) obj4).setValue(Boolean.valueOf(((Boolean) obj).booleanValue() ? ((Boolean) ((ᛶᲀᲇᲁ) ((ᛶᛴᛶᛵ) obj2).getValue()).ᛴᛱᛲᛵ(r4.ᲇᛲᛲᛳ(), r4.ᛸᛲᛵᲁ.getValue())).booleanValue() : false));
                return r2;
            case 1:
                if (r13 instanceof ᛴᛶᲁᲀ) {
                    r0 = (ᛴᛶᲁᲀ) r13;
                    int i = r0.ᛶᛲᲁᲀ;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        r0.ᛶᛲᲁᲀ = i - Integer.MIN_VALUE;
                    } else {
                        r0 = new ᛴᛶᲁᲀ(this, r13);
                    }
                } else {
                    r0 = new ᛴᛶᲁᲀ(this, r13);
                }
                Object obj5 = r0.ᛷᲈᛸᲀ;
                int i2 = r0.ᛶᛲᲁᲀ;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            obj = r0.ᲀᛵᛵᲁ;
                            this = r0.ᛸᛳᛱᛷ;
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj5);
                            if (!((Boolean) obj5).booleanValue()) {
                                ((ᲇᲇᛱᛱ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ = true;
                                r11 = (ᛷᲁᲈᲈ) this.ᲁᲈᲁᛶ;
                                r0.ᛸᛳᛱᛷ = null;
                                r0.ᲀᛵᛵᲁ = null;
                                r0.ᛶᛲᲁᲀ = 3;
                                if (r11.ᛸᛲᛵᲁ(obj, r0) == r1) {
                                    return r1;
                                }
                            }
                        } else if (i2 != 3) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj5);
                } else {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj5);
                    if (((ᲇᲇᛱᛱ) obj4).ᛴᛱᛲᛵ) {
                        r0.ᛶᛲᲁᲀ = 1;
                        if (((ᛷᲁᲈᲈ) obj3).ᛸᛲᛵᲁ(obj, r0) == r1) {
                            return r1;
                        }
                    } else {
                        r0.ᛸᛳᛱᛷ = this;
                        r0.ᲀᛵᛵᲁ = obj;
                        r0.ᛶᛲᲁᲀ = 2;
                        obj5 = ((ᛱᛷᲀᛶ) obj2).ᛴᛱᛲᛵ(obj, r0);
                        if (obj5 == r1) {
                            return r1;
                        }
                        if (!((Boolean) obj5).booleanValue()) {
                            ((ᲇᲇᛱᛱ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ = true;
                            r11 = (ᛷᲁᲈᲈ) this.ᲁᲈᲁᛶ;
                            r0.ᛸᛳᛱᛷ = null;
                            r0.ᲀᛵᛵᲁ = null;
                            r0.ᛶᛲᲁᲀ = 3;
                            if (r11.ᛸᛲᛵᲁ(obj, r0) == r1) {
                                return r1;
                            }
                        }
                    }
                }
                return r2;
            default:
                Object obj6 = ᲈᲀᛳᛷ.ᲀᲈᛳᲁ((ᲁᲇᛷᛱ) obj4, obj, obj3, (ᛵᛱᛲᛴ) obj2, r13);
                return obj6 == r1 ? obj6 : r2;
        }
    }

    public /* synthetic */ ᛳᛶᛸᛵ(Object obj, Object obj2, Object obj3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
    }
}
