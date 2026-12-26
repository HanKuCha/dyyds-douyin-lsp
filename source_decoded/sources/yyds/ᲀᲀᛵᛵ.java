package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲀᛵᛵ extends ᲁᛱᛵᲁ implements ᲇᛳᛵᛲ, ᛷᛸᲁᛲ, ᛷᛵᲇᲈ {
    public boolean ᛵᲇᛴᲇ;
    public ᲀᛸᲁᛱ ᛸᛴᲈᛳ;
    public final ᲀᛴᲀᲈ ᲈᛶᛱᛳ;

    public ᲀᲀᛵᛵ(ᲀᛴᲀᲈ r1, ᲀᛸᲁᛱ r2) {
        this.ᲈᛶᛱᛳ = r1;
        this.ᛸᛴᲈᛳ = r2;
        r1.ᛴᛱᛲᛵ = this;
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛱᲀᛲᲀ() {
        ᛸᛸᛶᲈ();
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛳᛵᲀᛶ() {
    }

    @Override // yyds.ᛳᲈᲀᛳ, yyds.ᲈᲇᛷᛳ
    public final void ᛶᛴᛵᲁ() {
        ᛸᛸᛶᲈ();
    }

    @Override // yyds.ᛳᲈᲀᛳ
    public final void ᛷᲇᛲᛷ() {
        ᛸᛸᛶᲈ();
    }

    @Override // yyds.ᛷᛸᲁᛲ
    public final long ᛸᛲᛵᲁ() {
        return ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(this, 4).ᲁᲈᲁᛶ);
    }

    @Override // yyds.ᛷᛵᲇᲈ
    public final void ᛸᛲᲁᲀ() {
        ᛸᛸᛶᲈ();
    }

    public final void ᛸᛸᛶᲈ() {
        this.ᛵᲇᛴᲇ = false;
        this.ᲈᛶᛱᛳ.ᛲᛲᛸᲈ = null;
        ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(this);
    }

    @Override // yyds.ᛷᛵᲇᲈ
    public final void ᲇᛳᛸᛱ(ᛸᛸᛲᛳ r4) {
        boolean z = this.ᛵᲇᛴᲇ;
        ᲀᛴᲀᲈ r1 = this.ᲈᛶᛱᛳ;
        if (!z) {
            r1.ᛲᛲᛸᲈ = null;
            ᛲᲈᛴᛵ.ᛶᛲᲁᲀ(this, new ᲁᲁᛷᛶ(this, r1, (byte) 1));
            if (r1.ᛲᛲᛸᲈ == null) {
                throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("DrawResult not defined, did you forget to call onDraw?");
            }
            this.ᛵᲇᛴᲇ = true;
        }
        r1.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(r4);
    }

    @Override // yyds.ᲇᛳᛵᛲ
    public final void ᲇᲈᛷᲈ() {
        ᛸᛸᛶᲈ();
    }

    @Override // yyds.ᛷᛸᲁᛲ
    public final ᛵᲇᛳᲀ ᲈᛵᲇᛶ() {
        return ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this).ᲁᛵᛵᛶ;
    }
}
