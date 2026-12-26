package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲈᲇᛷ implements ᲁᛴᲀᛳ {
    public final ThreadLocal ᛲᛲᛸᲈ;
    public final Object ᛴᛱᛲᛵ;
    public final ᲁᲀᛶᛵ ᲁᲈᲁᛶ;

    public ᛷᲈᲇᛷ(Object obj, ThreadLocal threadLocal) {
        this.ᛴᛱᛲᛵ = obj;
        this.ᛲᛲᛸᲈ = threadLocal;
        this.ᲁᲈᲁᛶ = new ᲁᲀᛶᛵ(threadLocal);
    }

    @Override // yyds.ᲁᛴᲀᛳ
    public final ᛱᛶᛸᲀ getKey() {
        return this.ᲁᲈᲁᛶ;
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.ᛴᛱᛲᛵ + ", threadLocal = " + this.ᛲᛲᛸᲈ + ')';
    }

    public final Object ᛲᛲᛸᲈ() {
        ThreadLocal threadLocal = this.ᛲᛲᛸᲈ;
        Object obj = threadLocal.get();
        threadLocal.set(this.ᛴᛱᛲᛵ);
        return obj;
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᛴᲀᛳ ᛳᲈᲁᛲ(ᛱᛶᛸᲀ r2) {
        if (this.ᲁᲈᲁᛶ.equals(r2)) {
            return this;
        }
        return null;
    }

    public final void ᛶᛴᛵᲁ(Object obj) {
        this.ᛲᛲᛸᲈ.set(obj);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲁᛱᲇᛳ(ᛱᛶᛸᲀ r2) {
        return this.ᲁᲈᲁᛶ.equals(r2) ? ᛲᛲᲈᛶ.ᛴᛱᛲᛵ : this;
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final Object ᲇᛸᛵᛶ(Object obj, ᛶᲀᲇᲁ r2) {
        return r2.ᛴᛱᛲᛵ(obj, this);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲇᲀᛴᛸ(ᲁᲇᛷᛱ r1) {
        return ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(this, r1);
    }
}
