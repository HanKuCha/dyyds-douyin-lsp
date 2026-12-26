package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛶᛸᲁ implements ᛵᲇᛳᲀ {
    public final ᲈᛶᛶᛳ ᛲᛲᛸᲈ = new ᲈᛶᛶᛳ();
    public final /* synthetic */ ᛵᲇᛳᲀ ᛴᛱᛲᛵ;

    public ᛱᛶᛸᲁ(ᛵᲇᛳᲀ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final int ᛲᲀᛳᛶ(float f) {
        return this.ᛴᛱᛲᛵ.ᛲᲀᛳᛶ(f);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛲᲁᛷᛶ(float f) {
        return this.ᛴᛱᛲᛵ.ᛲᲁᛷᛶ(f);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᛳᲁᲇ(float f) {
        return this.ᛴᛱᛲᛵ.ᛳᲁᲇ(f);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᛵᛸᛵᛴ(long j) {
        return this.ᛴᛱᛲᛵ.ᛵᛸᛵᛴ(j);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛶᛱᛳᛸ(long j) {
        return this.ᛴᛱᛲᛵ.ᛶᛱᛳᛸ(j);
    }

    public final void ᛶᛴᛵᲁ() {
        ᲈᛶᛶᛳ r1 = this.ᛲᛲᛸᲈ;
        if (r1.ᲇᛲᛲᛳ()) {
            r1.ᲇᛸᛵᛶ(null);
        }
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛷᲀᛴᛱ(long j) {
        return this.ᛴᛱᛲᛵ.ᛷᲀᛴᛱ(j);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛷᲀᛸᛶ(int i) {
        return this.ᛴᛱᛲᛵ.ᛷᲀᛸᛶ(i);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᛸᛳᛶᲁ(long j) {
        return this.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ(j);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ();
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲁᛵᲀᛵ(float f) {
        return this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᲇᛲᛲᛳ(ᲀᛶᛲᲀ r5) {
        ᲈᛸᛳᲇ r0;
        if (r5 instanceof ᲈᛸᛳᲇ) {
            r0 = (ᲈᛸᛳᲇ) r5;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲈᛸᛳᲇ(this, r5);
            }
        } else {
            r0 = new ᲈᛸᛳᲇ(this, r5);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            r0.ᛷᲈᛸᲀ = 1;
            Object obj2 = this.ᛲᛲᛸᲈ.ᛸᛲᛵᲁ(r0);
            ᛱᲇᛶ r6 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj2 == r6) {
                return r6;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᲇᲈᛱᛵ(float f) {
        return this.ᛴᛱᛲᛵ.ᲇᲈᛱᛵ(f);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        return this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ();
    }
}
