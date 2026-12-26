package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛱᛷᛸ extends ᛷᛳᲇᛲ {
    public int ᛴᛱᛲᛵ;
    public final ᲀᛸᲁᛱ ᲇᛸᛵᛶ;

    public ᛷᛱᛷᛸ(long j, ᛶᛳᛶᛳ r3, ᲀᛸᲁᛱ r4) {
        super(j, r3);
        this.ᲇᛸᛵᛶ = r4;
        this.ᛴᛱᛲᛵ = 1;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final boolean ᛴᛱᛲᛵ() {
        return true;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final ᛷᛳᲇᛲ ᛵᲇᛴᲇ(ᲀᛸᲁᛱ r7) {
        ᛲᲁᲈᲇ.ᛸᛴᲈᛳ(this);
        return new ᲁᛱᲀᛱ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ, ᛲᲁᲈᲇ.ᛸᛳᛱᛷ(r7, this.ᲇᛸᛵᛶ, true), this);
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᛶᛲᲁᲀ() {
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᛷᲈᛸᲀ() {
        this.ᛴᛱᛲᛵ++;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final ᲀᛸᲁᛱ ᛸᛳᛱᛷ() {
        return null;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᲁᛱᲇᛳ(ᛵᛶᛷᲀ r1) {
        ᛳᛵᲀᛸ r0 = ᛲᲁᲈᲇ.ᛶᛴᛵᲁ;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᲁᲈᛳᛸ() {
        int i = this.ᛴᛱᛲᛵ - 1;
        this.ᛴᛱᛲᛵ = i;
        if (i == 0) {
            ᛶᛴᛵᲁ();
        }
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᲇᛲᛲᛳ() {
        if (this.ᲇᛲᛲᛳ) {
            return;
        }
        ᲁᲈᛳᛸ();
        this.ᲇᛲᛲᛳ = true;
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            ᛲᛴᲁᛷ();
        }
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final ᲀᛸᲁᛱ ᲇᛸᛵᛶ() {
        return this.ᲇᛸᛵᛶ;
    }
}
