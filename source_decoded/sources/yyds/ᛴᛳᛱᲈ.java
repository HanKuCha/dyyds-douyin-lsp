package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᛱᲈ extends ᛷᛳᲇᛲ {
    public final boolean ᛲᛲᛸᲈ;
    public final boolean ᛴᛱᛲᛵ;
    public final long ᛸᛳᛱᛷ;
    public ᲀᛸᲁᛱ ᲁᲈᲁᛶ;
    public final ᛷᛳᲇᛲ ᲇᛸᛵᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛴᛳᛱᲈ(ᛷᛳᲇᛲ r4, ᲀᛸᲁᛱ r5, boolean z, boolean z2) {
        ᲀᛸᲁᛱ r6;
        super(0L, ᛶᛳᛶᛳ.ᲀᛵᛵᲁ);
        ᛳᛵᲀᛸ r0 = ᛲᲁᲈᲇ.ᛶᛴᛵᲁ;
        this.ᲇᛸᛵᛶ = r4;
        this.ᛴᛱᛲᛵ = z;
        this.ᛲᛲᛸᲈ = z2;
        this.ᲁᲈᲁᛶ = ᛲᲁᲈᲇ.ᛸᛳᛱᛷ(r5, (r4 == null || (r6 = r4.ᲇᛸᛵᛶ()) == null) ? ᛲᲁᲈᲇ.ᲀᛵᛵᲁ.ᲇᛸᛵᛶ : r6, z);
        this.ᛸᛳᛱᛷ = ᛳᛲᛵᲁ.ᛸᛲᛵᲁ();
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final long ᛲᛲᛸᲈ() {
        return ᛸᛴᲈᛳ().ᛲᛲᛸᲈ();
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final boolean ᛴᛱᛲᛵ() {
        return ᛸᛴᲈᛳ().ᛴᛱᛲᛵ();
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final ᛷᛳᲇᛲ ᛵᲇᛴᲇ(ᲀᛸᲁᛱ r3) {
        ᲀᛸᲁᛱ r4 = ᛲᲁᲈᲇ.ᛸᛳᛱᛷ(r3, this.ᲁᲈᲁᛶ, true);
        return !this.ᛴᛱᛲᛵ ? ᛲᲁᲈᲇ.ᲇᛸᛵᛶ(ᛸᛴᲈᛳ().ᛵᲇᛴᲇ(null), r4, true) : ᛸᛴᲈᛳ().ᛵᲇᛴᲇ(r4);
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᛶᛲᲁᲀ() {
        ᛸᛴᲈᛳ().ᛶᛲᲁᲀ();
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᛷᲈᛸᲀ() {
        ᛲᲈᛴᛵ.ᛳᲈᲁᛲ();
        throw null;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final ᛶᛳᛶᛳ ᛸᛲᛵᲁ() {
        return ᛸᛴᲈᛳ().ᛸᛲᛵᲁ();
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final ᲀᛸᲁᛱ ᛸᛳᛱᛷ() {
        return null;
    }

    public final ᛷᛳᲇᛲ ᛸᛴᲈᛳ() {
        ᛷᛳᲇᛲ r0 = this.ᲇᛸᛵᛶ;
        return r0 == null ? ᛲᲁᲈᲇ.ᲀᛵᛵᲁ : r0;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᲁᛱᲇᛳ(ᛵᛶᛷᲀ r1) {
        ᛸᛴᲈᛳ().ᲁᛱᲇᛳ(r1);
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᲁᲈᛳᛸ() {
        ᛲᲈᛴᛵ.ᛳᲈᲁᛲ();
        throw null;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᲇᛲᛲᛳ() {
        ᛷᛳᲇᛲ r1;
        this.ᲇᛲᛲᛳ = true;
        if (!this.ᛲᛲᛸᲈ || (r1 = this.ᲇᛸᛵᛶ) == null) {
            return;
        }
        r1.ᲇᛲᛲᛳ();
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final ᲀᛸᲁᛱ ᲇᛸᛵᛶ() {
        return this.ᲁᲈᲁᛶ;
    }
}
