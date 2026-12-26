package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛸᛴᛴ implements ᛳᛶᛴᲁ {
    public final boolean ᛲᛲᛸᲈ;
    public final boolean ᛴᛱᛲᛵ;
    public int ᛷᲈᛸᲀ;
    public final ᛱᛸᲈ ᛸᛳᛱᛷ;
    public final ᲈᛲᲀ ᲀᛵᛵᲁ;
    public boolean ᲁᲈᛳᛸ;
    public final ᛳᛶᛴᲁ ᲁᲈᲁᛶ;

    public ᛴᛸᛴᛴ(ᛳᛶᛴᲁ r2, boolean z, boolean z2, ᲈᛲᲀ r5, ᛱᛸᲈ r6) {
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r2, "Argument must not be null");
        this.ᲁᲈᲁᛶ = r2;
        this.ᛴᛱᛲᛵ = z;
        this.ᛲᛲᛸᲈ = z2;
        this.ᲀᛵᛵᲁ = r5;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r6, "Argument must not be null");
        this.ᛸᛳᛱᛷ = r6;
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final Object get() {
        return this.ᲁᲈᲁᛶ.get();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.ᛴᛱᛲᛵ + ", listener=" + this.ᛸᛳᛱᛷ + ", key=" + this.ᲀᛵᛵᲁ + ", acquired=" + this.ᛷᲈᛸᲀ + ", isRecycled=" + this.ᲁᲈᛳᛸ + ", resource=" + this.ᲁᲈᲁᛶ + '}';
    }

    public final synchronized void ᛶᛴᛵᲁ() {
        if (this.ᲁᲈᛳᛸ) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.ᛷᲈᛸᲀ++;
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final Class ᛸᛲᛵᲁ() {
        return this.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ();
    }

    public final void ᲇᛲᛲᛳ() {
        boolean z;
        synchronized (this) {
            int i = this.ᛷᲈᛸᲀ;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            int i2 = i - 1;
            this.ᛷᲈᛸᲀ = i2;
            z = i2 == 0;
        }
        if (z) {
            this.ᛸᛳᛱᛷ.ᛴᛱᛲᛵ(this.ᲀᛵᛵᲁ, this);
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final synchronized void ᲇᛸᛵᛶ() {
        if (this.ᛷᲈᛸᲀ > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.ᲁᲈᛳᛸ) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.ᲁᲈᛳᛸ = true;
        if (this.ᛲᛲᛸᲈ) {
            this.ᲁᲈᲁᛶ.ᲇᛸᛵᛶ();
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final int ᲈᛵᲇᛶ() {
        return this.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ();
    }
}
