package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛷᲇᛶ implements ᛷᲁᲈᲈ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public ᛸᛷᲇᛶ(ᛸᛵᛳᛳ r1, ᛳᛵᛱᛷ r2) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = r2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void ᛶᛴᛵᲁ(ᛲᛲᛷ r5) {
        ᛳᛳᲁᛱ r0;
        if (r5 instanceof ᛳᛳᲁᛱ) {
            r0 = (ᛳᛳᲁᛱ) r5;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛳᛳᲁᛱ(this, r5);
            }
        } else {
            r0 = new ᛳᛳᲁᛱ(this, r5);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        } else if (i2 != 1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
        } else {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ((ᛳᛵᛱᛷ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ(1.0f);
        }
    }

    @Override // yyds.ᛷᲁᲈᲈ
    public final Object ᛸᛲᛵᲁ(Object obj, ᛲᛲᛷ r8) {
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj2 = this.ᛲᛲᛸᲈ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᛴᛵᲁ(r8);
                break;
            case 1:
                ᲇᛵᲈᛷ r7 = (ᲇᛵᲈᛷ) obj;
                ᛳᛸᛸᛸ r1 = (ᛳᛸᛸᛸ) obj2;
                boolean z4 = r1.ᛸᛴᲈᛳ;
                boolean z5 = r1.ᲈᛴᛱᲇ;
                boolean z6 = r1.ᛶᛱᛳᛸ;
                byte b2 = 1;
                if (r7 instanceof ᛸᛳᛶᛱ) {
                    r1.ᛸᛴᲈᛳ = true;
                    z2 = z5;
                    z3 = z6;
                    z = true;
                } else {
                    z = false;
                    if ((r7 instanceof ᲈᲇᛲᛶ) || (r7 instanceof ᲇᛳᛷᛸ)) {
                        r1.ᛸᛴᲈᛳ = false;
                        z2 = z5;
                        z3 = z6;
                    } else if (r7 instanceof ᛵᛷᲇᲁ) {
                        r1.ᲈᛴᛱᲇ = true;
                        z = z4;
                        z3 = z6;
                        z2 = true;
                    } else {
                        if (r7 instanceof ᛸᛴᲀᛵ) {
                            r1.ᲈᛴᛱᲇ = false;
                            z3 = z6;
                            z2 = false;
                        } else if (r7 instanceof ᲈᲈᲇᛴ) {
                            r1.ᛶᛱᛳᛸ = true;
                            z = z4;
                            z2 = z5;
                            z3 = true;
                        } else if (r7 instanceof ᛲᲇᲀᲇ) {
                            r1.ᛶᛱᛳᛸ = false;
                            z2 = z5;
                            z3 = false;
                        }
                        z = z4;
                    }
                }
                if (z4 != z || z5 != z2 || z6 != z3) {
                    ᲁᛱᛲ r6 = new ᲁᛱᛲ();
                    if (z2) {
                        r6.ᛴᛱᛲᛵ += 0.06f;
                    }
                    if (z3) {
                        r6.ᛴᛱᛲᛵ += 0.08f;
                    }
                    if (z) {
                        r6.ᛴᛱᛲᛵ += 0.1f;
                    }
                    ᛲᛲᛷ r0 = null;
                    if (r6.ᛴᛱᛲᛵ != 0.0f) {
                        ᛲᛶᛵᛴ r9 = r1.ᛳᲈᲁᛲ;
                        if (r9 != null) {
                            r9.ᲇᛲᛲᛳ(null);
                        }
                        ᛲᛶᛵᛴ r10 = r1.ᛲᲀᛳᛶ;
                        if (r10 != null) {
                            r10.ᲇᛲᛲᛳ(null);
                        }
                        r1.ᛳᲈᲁᛲ = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r1.ᛸᛲᛱᲀ(), new ᛵᛱᛲᛴ(r1, r6, r0, (byte) 9));
                    } else {
                        ᛲᛶᛵᛴ r11 = r1.ᛲᲀᛳᛶ;
                        if (r11 != null) {
                            r11.ᲇᛲᛲᛳ(null);
                        }
                        r1.ᛲᲀᛳᛶ = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r1.ᛸᛲᛱᲀ(), new ᛶᛴᛷᲀ(r1, r6, r0, b2));
                    }
                }
                break;
            default:
                ((ᛶᛱᲁᛲ) obj2).ᲁᲈᲁᛶ.ᲁᲈᲁᛶ(((Number) obj).floatValue());
                break;
        }
        return r2;
    }

    public /* synthetic */ ᛸᛷᲇᛶ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }
}
