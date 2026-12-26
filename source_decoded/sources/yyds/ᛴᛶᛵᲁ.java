package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛶᛵᲁ implements ᛵᲇᛳᲀ, ᛲᛲᛷ {
    public final ᛶᛴᛲᛵ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛱᲇᛸᛱ ᛴᛱᛲᛵ;
    public ᛴᛳᲁᛸ ᛸᛳᛱᛷ = ᛴᛳᲁᛸ.ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛱᲇᛸᛱ ᲀᛵᛵᲁ;
    public ᛶᛴᛲᛵ ᲁᲈᲁᛶ;

    public ᛴᛶᛵᲁ(ᛱᲇᛸᛱ r1, ᛶᛴᛲᛵ r2) {
        this.ᲀᛵᛵᲁ = r1;
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛲᛲᛸᲈ(long j, ᛶᲀᲇᲁ r10, ᲀᛶᛲᲀ r11) throws Throwable {
        ᲇᛱᲁᛱ r0;
        Throwable th;
        ᛲᛶᛵᛴ r7;
        ᛶᛴᛲᛵ r12;
        if (r11 instanceof ᲇᛱᲁᛱ) {
            r0 = (ᲇᛱᲁᛱ) r11;
            int i = r0.ᲁᲈᛳᛸ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᲁᲈᛳᛸ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲇᛱᲁᛱ(this, r11);
            }
        } else {
            r0 = new ᲇᛱᲁᛱ(this, r11);
        }
        Object obj = r0.ᲀᛵᛵᲁ;
        int i2 = r0.ᲁᲈᛳᛸ;
        if (i2 != 0) {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r7 = r0.ᛸᛳᛱᛷ;
            try {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r7.ᲇᛲᛲᛳ(ᛴᲈᛳᛴ.ᛲᛲᛸᲈ);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                r7.ᲇᛲᛲᛳ(ᛴᲈᛳᛴ.ᛲᛲᛸᲈ);
                throw th;
            }
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        if (j <= 0 && (r12 = this.ᲁᲈᲁᛶ) != null) {
            r12.ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(new ᛳᛲᛵᛴ(j)));
        }
        ᛲᛶᛵᛴ r8 = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, this.ᲀᛵᛵᲁ.ᛸᛲᛱᲀ(), new ᛴᛱᛵᛶ(j, this, null));
        try {
            r0.ᛸᛳᛱᛷ = r8;
            r0.ᲁᲈᛳᛸ = 1;
            obj = r10.ᛴᛱᛲᛵ(this, r0);
            Object obj2 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == obj2) {
                return obj2;
            }
            r7 = r8;
            r7.ᲇᛲᛲᛳ(ᛴᲈᛳᛴ.ᛲᛲᛸᲈ);
            return obj;
        } catch (Throwable th3) {
            th = th3;
            r7 = r8;
            r7.ᲇᛲᛲᛳ(ᛴᲈᛳᛴ.ᛲᛲᛸᲈ);
            throw th;
        }
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final int ᛲᲀᛳᛶ(float f) {
        return this.ᛴᛱᛲᛵ.ᛲᲀᛳᛶ(f);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛲᲁᛷᛶ(float f) {
        return f / this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ();
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᛳᲁᲇ(float f) {
        return this.ᛴᛱᛲᛵ.ᛳᲁᲇ(f);
    }

    public final ᛴᲇᛶᛷ ᛴᛱᛲᛵ() {
        return ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this.ᲀᛵᛵᲁ).ᛱᛸᛷᛸ;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᛵᛸᛵᛴ(long j) {
        return this.ᛴᛱᛲᛵ.ᛵᛸᛵᛴ(j);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛶᛱᛳᛸ(long j) {
        return this.ᛴᛱᛲᛵ.ᛶᛱᛳᛸ(j);
    }

    @Override // yyds.ᛲᛲᛷ
    public final ᲁᲇᛷᛱ ᛶᛴᛵᲁ() {
        return ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛷᲀᛴᛱ(long j) {
        return this.ᛴᛱᛲᛵ.ᛷᲀᛴᛱ(j);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛷᲀᛸᛶ(int i) {
        return this.ᛴᛱᛲᛵ.ᛷᲀᛸᛶ(i);
    }

    @Override // yyds.ᛲᛲᛷ
    public final void ᛷᲈᛸᲀ(Object obj) {
        ᛱᲇᛸᛱ r0 = this.ᲀᛵᛵᲁ;
        synchronized (r0.ᛲᲀᛳᛶ) {
            r0.ᛳᲈᲁᛲ.ᲀᛵᛵᲁ(this);
        }
        this.ᛲᛲᛸᲈ.ᛷᲈᛸᲀ(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛸᛳᛱᛷ(long j, ᛶᲀᲇᲁ r7, ᲀᛶᛲᲀ r8) throws Throwable {
        ᲇᛵᛲᛱ r0;
        if (r8 instanceof ᲇᛵᛲᛱ) {
            r0 = (ᲇᛵᛲᛱ) r8;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲇᛵᛲᛱ(this, r8);
            }
        } else {
            r0 = new ᲇᛵᛲᛱ(this, r8);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return obj;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            r0.ᛷᲈᛸᲀ = 1;
            Object obj2 = ᛲᛲᛸᲈ(j, r7, r0);
            Object obj3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            return obj2 == obj3 ? obj3 : obj2;
        } catch (ᛳᛲᛵᛴ unused) {
            return null;
        }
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
        return this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ() * f;
    }

    public final Object ᲇᛲᛲᛳ(ᛴᛳᲁᛸ r3, ᛲᛲᛷᛲ r4) {
        ᛶᛴᛲᛵ r0 = new ᛶᛴᛲᛵ(1, ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r4));
        r0.ᲈᛴᛱᲇ();
        this.ᛸᛳᛱᛷ = r3;
        this.ᲁᲈᲁᛶ = r0;
        return r0.ᲁᛵᲀᛵ();
    }

    public final long ᲇᛸᛵᛶ() {
        ᛱᲇᛸᛱ r9 = this.ᲀᛵᛵᲁ;
        long j = r9.ᛵᛸᛵᛴ(ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r9).ᛱᛸᛷᛸ.ᲇᛸᛵᛶ());
        long j2 = r9.ᛱᛸᛷᛸ;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f)) & 4294967295L);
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
