package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᲈᲀ implements ᲇᛷᛲᛴ, ᲇᲇᛲᛸ {
    public final ᲇᛸᲇᛶ ᛲᛲᛸᲈ;
    public final ᲈᛲᛵᛷ ᛴᛱᛲᛵ;
    public ᲀᲇᛷᛶ ᛸᛳᛱᛷ;
    public ᲁᛷᛷᛴ ᲀᛵᛵᲁ = ᛸᲁᛲᛳ.ᛶᛴᛵᲁ;
    public boolean ᲁᲈᲁᛶ;

    public ᛸᛴᲈᲀ(ᲈᛲᛵᛷ r1, ᲇᛸᲇᛶ r2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
    }

    public final void ᛴᛱᛲᛵ(ᛶᲀᲇᲁ r3) {
        this.ᛴᛱᛲᛵ.setOnReadyForComposition(new ᛳᛱᛴᛱ(this, (ᲁᛷᛷᛴ) r3, (byte) 4));
    }

    public final void ᛶᛴᛵᲁ() {
        if (!this.ᲁᲈᲁᛶ) {
            this.ᲁᲈᲁᛶ = true;
            this.ᛴᛱᛲᛵ.getView().setTag(1711867462, null);
            ᲀᲇᛷᛶ r0 = this.ᛸᛳᛱᛷ;
            if (r0 != null) {
                r0.ᛴᛱᛲᛵ(this);
            }
            this.ᛸᛳᛱᛷ = null;
        }
        this.ᛲᛲᛸᲈ.ᲁᲈᛳᛸ();
    }

    @Override // yyds.ᲇᲇᛲᛸ
    public final void ᲇᛸᛵᛶ(ᛴᛶᛲᛲ r1, ᛶᛴᛳᛲ r2) {
        if (r2 == ᛶᛴᛳᛲ.ON_DESTROY) {
            ᛶᛴᛵᲁ();
        } else {
            if (r2 != ᛶᛴᛳᛲ.ON_CREATE || this.ᲁᲈᲁᛶ) {
                return;
            }
            ᛴᛱᛲᛵ(this.ᲀᛵᛵᲁ);
        }
    }
}
