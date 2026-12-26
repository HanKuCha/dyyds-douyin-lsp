package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛷᛴᛸ extends ᛸᛴᛴᛵ implements ᛵᲇᲀᛱ, ᛲᛲᛷ {
    public static final /* synthetic */ long ᛶᛲᲁᲀ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᛴᛷᛴᛸ.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public Object ᛷᲈᛸᲀ;
    public final ᛴᛶᛲᛳ ᛸᛳᛱᛷ;
    public final ᲀᛶᛲᲀ ᲀᛵᛵᲁ;
    public final Object ᲁᲈᛳᛸ;

    public ᛴᛷᛴᛸ(ᛴᛶᛲᛳ r2, ᲀᛶᛲᲀ r3) {
        super(-1);
        this.ᛸᛳᛱᛷ = r2;
        this.ᲀᛵᛵᲁ = r3;
        this.ᛷᲈᛸᲀ = ᛴᛸᛳᛶ.ᲈᛵᲇᛶ;
        this.ᲁᲈᛳᛸ = r3.ᛶᛴᛵᲁ().ᲇᛸᛵᛶ(0, ᛲᛸᛸᛲ.ᲇᛸᛵᛶ);
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.ᛸᛳᛱᛷ + ", " + ᛳᛲᛵᲁ.ᲀᲈᛳᲁ(this.ᲀᛵᛵᲁ) + ']';
    }

    @Override // yyds.ᛵᲇᲀᛱ
    public final ᛵᲇᲀᛱ ᛲᛲᛸᲈ() {
        return this.ᲀᛵᛵᲁ;
    }

    @Override // yyds.ᛲᛲᛷ
    public final ᲁᲇᛷᛱ ᛶᛴᛵᲁ() {
        return this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᛲᛲᛷ
    public final void ᛷᲈᛸᲀ(Object obj) {
        Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        Object obj2 = th == null ? obj : new ᲈᛸᛷᛶ(th, false);
        ᲀᛶᛲᲀ r0 = this.ᲀᛵᛵᲁ;
        ᲁᲇᛷᛱ r3 = r0.ᛶᛴᛵᲁ();
        ᛴᛶᛲᛳ r4 = this.ᛸᛳᛱᛷ;
        if (r4.ᲇᛵᲀᛷ(r3)) {
            this.ᛷᲈᛸᲀ = obj2;
            this.ᲁᲈᲁᛶ = 0;
            r4.ᛱᛸᛷᛸ(r0.ᛶᛴᛵᲁ(), this);
            return;
        }
        ᛵᛵᛱᲁ r5 = ᛶᛳᲇᲁ.ᛶᛴᛵᲁ();
        if (r5.ᛲᛲᛸᲈ >= 4294967296L) {
            this.ᛷᲈᛸᲀ = obj2;
            this.ᲁᲈᲁᛶ = 0;
            r5.ᛵᛸᛵᛴ(this);
            return;
        }
        r5.ᲇᛱᲈᛵ(true);
        try {
            ᲁᲇᛷᛱ r2 = r0.ᛶᛴᛵᲁ();
            Object obj3 = ᛲᛸᛸᛲ.ᲈᛴᛱᲇ(r2, this.ᲁᲈᛳᛸ);
            try {
                r0.ᛷᲈᛸᲀ(obj);
                ᛲᛸᛸᛲ.ᲁᛵᲀᛵ(r2, obj3);
                while (r5.ᛴᛸᲁᛷ()) {
                }
            } catch (Throwable th2) {
                ᛲᛸᛸᛲ.ᲁᛵᲀᛵ(r2, obj3);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                ᲁᲈᲁᛶ(th3);
            } finally {
                r5.ᛶᲈᛸ(true);
            }
        }
    }

    @Override // yyds.ᛸᛴᛴᛵ
    public final ᛲᛲᛷ ᛸᛲᛵᲁ() {
        return this;
    }

    @Override // yyds.ᛸᛴᛴᛵ
    public final Object ᛸᛳᛱᛷ() {
        Object obj = this.ᛷᲈᛸᲀ;
        this.ᛷᲈᛸᲀ = ᛴᛸᛳᛶ.ᲈᛵᲇᛶ;
        return obj;
    }
}
