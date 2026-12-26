package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᛱᛸ extends ᲁᛱᛵᲁ implements ᛵᛵᛵ, ᛶᛴᛷᛳ {
    public ᛶᛴᛱᛸ ᛵᲇᛴᲇ;
    public long ᛸᛴᲈᛳ;
    public ᛶᛴᛱᛸ ᲈᛶᛱᛳ;

    public final void ᛲᛶᲀᲀ() {
        ᛶᛴᛱᛸ r0 = this.ᛵᲇᛴᲇ;
        if (r0 != null) {
            r0.ᛲᛶᲀᲀ();
        }
        ᛶᛴᛱᛸ r1 = this.ᲈᛶᛱᛳ;
        if (r1 != null) {
            r1.ᛲᛶᲀᲀ();
        }
        this.ᲈᛶᛱᛳ = null;
    }

    public final void ᛲᛸᛱᛷ() {
        ᛶᛴᛱᛸ r0 = this.ᛵᲇᛴᲇ;
        if (r0 != null) {
            r0.ᛲᛸᛱᛷ();
            return;
        }
        ᛶᛴᛱᛸ r1 = this.ᲈᛶᛱᛳ;
        if (r1 != null) {
            r1.ᛲᛸᛱᛷ();
        }
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛳᛵᲀᛶ() {
        this.ᛵᲇᛴᲇ = null;
        this.ᲈᛶᛱᛳ = null;
    }

    @Override // yyds.ᛵᛵᛵ
    public final Object ᛶᛲᲁᲀ() {
        return ᛱᲇᛵ.ᲀᛵᛵᲁ;
    }

    public final void ᛷᛵᲈᛱ() {
        ᛶᛴᛱᛸ r0 = this.ᛵᲇᛴᲇ;
        if (r0 != null) {
            r0.ᛷᛵᲈᛱ();
            return;
        }
        ᛶᛴᛱᛸ r1 = this.ᲈᛶᛱᛳ;
        if (r1 != null) {
            r1.ᛷᛵᲈᛱ();
        }
    }

    public final boolean ᛸᛸᛶᲈ() {
        ᛶᛴᛱᛸ r0 = this.ᲈᛶᛱᛳ;
        if (r0 != null) {
            return r0.ᛸᛸᛶᲈ();
        }
        ᛶᛴᛱᛸ r1 = this.ᛵᲇᛴᲇ;
        if (r1 != null) {
            return r1.ᛸᛸᛶᲈ();
        }
        return false;
    }

    @Override // yyds.ᛶᛴᛷᛳ, yyds.ᛳᛸᲇᛱ
    public final void ᲇᛲᛲᛳ(long j) {
        this.ᛸᛴᲈᛳ = j;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    public final void ᲇᲀᛵᛴ(ᛶᲀᛸᛱ r5) {
        ᛵᛵᛵ r1;
        ᛶᛴᛱᛸ r2;
        ᛶᛴᛱᛸ r0;
        ᛶᛴᛱᛸ r3 = this.ᲈᛶᛱᛳ;
        if (r3 == null || !ᛵᛳᲁᲈ.ᲁᲈᲁᛶ(r3, ᲁᛱᛶᛷ.ᛵᛷᛶ(r5))) {
            if (this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                ᛶᲀᛳᛲ r4 = new ᛶᲀᛳᛲ();
                ᛴᛵᲈᛷ.ᲇᲈᛷᲈ(this, new ᲇᛷᛳᲀ(r4, this, r5, (byte) 0));
                r1 = (ᛵᛵᛵ) r4.ᛴᛱᛲᛵ;
            } else {
                r1 = null;
            }
            r2 = (ᛶᛴᛱᛸ) r1;
        } else {
            r2 = r3;
        }
        if (r2 != null) {
            if (r3 == null) {
                r2.ᛲᛸᛱᛷ();
                r2.ᲇᲀᛵᛴ(r5);
                ᛶᛴᛱᛸ r6 = this.ᛵᲇᛴᲇ;
                if (r6 != null) {
                    r6.ᛲᛶᲀᲀ();
                }
            } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2, r3)) {
                if (r2 != null) {
                    r2.ᛲᛸᛱᛷ();
                    r2.ᲇᲀᛵᛴ(r5);
                }
                if (r3 != null) {
                    r3.ᛲᛶᲀᲀ();
                }
            } else if (r2 != null) {
                r2.ᲇᲀᛵᛴ(r5);
            } else {
                r0 = this.ᛵᲇᛴᲇ;
                if (r0 != null) {
                    r0.ᲇᲀᛵᛴ(r5);
                }
            }
        } else if (r3 != null) {
            ᛶᛴᛱᛸ r7 = this.ᛵᲇᛴᲇ;
            if (r7 != null) {
                r7.ᛲᛸᛱᛷ();
                r7.ᲇᲀᛵᛴ(r5);
            }
            r3.ᛲᛶᲀᲀ();
        } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2, r3)) {
            if (r2 != null) {
                r2.ᛲᛸᛱᛷ();
                r2.ᲇᲀᛵᛴ(r5);
            }
            if (r3 != null) {
                r3.ᛲᛶᲀᲀ();
            }
        } else if (r2 != null) {
            r2.ᲇᲀᛵᛴ(r5);
        } else {
            r0 = this.ᛵᲇᛴᲇ;
            if (r0 != null) {
                r0.ᲇᲀᛵᛴ(r5);
            }
        }
        this.ᲈᛶᛱᛳ = r2;
    }
}
