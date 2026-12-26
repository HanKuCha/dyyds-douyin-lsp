package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛲᛴᲀ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᲀᛳᛶᲁ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public float ᲀᛵᛵᲁ;
    public /* synthetic */ Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᛲᛴᲀ(ᲀᛳᛶᲁ r1, ᛲᛲᛷ r2) {
        super(2, r2);
        this.ᛶᛲᲁᲀ = r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        final float f;
        ᛷᲈᛱᲈ r2;
        boolean z = this.ᛷᲈᛸᲀ;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛷᲈᛱᲈ r5 = (ᛷᲈᛱᲈ) this.ᲁᲈᛳᛸ;
            f = ᛶᛵᲈ.ᛲᛴᲁᛷ(r5.ᛸᛳᛱᛷ());
            r2 = r5;
        } else {
            if (!z) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f = this.ᲀᛵᛵᲁ;
            r2 = (ᛷᲈᛱᲈ) this.ᲁᲈᛳᛸ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        while (ᲀᛷᛷᛱ.ᛲᲀᛳᛶ(r2)) {
            final ᲀᛳᛶᲁ r3 = this.ᛶᛲᲁᲀ;
            ᲀᛸᲁᛱ r6 = new ᲀᛸᲁᛱ() { // from class: yyds.ᲀᲇᲈᛴ
                @Override // yyds.ᲀᛸᲁᛱ
                public final Object ᲁᲈᲁᛶ(Object obj2) {
                    long jLongValue = ((Long) obj2).longValue();
                    ᲀᛳᛶᲁ r9 = r3;
                    boolean z2 = r9.ᛲᛲᛸᲈ();
                    ᲁᛶᛴᲀ r4 = r9.ᛲᛲᛸᲈ;
                    if (!z2) {
                        if (r4.ᛲᛲᛸᲈ() == Long.MIN_VALUE) {
                            r4.ᲁᲈᲁᛶ(jLongValue);
                            r9.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.setValue(Boolean.TRUE);
                        }
                        long j = jLongValue - r4.ᛲᛲᛸᲈ();
                        float f2 = f;
                        if (f2 != 0.0f) {
                            j = ᛶᛵᲈ.ᲀᲈᛳᲁ(j / ((double) f2));
                        }
                        if (r9.ᲈᛵᲇᛶ == null) {
                            r9.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(j);
                        }
                        r9.ᲁᲈᲁᛶ(j, f2 == 0.0f);
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
            this.ᲁᲈᛳᛸ = r2;
            this.ᲀᛵᛵᲁ = f;
            this.ᛷᲈᛸᲀ = true;
            Object obj2 = ᛱᛶᲀᲁ.ᛸᛳᛶᲁ(this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ(r6, this);
            ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj2 == r4) {
                return r4;
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᲇᛲᛴᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        ᲇᛲᛴᲀ r0 = new ᲇᛲᛴᲀ(this.ᛶᛲᲁᲀ, r3);
        r0.ᲁᲈᛳᛸ = obj;
        return r0;
    }
}
