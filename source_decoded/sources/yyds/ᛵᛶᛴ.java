package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛶᛴ extends ᲁᛱᛵᲁ {
    public ᲁᛱᛵᲁ ᛵᲇᛴᲇ;
    public final int ᲈᛶᛱᛳ = ᛵᛵᲁᲇ.ᛸᛲᛵᲁ(this);

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛲᛲᛱᲀ() {
        for (ᲁᛱᛵᲁ r0 = this.ᛵᲇᛴᲇ; r0 != null; r0 = r0.ᛷᲈᛸᲀ) {
            r0.ᛲᛲᛱᲀ();
        }
        super.ᛲᛲᛱᲀ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r2v2, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void ᛲᛶᲀᲀ(int i, boolean z) {
        ᲁᛱᛵᲁ r4;
        int i2 = this.ᲁᲈᲁᛶ;
        this.ᲁᲈᲁᛶ = i;
        if (i2 != i) {
            ᲁᛱᛵᲁ r0 = this.ᛴᛱᛲᛵ;
            if (r0 == this) {
                this.ᛸᛳᛱᛷ = i;
            }
            boolean z2 = this.ᲁᛵᲀᛵ;
            ?? r2 = this;
            if (z2) {
                while (r2 != 0) {
                    i |= r2.ᲁᲈᲁᛶ;
                    r2.ᲁᲈᲁᛶ = i;
                    if (r2 == r0) {
                        break;
                    } else {
                        r2 = r2.ᲀᛵᛵᲁ;
                    }
                }
                if (z && r2 == r0) {
                    i = ᛵᛵᲁᲇ.ᲇᛸᛵᛶ(r0);
                    r0.ᲁᲈᲁᛶ = i;
                }
                int i3 = i | ((r2 == 0 || (r4 = r2.ᛷᲈᛸᲀ) == null) ? 0 : r4.ᛸᛳᛱᛷ);
                for (?? r3 = r2; r3 != 0; r3 = r3.ᲀᛵᛵᲁ) {
                    i3 |= r3.ᲁᲈᲁᛶ;
                    r3.ᛸᛳᛱᛷ = i3;
                }
            }
        }
    }

    public final void ᛲᛸᛱᛷ(ᛳᲈᲀᛳ r7) {
        ᲁᛱᛵᲁ r2 = null;
        for (ᲁᛱᛵᲁ r0 = this.ᛵᲇᛴᲇ; r0 != null; r0 = r0.ᛷᲈᛸᲀ) {
            if (r0 == r7) {
                boolean z = r0.ᲁᛵᲀᛵ;
                if (z) {
                    ᲇᛷᛵᛴ r4 = ᛵᛵᲁᲇ.ᛶᛴᛵᲁ;
                    if (!z) {
                        ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("autoInvalidateRemovedNode called on unattached node");
                    }
                    ᛵᛵᲁᲇ.ᛶᛴᛵᲁ(r0, -1, 2);
                    r0.ᛶᛱᲇᛶ();
                    r0.ᛲᛲᛱᲀ();
                }
                r0.ᛸᛷᛶᛳ(r0);
                r0.ᛸᛳᛱᛷ = 0;
                ᲁᛱᛵᲁ r8 = r0.ᛷᲈᛸᲀ;
                if (r2 == null) {
                    this.ᛵᲇᛴᲇ = r8;
                } else {
                    r2.ᛷᲈᛸᲀ = r8;
                }
                r0.ᛷᲈᛸᲀ = null;
                r0.ᲀᛵᛵᲁ = null;
                int i = this.ᲁᲈᲁᛶ;
                int i2 = ᛵᛵᲁᲇ.ᲇᛸᛵᛶ(this);
                ᛲᛶᲀᲀ(i2, true);
                if (this.ᲁᛵᲀᛵ && (i & 2) != 0 && (i2 & 2) == 0) {
                    ᛶᛸᲁᛳ r9 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this).ᛶᲈᛸ;
                    this.ᛴᛱᛲᛵ.ᛳᛶᲇᛵ(null);
                    r9.ᛲᛲᛸᲈ();
                    return;
                }
                return;
            }
            r2 = r0;
        }
        ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(r7, "Could not find delegate: ");
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛳᛶᲇᛵ(ᛴᛶᛴᲀ r1) {
        this.ᛶᛲᲁᲀ = r1;
        for (ᲁᛱᛵᲁ r0 = this.ᛵᲇᛴᲇ; r0 != null; r0 = r0.ᛷᲈᛸᲀ) {
            r0.ᛳᛶᲇᛵ(r1);
        }
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛵᛵᛴ() {
        super.ᛵᛵᛴ();
        for (ᲁᛱᛵᲁ r0 = this.ᛵᲇᛴᲇ; r0 != null; r0 = r0.ᛷᲈᛸᲀ) {
            r0.ᛵᛵᛴ();
        }
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛶᛱᲇᛶ() {
        super.ᛶᛱᲇᛶ();
        for (ᲁᛱᛵᲁ r0 = this.ᛵᲇᛴᲇ; r0 != null; r0 = r0.ᛷᲈᛸᲀ) {
            r0.ᛶᛱᲇᛶ();
        }
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛸᛷᛶᛳ(ᲁᛱᛵᲁ r1) {
        this.ᛴᛱᛲᛵ = r1;
        for (ᲁᛱᛵᲁ r0 = this.ᛵᲇᛴᲇ; r0 != null; r0 = r0.ᛷᲈᛸᲀ) {
            r0.ᛸᛷᛶᛳ(r1);
        }
    }

    public final void ᛸᛸᛶᲈ(ᛳᲈᲀᛳ r7) {
        ᲁᛱᛵᲁ r0 = ((ᲁᛱᛵᲁ) r7).ᛴᛱᛲᛵ;
        if (r0 != r7) {
            ᲁᛱᛵᲁ r8 = r7 instanceof ᲁᛱᛵᲁ ? (ᲁᛱᛵᲁ) r7 : null;
            ᲁᛱᛵᲁ r1 = r8 != null ? r8.ᲀᛵᛵᲁ : null;
            if (r0 == this.ᛴᛱᛲᛵ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1, this)) {
                return;
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot delegate to an already delegated node");
            return;
        }
        if (r0.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Cannot delegate to an already attached node");
        }
        r0.ᛸᛷᛶᛳ(this.ᛴᛱᛲᛵ);
        int i = this.ᲁᲈᲁᛶ;
        int i2 = ᛵᛵᲁᲇ.ᲇᛸᛵᛶ(r0);
        r0.ᲁᲈᲁᛶ = i2;
        int i3 = this.ᲁᲈᲁᛶ;
        int i4 = i2 & 2;
        if (i4 != 0 && (i3 & 2) != 0 && !(this instanceof ᛶᲀᛲᛶ)) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + r0);
        }
        r0.ᛷᲈᛸᲀ = this.ᛵᲇᛴᲇ;
        this.ᛵᲇᛴᲇ = r0;
        r0.ᲀᛵᛵᲁ = this;
        ᛲᛶᲀᲀ(this.ᲁᲈᲁᛶ | i2, false);
        if (this.ᲁᛵᲀᛵ) {
            if (i4 == 0 || (i & 2) != 0) {
                ᛳᛶᲇᛵ(this.ᛶᛲᲁᲀ);
            } else {
                ᛶᛸᲁᛳ r9 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this).ᛶᲈᛸ;
                this.ᛴᛱᛲᛵ.ᛳᛶᲇᛵ(null);
                r9.ᛲᛲᛸᲈ();
            }
            r0.ᲇᛴᲈᲈ();
            r0.ᲈᛵᛷᛶ();
            if (!r0.ᲁᛵᲀᛵ) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("autoInvalidateInsertedNode called on unattached node");
            }
            ᛵᛵᲁᲇ.ᛶᛴᛵᲁ(r0, -1, 1);
        }
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᲇᛴᲈᲈ() {
        super.ᲇᛴᲈᲈ();
        for (ᲁᛱᛵᲁ r0 = this.ᛵᲇᛴᲇ; r0 != null; r0 = r0.ᛷᲈᛸᲀ) {
            r0.ᛳᛶᲇᛵ(this.ᛶᛲᲁᲀ);
            if (!r0.ᲁᛵᲀᛵ) {
                r0.ᲇᛴᲈᲈ();
            }
        }
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᲈᛵᛷᛶ() {
        for (ᲁᛱᛵᲁ r0 = this.ᛵᲇᛴᲇ; r0 != null; r0 = r0.ᛷᲈᛸᲀ) {
            r0.ᲈᛵᛷᛶ();
        }
        super.ᲈᛵᛷᛶ();
    }
}
