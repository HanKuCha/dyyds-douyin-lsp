package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛸᲈ implements ᛷᲈᛱᛴ, ᛸᛴᲁ {
    public boolean ᛲᛲᛸᲈ;
    public final ᛷᲈᛱᛴ ᛶᛴᛵᲁ;
    public volatile ᛸᛴᲁ ᛸᛲᛵᲁ;
    public volatile ᛲᛴᲈᛸ ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;
    public int ᲇᛸᛵᛶ = 3;
    public int ᛴᛱᛲᛵ = 3;

    public ᲈᛸᲈ(Object obj, ᛷᲈᛱᛴ r3) {
        this.ᲈᛵᲇᛶ = obj;
        this.ᛶᛴᛵᲁ = r3;
    }

    @Override // yyds.ᛸᛴᲁ
    public final void clear() {
        synchronized (this.ᲈᛵᲇᛶ) {
            this.ᛲᛲᛸᲈ = false;
            this.ᲇᛸᛵᛶ = 3;
            this.ᛴᛱᛲᛵ = 3;
            this.ᛸᛲᛵᲁ.clear();
            this.ᲇᛲᛲᛳ.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [yyds.ᛷᲈᛱᛴ] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // yyds.ᛷᲈᛱᛴ
    public final ᛷᲈᛱᛴ getRoot() {
        ?? root;
        synchronized (this.ᲈᛵᲇᛶ) {
            ᛷᲈᛱᛴ r1 = this.ᛶᛴᛵᲁ;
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
        synchronized (this.ᲈᛵᲇᛶ) {
            z = this.ᲇᛸᛵᛶ == 1;
        }
        return z;
    }

    @Override // yyds.ᛸᛴᲁ
    public final boolean ᛲᛲᛸᲈ(ᛸᛴᲁ r3) {
        if (!(r3 instanceof ᲈᛸᲈ)) {
            return false;
        }
        ᲈᛸᲈ r4 = (ᲈᛸᲈ) r3;
        if (this.ᲇᛲᛲᛳ == null) {
            if (r4.ᲇᛲᛲᛳ != null) {
                return false;
            }
        } else if (!this.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ(r4.ᲇᛲᛲᛳ)) {
            return false;
        }
        if (this.ᛸᛲᛵᲁ == null) {
            return r4.ᛸᛲᛵᲁ == null;
        }
        return this.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r4.ᛸᛲᛵᲁ);
    }

    @Override // yyds.ᛸᛴᲁ
    public final void ᛴᛱᛲᛵ() {
        synchronized (this.ᲈᛵᲇᛶ) {
            this.ᛲᛲᛸᲈ = true;
            try {
                if (this.ᲇᛸᛵᛶ != 4 && this.ᛴᛱᛲᛵ != 1) {
                    this.ᛴᛱᛲᛵ = 1;
                    this.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ();
                }
                if (this.ᛲᛲᛸᲈ && this.ᲇᛸᛵᛶ != 1) {
                    this.ᲇᛸᛵᛶ = 1;
                    this.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ();
                }
                this.ᛲᛲᛸᲈ = false;
            } catch (Throwable th) {
                this.ᛲᛲᛸᲈ = false;
                throw th;
            }
        }
    }

    @Override // yyds.ᛷᲈᛱᛴ, yyds.ᛸᛴᲁ
    public final boolean ᛶᛴᛵᲁ() {
        boolean z;
        synchronized (this.ᲈᛵᲇᛶ) {
            z = this.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ() || this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ();
        }
        return z;
    }

    @Override // yyds.ᛷᲈᛱᛴ
    public final boolean ᛸᛲᛵᲁ(ᛸᛴᲁ r3) {
        boolean z;
        synchronized (this.ᲈᛵᲇᛶ) {
            ᛷᲈᛱᛴ r1 = this.ᛶᛴᛵᲁ;
            z = (r1 == null || r1.ᛸᛲᛵᲁ(this)) && r3.equals(this.ᲇᛲᛲᛳ) && !ᛶᛴᛵᲁ();
        }
        return z;
    }

    @Override // yyds.ᛷᲈᛱᛴ
    public final boolean ᛸᛳᛱᛷ(ᛸᛴᲁ r3) {
        boolean z;
        synchronized (this.ᲈᛵᲇᛶ) {
            ᛷᲈᛱᛴ r1 = this.ᛶᛴᛵᲁ;
            z = (r1 == null || r1.ᛸᛳᛱᛷ(this)) && r3.equals(this.ᲇᛲᛲᛳ) && this.ᲇᛸᛵᛶ != 2;
        }
        return z;
    }

    @Override // yyds.ᛷᲈᛱᛴ
    public final boolean ᲀᛵᛵᲁ(ᛸᛴᲁ r3) {
        boolean z;
        synchronized (this.ᲈᛵᲇᛶ) {
            ᛷᲈᛱᛴ r1 = this.ᛶᛴᛵᲁ;
            z = (r1 == null || r1.ᲀᛵᛵᲁ(this)) && (r3.equals(this.ᲇᛲᛲᛳ) || this.ᲇᛸᛵᛶ != 4);
        }
        return z;
    }

    @Override // yyds.ᛸᛴᲁ
    public final boolean ᲁᲈᲁᛶ() {
        boolean z;
        synchronized (this.ᲈᛵᲇᛶ) {
            z = this.ᲇᛸᛵᛶ == 4;
        }
        return z;
    }

    @Override // yyds.ᛸᛴᲁ
    public final boolean ᲇᛲᛲᛳ() {
        boolean z;
        synchronized (this.ᲈᛵᲇᛶ) {
            z = this.ᲇᛸᛵᛶ == 3;
        }
        return z;
    }

    @Override // yyds.ᛷᲈᛱᛴ
    public final void ᲇᛸᛵᛶ(ᛸᛴᲁ r3) {
        synchronized (this.ᲈᛵᲇᛶ) {
            if (!r3.equals(this.ᲇᛲᛲᛳ)) {
                this.ᛴᛱᛲᛵ = 5;
                return;
            }
            this.ᲇᛸᛵᛶ = 5;
            ᛷᲈᛱᛴ r4 = this.ᛶᛴᛵᲁ;
            if (r4 != null) {
                r4.ᲇᛸᛵᛶ(this);
            }
        }
    }

    @Override // yyds.ᛷᲈᛱᛴ
    public final void ᲈᛵᲇᛶ(ᛸᛴᲁ r6) {
        synchronized (this.ᲈᛵᲇᛶ) {
            if (r6.equals(this.ᛸᛲᛵᲁ)) {
                this.ᛴᛱᛲᛵ = 4;
                return;
            }
            this.ᲇᛸᛵᛶ = 4;
            ᛷᲈᛱᛴ r7 = this.ᛶᛴᛵᲁ;
            if (r7 != null) {
                r7.ᲈᛵᲇᛶ(this);
            }
            int i = this.ᛴᛱᛲᛵ;
            boolean z = false;
            if (i != 1 && i != 2 && i != 3) {
                if (i != 4 && i != 5) {
                    throw null;
                }
                z = true;
            }
            if (!z) {
                this.ᛸᛲᛵᲁ.clear();
            }
        }
    }
}
