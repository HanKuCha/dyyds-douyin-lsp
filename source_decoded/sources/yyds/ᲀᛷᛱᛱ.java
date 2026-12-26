package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛷᛱᛱ extends ᲁᛸᛸᲀ {
    private volatile boolean threadLocalIsSet;
    public final ThreadLocal ᲀᛵᛵᲁ;

    /* JADX WARN: Illegal instructions before constructor call */
    public ᲀᛷᛱᛱ(ᛲᛲᛷ r3, ᲁᲇᛷᛱ r4) {
        ᲇᛷᛷᛴ r0 = ᲇᛷᛷᛴ.ᛸᛳᛱᛷ;
        super(r3, r4.ᛳᲈᲁᛲ(r0) == null ? r4.ᲇᲀᛴᛸ(r0) : r4);
        this.ᲀᛵᛵᲁ = new ThreadLocal();
        if (r3.ᛶᛴᛵᲁ().ᛳᲈᲁᛲ(ᛱᲇᛵ.ᲁᲈᲁᛶ) instanceof ᛴᛶᛲᛳ) {
            return;
        }
        Object obj = ᛲᛸᛸᛲ.ᲈᛴᛱᲇ(r4, null);
        ᛲᛸᛸᛲ.ᲁᛵᲀᛵ(r4, obj);
        ᛱᲀᛲᲀ(r4, obj);
    }

    public final void ᛱᲀᛲᲀ(ᲁᲇᛷᛱ r2, Object obj) {
        this.threadLocalIsSet = true;
        this.ᲀᛵᛵᲁ.set(new ᲇᲀᛶᛲ(r2, obj));
    }

    public final boolean ᛳᛵᲀᛶ() {
        boolean z = this.threadLocalIsSet && this.ᲀᛵᛵᲁ.get() == null;
        this.ᲀᛵᛵᲁ.remove();
        return !z;
    }

    @Override // yyds.ᲁᛸᛸᲀ, yyds.ᛱᲈᲀᲈ
    public final void ᛸᛴᲈᛳ(Object obj) {
        if (this.threadLocalIsSet) {
            ᲇᲀᛶᛲ r0 = (ᲇᲀᛶᛲ) this.ᲀᛵᛵᲁ.get();
            if (r0 != null) {
                ᛲᛸᛸᛲ.ᲁᛵᲀᛵ((ᲁᲇᛷᛱ) r0.ᛴᛱᛲᛵ, r0.ᛲᛲᛸᲈ);
            }
            this.ᲀᛵᛵᲁ.remove();
        }
        Object obj2 = ᛲᛸᛸᛲ.ᛸᛳᛶᲁ(obj);
        ᛲᛲᛷ r1 = this.ᛸᛳᛱᛷ;
        ᲁᲇᛷᛱ r2 = r1.ᛶᛴᛵᲁ();
        Object obj3 = ᛲᛸᛸᛲ.ᲈᛴᛱᲇ(r2, null);
        ᲀᛷᛱᛱ r3 = obj3 != ᛲᛸᛸᛲ.ᛸᛲᛵᲁ ? ᛴᛸᛳᛶ.ᛲᲀᛳᛶ(r1, r2, obj3) : null;
        try {
            this.ᛸᛳᛱᛷ.ᛷᲈᛸᲀ(obj2);
            if (r3 == null || r3.ᛳᛵᲀᛶ()) {
            }
        } finally {
            if (r3 == null || r3.ᛳᛵᲀᛶ()) {
                ᛲᛸᛸᛲ.ᲁᛵᲀᛵ(r2, obj3);
            }
        }
    }
}
