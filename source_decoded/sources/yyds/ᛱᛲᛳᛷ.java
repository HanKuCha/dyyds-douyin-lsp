package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛳᛷ implements ᛳᛶᛴᲁ, ᛷᲇᛷᛳ {
    public static final ᛸᲀᲈᛷ ᲀᛵᛵᲁ = ᛳᲁᛲᲁ.ᲁᛵᛵᛶ(20, new ᛲᛸᛲᲈ((byte) 6));
    public ᛳᛶᛴᲁ ᛲᛲᛸᲈ;
    public final ᛳᛳᛴᛷ ᛴᛱᛲᛵ = new ᛳᛳᛴᛷ();
    public boolean ᛸᛳᛱᛷ;
    public boolean ᲁᲈᲁᛶ;

    @Override // yyds.ᛳᛶᛴᲁ
    public final Object get() {
        return this.ᛲᛲᛸᲈ.get();
    }

    public final synchronized void ᛶᛴᛵᲁ() {
        this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
        if (!this.ᲁᲈᲁᛶ) {
            throw new IllegalStateException("Already unlocked");
        }
        this.ᲁᲈᲁᛶ = false;
        if (this.ᛸᛳᛱᛷ) {
            ᲇᛸᛵᛶ();
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final Class ᛸᛲᛵᲁ() {
        return this.ᛲᛲᛸᲈ.ᛸᛲᛵᲁ();
    }

    @Override // yyds.ᛷᲇᛷᛳ
    public final ᛳᛳᛴᛷ ᲇᛲᛲᛳ() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final synchronized void ᲇᛸᛵᛶ() {
        this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
        this.ᛸᛳᛱᛷ = true;
        if (!this.ᲁᲈᲁᛶ) {
            this.ᛲᛲᛸᲈ.ᲇᛸᛵᛶ();
            this.ᛲᛲᛸᲈ = null;
            ᲀᛵᛵᲁ.ᲇᛵᲀᛷ(this);
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final int ᲈᛵᲇᛶ() {
        return this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ();
    }
}
