package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᲈᛸ extends ᛵᛶᛴ implements ᲇᛲᛳᛷ, ᲁᛷᛷᲈ, ᲇᛲᛴᲈ, ᲇᛳᛵᛲ, ᛵᛵᛵ {
    public static final ᲀᛷᲇᛵ ᛲᲀᛳᛶ = new ᲀᛷᲇᛵ((byte) 1);
    public final ᛴᛵᛳᛷ ᛳᲈᲁᛲ;
    public ᲈᲈᲇᛴ ᛶᛱᛳᛸ;
    public ᛶᛵᲁᛵ ᛸᛴᲈᛳ;
    public ᛴᛶᛴᲀ ᲇᲈᛷᲈ;
    public final ᛶᛲᲈᲈ ᲈᛴᛱᲇ;

    public ᛱᛵᲈᛸ(ᛶᛵᲁᛵ r9, ᛶᛲᲈᲈ r10) {
        this.ᛸᛴᲈᛳ = r9;
        this.ᲈᛴᛱᲇ = r10;
        ᛴᛵᛳᛷ r8 = new ᛴᛵᛳᛷ(0, 10, new ᲀᛷᛳᛲ(2, this, ᛱᛵᲈᛸ.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 4));
        ᛸᛸᛶᲈ(r8);
        this.ᛳᲈᲁᛲ = r8;
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛱᲀᛲᲀ() {
    }

    @Override // yyds.ᛵᛵᛵ
    public final Object ᛶᛲᲁᲀ() {
        return ᛲᲀᛳᛶ;
    }

    @Override // yyds.ᲇᛲᛳᛷ
    public final void ᛶᲈᛸ(ᛳᛷᛴᛱ r11) {
        boolean z = this.ᛳᲈᲁᛲ.ᛷᛵᲈᛱ().ᛶᛴᛵᲁ();
        ᛳᛲᲇᲇ[] r1 = ᛸᛷᲀᲈ.ᛶᛴᛵᲁ;
        ᲀᛳᛱᲇ r2 = ᛲᛵᲁᛷ.ᲁᲈᛳᛸ;
        ᛳᛲᲇᲇ r3 = ᛸᛷᲀᲈ.ᛶᛴᛵᲁ[4];
        r11.ᛶᛴᛵᲁ(r2, Boolean.valueOf(z));
        r11.ᛶᛴᛵᲁ(ᲈᛸᲇᲈ.ᛵᲇᛴᲇ, new ᛵᲈᛲᛴ(null, new ᛵᛷᲈᲇ(0, this, ᛱᛵᲈᛸ.class, "requestFocus", "requestFocus()Z", 0, (byte) 5)));
    }

    public final void ᛷᛵᲈᛱ(ᛶᛵᲁᛵ r3) {
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛴᲈᛳ, r3)) {
            return;
        }
        ᛶᛵᲁᛵ r0 = this.ᛸᛴᲈᛳ;
        if (r0 != null && this.ᛶᛱᛳᛸ != null) {
            r0.ᲈᛵᲇᛶ(new ᛲᲇᲀᲇ());
        }
        this.ᛶᛱᛳᛸ = null;
        this.ᛸᛴᲈᛳ = r3;
    }

    @Override // yyds.ᲁᛷᛷᲈ
    public final void ᛷᲈᛸᲀ(ᛴᛶᛴᲀ r2) {
        this.ᲇᲈᛷᲈ = r2;
        if (this.ᛳᲈᲁᛲ.ᛷᛵᲈᛱ().ᛶᛴᛵᲁ()) {
            boolean z = r2.ᛲᲈᛳᲀ().ᲁᛵᲀᛵ;
            ᛲᛸᛲᲈ r0 = ᛶᲈᛱᛱ.ᲈᛶᛱᛳ;
            if (!z) {
                if (this.ᲁᛵᲀᛵ) {
                    ᛴᛵᲈᛷ.ᲇᛸᛵᛶ(this, r0);
                }
            } else {
                ᛴᛶᛴᲀ r3 = this.ᲇᲈᛷᲈ;
                if (r3 != null && r3.ᛲᲈᛳᲀ().ᲁᛵᲀᛵ && this.ᲁᛵᲀᛵ) {
                    ᛴᛵᲈᛷ.ᲇᛸᛵᛶ(this, r0);
                }
            }
        }
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final boolean ᛸᲀᲇᛲ() {
        return false;
    }

    public final void ᲇᲀᛵᛴ(ᛶᛵᲁᛵ r8, ᲇᛵᲈᛷ r9) {
        if (!this.ᲁᛵᲀᛵ) {
            r8.ᲈᛵᲇᛶ(r9);
            return;
        }
        ᛵᛳᛵᛶ r0 = (ᛵᛳᛵᛶ) ((ᛲᲁᲇᛱ) ᛸᛲᛱᲀ()).ᛴᛱᛲᛵ.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᲇᛱᲈᛵ((Object) r8, (Object) r9, (Object) (r0 != null ? r0.ᲇᲈᛱᛵ(new ᲁᛱᲀᲈ(r8, r9, (byte) 15)) : null), (ᛲᛲᛷ) null, (byte) 10));
    }

    @Override // yyds.ᲇᛳᛵᛲ
    public final void ᲇᲈᛷᲈ() {
        ᛶᲀᛳᛲ r0 = new ᛶᲀᛳᛲ();
        ᛲᲈᛴᛵ.ᛶᛲᲁᲀ(this, new ᲀᛶᛱᲀ(r0, this, (byte) 5));
        if (r0.ᛴᛱᛲᛵ == null) {
            this.ᛳᲈᲁᛲ.ᛷᛵᲈᛱ().ᛶᛴᛵᲁ();
        } else {
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        }
    }
}
