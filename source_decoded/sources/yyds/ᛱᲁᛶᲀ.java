package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᛶᲀ extends ᛲᛴᛵᲀ {
    public Object ᛲᛲᛸᲈ;
    public final ᛵᛱᛵ ᛶᛲᲁᲀ;
    public ᛴᛱᛳᛱ ᛷᲈᛸᲀ;
    public ᛷᛲᛱᲇ ᛸᛳᛱᛷ;
    public ᛷᛲᛱᲇ ᲀᛵᛵᲁ;
    public final ᛸᛲᲁᲀ ᲁᲈᛳᛸ;
    public Object ᲁᲈᲁᛶ;

    public ᛱᲁᛶᲀ() {
        super((byte) 3);
        this.ᲁᲈᛳᛸ = new ᛸᛲᲁᲀ(this, (byte) 27);
        ᲁᲈᛳᛸ r0 = new ᲁᲈᛳᛸ(this, (byte) 11);
        ᛲᲁᲈᲇ.ᲈᛵᲇᛶ(ᛲᲁᲈᲇ.ᛶᛴᛵᲁ);
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            ᛲᲁᲈᲇ.ᲁᲈᲁᛶ = ᲈᛴᛱᛵ.ᛶᛱᲇᛶ(ᛲᲁᲈᲇ.ᲁᲈᲁᛶ, r0);
        }
        this.ᛶᛲᲁᲀ = new ᛵᛱᛵ(r0, (byte) 7);
    }

    @Override // yyds.ᛲᛴᛵᲀ
    public final void ᛸᛲᛵᲁ() {
        synchronized (this.ᛴᛱᛲᛵ) {
            this.ᛲᛲᛸᲈ = this.ᲁᲈᲁᛶ;
            if (this.ᲀᛵᛵᲁ == null) {
                this.ᛸᛳᛱᛷ = null;
            } else {
                ᛷᛲᛱᲇ r1 = this.ᛸᛳᛱᛷ;
                if (r1 == null) {
                    int i = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
                    r1 = new ᛷᛲᛱᲇ();
                    this.ᛸᛳᛱᛷ = r1;
                }
                this.ᛸᛳᛱᛷ = this.ᲀᛵᛵᲁ;
                this.ᲀᛵᛵᲁ = r1;
            }
        }
    }

    @Override // yyds.ᛲᛴᛵᲀ
    public final void ᛸᛳᛱᛷ(ᛴᛱᛳᛱ r1) {
        this.ᛷᲈᛸᲀ = null;
        this.ᲁᲈᲁᛶ = null;
        this.ᲀᛵᛵᲁ = null;
        ᛸᛲᛵᲁ();
    }

    @Override // yyds.ᛲᛴᛵᲀ
    public final ᲀᛸᲁᛱ ᲁᲈᲁᛶ(ᛴᛱᛳᛱ r2) {
        ᛴᛱᛳᛱ r0 = this.ᛷᲈᛸᲀ;
        if (r0 != null && !r0.equals(r2)) {
            ᛲᲇᛵᲇ.ᲈᛵᲇᛶ("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        this.ᛷᲈᛸᲀ = r2;
        return this.ᲁᲈᛳᛸ;
    }

    @Override // yyds.ᛲᛴᛵᲀ
    public final void ᲇᛲᛲᛳ(ᛴᛱᛳᛱ r1) {
        this.ᲁᲈᲁᛶ = null;
        this.ᲀᛵᛵᲁ = null;
    }

    @Override // yyds.ᛲᛴᛵᲀ
    public final void ᲇᛸᛵᛶ() {
        this.ᛶᛲᲁᲀ.ᲇᛲᛲᛳ();
        this.ᲁᲈᲁᛶ = null;
        this.ᲀᛵᛵᲁ = null;
        synchronized (this.ᛴᛱᛲᛵ) {
            this.ᛷᲈᛸᲀ = null;
            this.ᛲᛲᛸᲈ = null;
            this.ᛸᛳᛱᛷ = null;
        }
    }
}
