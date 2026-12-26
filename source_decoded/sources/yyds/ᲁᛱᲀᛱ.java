package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛱᲀᛱ extends ᛷᛳᲇᛲ {
    public final ᛷᛳᲇᛲ ᛴᛱᛲᛵ;
    public final ᲀᛸᲁᛱ ᲇᛸᛵᛶ;

    public ᲁᛱᲀᛱ(long j, ᛶᛳᛶᛳ r3, ᲀᛸᲁᛱ r4, ᛷᛳᲇᛲ r5) {
        super(j, r3);
        this.ᲇᛸᛵᛶ = r4;
        this.ᛴᛱᛲᛵ = r5;
        r5.ᛷᲈᛸᲀ();
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final boolean ᛴᛱᛲᛵ() {
        return true;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final ᛷᛳᲇᛲ ᛵᲇᛴᲇ(ᲀᛸᲁᛱ r7) {
        return new ᲁᛱᲀᛱ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ, ᛲᲁᲈᲇ.ᛸᛳᛱᛷ(r7, this.ᲇᛸᛵᛶ, true), this.ᛴᛱᛲᛵ);
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᲇᛲᛲᛳ() {
        ᛷᛳᲇᛲ r0 = this.ᛴᛱᛲᛵ;
        if (this.ᲇᛲᛲᛳ) {
            return;
        }
        if (this.ᲈᛵᲇᛶ != r0.ᛲᛲᛸᲈ()) {
            ᛶᛴᛵᲁ();
        }
        r0.ᲁᲈᛳᛸ();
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
