package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛶᛴᲀ implements ᛷᲈᛱᲈ, ᲀᛴᛲᛴ {
    public static final ᲇᛷᛷᛴ ᛸᛳᛱᛷ = new ᲇᛷᛷᛴ(0);
    public final ᛲᛶᛴᲀ ᛲᛲᛸᲈ = this;
    public final ᲁᲇᛷᛱ ᛴᛱᛲᛵ;
    public volatile ᲁᲇᛷᛱ ᲁᲈᲁᛶ;

    public ᛲᛶᛴᲀ(ᲁᲇᛷᛱ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᲀᛴᛲᛴ
    public final void ᛲᛲᛸᲈ() {
        ᲈᛵᲇᛶ();
    }

    @Override // yyds.ᲀᛴᛲᛴ
    public final void ᛶᛴᛵᲁ() {
    }

    @Override // yyds.ᛷᲈᛱᲈ
    public final ᲁᲇᛷᛱ ᛸᛳᛱᛷ() {
        ᲁᲇᛷᛱ r2;
        ᲁᲇᛷᛱ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null && r0 != ᛸᛳᛱᛷ) {
            return r0;
        }
        ᛸᛸᲁᛸ r1 = (ᛸᛸᲁᛸ) this.ᛴᛱᛲᛵ.ᛳᲈᲁᛲ(ᛸᛸᲁᛸ.ᛲᛲᛸᲈ);
        ᲁᲇᛷᛱ r3 = r1 != null ? new ᛸᛲᲈᲁ(r1, this) : ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
        synchronized (this.ᛲᛲᛸᲈ) {
            r2 = this.ᲁᲈᲁᛶ;
            if (r2 == null) {
                ᲁᲇᛷᛱ r4 = this.ᛴᛱᛲᛵ;
                r2 = r4.ᲇᲀᛴᛸ(new ᛶᛸᛳ((ᛵᛳᛵᛶ) r4.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ))).ᲇᲀᛴᛸ(ᛲᛲᲈᛶ.ᛴᛱᛲᛵ).ᲇᲀᛴᛸ(r3);
            } else if (r2 == ᛸᛳᛱᛷ) {
                ᲁᲇᛷᛱ r5 = this.ᛴᛱᛲᛵ;
                ᛶᛸᛳ r6 = new ᛶᛸᛳ((ᛵᛳᛵᛶ) r5.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ));
                r6.ᲈᛴᛱᲇ(new ᲀᛴᛷᛸ((byte) 0));
                r2 = r5.ᲇᲀᛴᛸ(r6).ᲇᲀᛴᛸ(ᛲᛲᲈᛶ.ᛴᛱᛲᛵ).ᲇᲀᛴᛸ(r3);
            }
            this.ᲁᲈᲁᛶ = r2;
        }
        return r2;
    }

    @Override // yyds.ᲀᛴᛲᛴ
    public final void ᲁᲈᲁᛶ() {
        ᲈᛵᲇᛶ();
    }

    public final void ᲈᛵᲇᛶ() {
        synchronized (this.ᛲᛲᛸᲈ) {
            ᲁᲇᛷᛱ r1 = this.ᲁᲈᲁᛶ;
            if (r1 == null) {
                this.ᲁᲈᲁᛶ = ᛸᛳᛱᛷ;
            } else {
                ᲀᛴᛷᛸ r3 = new ᲀᛴᛷᛸ((byte) 0);
                ᛵᛳᛵᛶ r2 = (ᛵᛳᛵᛶ) r1.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
                if (r2 != null) {
                    r2.ᲇᛲᛲᛳ(r3);
                }
            }
        }
    }
}
