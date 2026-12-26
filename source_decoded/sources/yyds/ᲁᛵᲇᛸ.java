package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛵᲇᛸ extends ᛷᲁᛷᛳ {
    public final ᛷᲁᛷᛳ ᛲᛴᲁᛷ;
    public final boolean ᛵᛷᛶ;
    public ᲀᛸᲁᛱ ᛸᛳᛶᲁ;
    public ᲀᛸᲁᛱ ᲁᛵᲀᛵ;
    public final boolean ᲇᲈᛱᛵ;
    public final long ᲈᛶᛱᛳ;

    /* JADX WARN: Illegal instructions before constructor call */
    public ᲁᛵᲇᛸ(ᛷᲁᛷᛳ r8, ᲀᛸᲁᛱ r9, ᲀᛸᲁᛱ r10, boolean z, boolean z2) {
        ᲀᛸᲁᛱ r11;
        ᲀᛸᲁᛱ r0;
        ᛳᛵᲀᛸ r1 = ᛲᲁᲈᲇ.ᛶᛴᛵᲁ;
        super(0L, ᛶᛳᛶᛳ.ᲀᛵᛵᲁ, ᛲᲁᲈᲇ.ᛸᛳᛱᛷ(r9, (r8 == null || (r0 = r8.ᲇᛸᛵᛶ()) == null) ? ᛲᲁᲈᲇ.ᲀᛵᛵᲁ.ᲇᛸᛵᛶ : r0, z), ᛲᲁᲈᲇ.ᲀᛵᛵᲁ(r10, (r8 == null || (r11 = r8.ᛸᛳᛱᛷ()) == null) ? ᛲᲁᲈᲇ.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ : r11));
        this.ᛲᛴᲁᛷ = r8;
        this.ᲇᲈᛱᛵ = z;
        this.ᛵᛷᛶ = z2;
        this.ᛸᛳᛶᲁ = this.ᲇᛸᛵᛶ;
        this.ᲁᛵᲀᛵ = this.ᛴᛱᛲᛵ;
        this.ᲈᛶᛱᛳ = ᛳᛲᛵᲁ.ᛸᛲᛵᲁ();
    }

    public final ᛷᲁᛷᛳ ᛱᛸᛷᛸ() {
        ᛷᲁᛷᛳ r0 = this.ᛲᛴᲁᛷ;
        return r0 == null ? ᛲᲁᲈᲇ.ᲀᛵᛵᲁ : r0;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final long ᛲᛲᛸᲈ() {
        return ᛱᛸᛷᛸ().ᛲᛲᛸᲈ();
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final boolean ᛴᛱᛲᛵ() {
        return ᛱᛸᛷᛸ().ᛴᛱᛲᛵ();
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final ᛷᛳᲇᛲ ᛵᲇᛴᲇ(ᲀᛸᲁᛱ r3) {
        ᲀᛸᲁᛱ r4 = ᛲᲁᲈᲇ.ᛸᛳᛱᛷ(r3, this.ᛸᛳᛶᲁ, true);
        return !this.ᲇᲈᛱᛵ ? ᛲᲁᲈᲇ.ᲇᛸᛵᛶ(ᛱᛸᛷᛸ().ᛵᲇᛴᲇ(null), r4, true) : ᛱᛸᛷᛸ().ᛵᲇᛴᲇ(r4);
    }

    @Override // yyds.ᛷᲁᛷᛳ
    public final ᛷᛲᛱᲇ ᛶᛱᛳᛸ() {
        return ᛱᛸᛷᛸ().ᛶᛱᛳᛸ();
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final void ᛶᛲᲁᲀ() {
        ᛱᛸᛷᛸ().ᛶᛲᲁᲀ();
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final void ᛷᲈᛸᲀ() {
        ᛲᲈᛴᛵ.ᛳᲈᲁᛲ();
        throw null;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final ᛶᛳᛶᛳ ᛸᛲᛵᲁ() {
        return ᛱᛸᛷᛸ().ᛸᛲᛵᲁ();
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final ᲀᛸᲁᛱ ᛸᛳᛱᛷ() {
        return this.ᲁᛵᲀᛵ;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᛸᛳᛶᲁ(ᛶᛳᛶᛳ r1) {
        ᛲᲈᛴᛵ.ᛳᲈᲁᛲ();
        throw null;
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final void ᲁᛱᲇᛳ(ᛵᛶᛷᲀ r1) {
        ᛱᛸᛷᛸ().ᲁᛱᲇᛳ(r1);
    }

    @Override // yyds.ᛷᲁᛷᛳ
    public final void ᲁᛵᛵᛶ(ᛷᛲᛱᲇ r1) {
        ᛲᲈᛴᛵ.ᛳᲈᲁᛲ();
        throw null;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᲁᛵᲀᛵ(long j) {
        ᛲᲈᛴᛵ.ᛳᲈᲁᛲ();
        throw null;
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final void ᲁᲈᛳᛸ() {
        ᛲᲈᛴᛵ.ᛳᲈᲁᛲ();
        throw null;
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final int ᲁᲈᲁᛶ() {
        return ᛱᛸᛷᛸ().ᲁᲈᲁᛶ();
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final void ᲇᛲᛲᛳ() {
        ᛷᲁᛷᛳ r1;
        this.ᲇᛲᛲᛳ = true;
        if (!this.ᛵᛷᛶ || (r1 = this.ᛲᛴᲁᛷ) == null) {
            return;
        }
        r1.ᲇᛲᛲᛳ();
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final ᲀᛸᲁᛱ ᲇᛸᛵᛶ() {
        return this.ᛸᛳᛶᲁ;
    }

    @Override // yyds.ᛷᲁᛷᛳ
    public final ᛷᲁᛷᛳ ᲇᲀᛴᛸ(ᲀᛸᲁᛱ r9, ᲀᛸᲁᛱ r10) {
        ᲀᛸᲁᛱ r4 = ᛲᲁᲈᲇ.ᛸᛳᛱᛷ(r9, this.ᛸᛳᛶᲁ, true);
        ᲀᛸᲁᛱ r5 = ᛲᲁᲈᲇ.ᲀᛵᛵᲁ(r10, this.ᲁᛵᲀᛵ);
        return !this.ᲇᲈᛱᛵ ? new ᲁᛵᲇᛸ(ᛱᛸᛷᛸ().ᲇᲀᛴᛸ(null, r5), r4, r5, false, true) : ᛱᛸᛷᛸ().ᲇᲀᛴᛸ(r4, r5);
    }

    @Override // yyds.ᛷᲁᛷᛳ
    /* JADX INFO: renamed from: ᲇᲈᛷᲈ */
    public final ᲀᛸᲁᛱ ᲇᛸᛵᛶ() {
        return this.ᛸᛳᛶᲁ;
    }

    @Override // yyds.ᛷᲁᛷᛳ
    public final ᛷᛴᛱᲀ ᲈᛴᛱᲇ() {
        return ᛱᛸᛷᛸ().ᲈᛴᛱᲇ();
    }

    @Override // yyds.ᛷᲁᛷᛳ, yyds.ᛷᛳᲇᛲ
    public final void ᲈᛶᛱᛳ(int i) {
        ᛱᛸᛷᛸ().ᲈᛶᛱᛳ(i);
    }
}
