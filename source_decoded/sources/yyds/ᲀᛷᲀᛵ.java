package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛷᲀᛵ implements ᛷᲈᛱᛴ, ᛸᛴᲁ {
    public final Object ᛶᛴᛵᲁ;
    public volatile ᛸᛴᲁ ᛸᛲᛵᲁ;
    public volatile ᛸᛴᲁ ᲇᛲᛲᛳ;
    public final ᛷᲈᛱᛴ ᲈᛵᲇᛶ;
    public int ᲇᛸᛵᛶ = 3;
    public int ᛴᛱᛲᛵ = 3;

    public ᲀᛷᲀᛵ(Object obj, ᛷᲈᛱᛴ r3) {
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = r3;
    }

    @Override // yyds.ᛸᛴᲁ
    public final void clear() {
        synchronized (this.ᛶᛴᛵᲁ) {
            this.ᲇᛸᛵᛶ = 3;
            this.ᲇᛲᛲᛳ.clear();
            if (this.ᛴᛱᛲᛵ != 3) {
                this.ᛴᛱᛲᛵ = 3;
                this.ᛸᛲᛵᲁ.clear();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [yyds.ᛷᲈᛱᛴ] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // yyds.ᛷᲈᛱᛴ
    public final ᛷᲈᛱᛴ getRoot() {
        ?? root;
        synchronized (this.ᛶᛴᛵᲁ) {
            ᛷᲈᛱᛴ r1 = this.ᲈᛵᲇᛶ;
            this = this;
            if (r1 != null) {
                root = r1.getRoot();
            }
        }
        return root;
    }

    @Override // yyds.ᛸᛴᲁ
    public final boolean isRunning() {
        boolean z;
        synchronized (this.ᛶᛴᛵᲁ) {
            z = true;
            if (this.ᲇᛸᛵᛶ != 1 && this.ᛴᛱᛲᛵ != 1) {
                z = false;
            }
        }
        return z;
    }

    @Override // yyds.ᛸᛴᲁ
    public final boolean ᛲᛲᛸᲈ(ᛸᛴᲁ r4) {
        if (r4 instanceof ᲀᛷᲀᛵ) {
            ᲀᛷᲀᛵ r5 = (ᲀᛷᲀᛵ) r4;
            if (this.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ(r5.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r5.ᛸᛲᛵᲁ)) {
                return true;
            }
        }
        return false;
    }

    @Override // yyds.ᛸᛴᲁ
    public final void ᛴᛱᛲᛵ() {
        synchronized (this.ᛶᛴᛵᲁ) {
            if (this.ᲇᛸᛵᛶ != 1) {
                this.ᲇᛸᛵᛶ = 1;
                this.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ();
            }
        }
    }

    @Override // yyds.ᛷᲈᛱᛴ, yyds.ᛸᛴᲁ
    public final boolean ᛶᛴᛵᲁ() {
        boolean z;
        synchronized (this.ᛶᛴᛵᲁ) {
            z = this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ() || this.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ();
        }
        return z;
    }

    @Override // yyds.ᛷᲈᛱᛴ
    public final boolean ᛸᛲᛵᲁ(ᛸᛴᲁ r6) {
        boolean z;
        boolean zEquals;
        int i;
        synchronized (this.ᛶᛴᛵᲁ) {
            ᛷᲈᛱᛴ r1 = this.ᲈᛵᲇᛶ;
            z = false;
            if (r1 == null || r1.ᛸᛲᛵᲁ(this)) {
                if (this.ᲇᛸᛵᛶ != 5) {
                    zEquals = r6.equals(this.ᲇᛲᛲᛳ);
                } else {
                    zEquals = r6.equals(this.ᛸᛲᛵᲁ) && ((i = this.ᛴᛱᛲᛵ) == 4 || i == 5);
                }
                if (zEquals) {
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // yyds.ᛷᲈᛱᛴ
    public final boolean ᛸᛳᛱᛷ(ᛸᛴᲁ r3) {
        boolean z;
        synchronized (this.ᛶᛴᛵᲁ) {
            ᛷᲈᛱᛴ r1 = this.ᲈᛵᲇᛶ;
            z = (r1 == null || r1.ᛸᛳᛱᛷ(this)) && r3.equals(this.ᲇᛲᛲᛳ);
        }
        return z;
    }

    @Override // yyds.ᛷᲈᛱᛴ
    public final boolean ᲀᛵᛵᲁ(ᛸᛴᲁ r2) {
        boolean z;
        synchronized (this.ᛶᛴᛵᲁ) {
            ᛷᲈᛱᛴ r0 = this.ᲈᛵᲇᛶ;
            z = r0 == null || r0.ᲀᛵᛵᲁ(this);
        }
        return z;
    }

    @Override // yyds.ᛸᛴᲁ
    public final boolean ᲁᲈᲁᛶ() {
        boolean z;
        synchronized (this.ᛶᛴᛵᲁ) {
            z = this.ᲇᛸᛵᛶ == 4 || this.ᛴᛱᛲᛵ == 4;
        }
        return z;
    }

    @Override // yyds.ᛸᛴᲁ
    public final boolean ᲇᛲᛲᛳ() {
        boolean z;
        synchronized (this.ᛶᛴᛵᲁ) {
            z = this.ᲇᛸᛵᛶ == 3 && this.ᛴᛱᛲᛵ == 3;
        }
        return z;
    }

    @Override // yyds.ᛷᲈᛱᛴ
    public final void ᲇᛸᛵᛶ(ᛸᛴᲁ r3) {
        synchronized (this.ᛶᛴᛵᲁ) {
            if (r3.equals(this.ᛸᛲᛵᲁ)) {
                this.ᛴᛱᛲᛵ = 5;
                ᛷᲈᛱᛴ r4 = this.ᲈᛵᲇᛶ;
                if (r4 != null) {
                    r4.ᲇᛸᛵᛶ(this);
                }
                return;
            }
            this.ᲇᛸᛵᛶ = 5;
            if (this.ᛴᛱᛲᛵ != 1) {
                this.ᛴᛱᛲᛵ = 1;
                this.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ();
            }
        }
    }

    @Override // yyds.ᛷᲈᛱᛴ
    public final void ᲈᛵᲇᛶ(ᛸᛴᲁ r4) {
        synchronized (this.ᛶᛴᛵᲁ) {
            if (r4.equals(this.ᲇᛲᛲᛳ)) {
                this.ᲇᛸᛵᛶ = 4;
            } else if (r4.equals(this.ᛸᛲᛵᲁ)) {
                this.ᛴᛱᛲᛵ = 4;
            }
            ᛷᲈᛱᛴ r5 = this.ᲈᛵᲇᛶ;
            if (r5 != null) {
                r5.ᲈᛵᲇᛶ(this);
            }
        }
    }
}
