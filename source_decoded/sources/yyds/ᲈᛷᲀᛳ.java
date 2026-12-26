package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛷᲀᛳ {
    public boolean ᛲᛲᛸᲈ;
    public int ᛲᛴᲁᛷ;
    public boolean ᛴᛱᛲᛵ;
    public ᲀᛴᲈᛴ ᛵᛷᛶ;
    public boolean ᛶᛲᲁᲀ;
    public final ᲀᛷᲈᲁ ᛶᛴᛵᲁ;
    public boolean ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public boolean ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public boolean ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public boolean ᲈᛵᲇᛶ;
    public int ᛸᛲᛵᲁ = 5;
    public final ᲈᲈᛱᛵ ᲇᲈᛱᛵ = new ᲈᲈᛱᛵ(this);

    public ᲈᛷᲀᛳ(ᲀᛷᲈᲁ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final void ᛲᛲᛸᲈ(boolean z) {
        if (this.ᲀᛵᛵᲁ != z) {
            this.ᲀᛵᛵᲁ = z;
            boolean z2 = this.ᛷᲈᛸᲀ;
            if (z) {
                if (z2) {
                    return;
                }
                ᛸᛲᛵᲁ(this.ᲁᲈᛳᛸ + 1);
            } else {
                if (z2) {
                    return;
                }
                ᛸᛲᛵᲁ(this.ᲁᲈᛳᛸ - 1);
            }
        }
    }

    public final void ᛴᛱᛲᛵ(boolean z) {
        if (this.ᛷᲈᛸᲀ != z) {
            this.ᛷᲈᛸᲀ = z;
            boolean z2 = this.ᲀᛵᛵᲁ;
            if (z) {
                if (z2) {
                    return;
                }
                ᛸᛲᛵᲁ(this.ᲁᲈᛳᛸ + 1);
            } else {
                if (z2) {
                    return;
                }
                ᛸᛲᛵᲁ(this.ᲁᲈᛳᛸ - 1);
            }
        }
    }

    public final ᛴᛶᛴᲀ ᛶᛴᛵᲁ() {
        return (ᛴᛶᛴᲀ) this.ᛶᛴᛵᲁ.ᛶᲈᛸ.ᛸᛳᛱᛷ;
    }

    public final void ᛸᛲᛵᲁ(int i) {
        int i2 = this.ᲁᲈᛳᛸ;
        this.ᲁᲈᛳᛸ = i;
        if ((i2 == 0) != (i == 0)) {
            ᲀᛷᲈᲁ r3 = this.ᛶᛴᛵᲁ.ᛸᛳᛶᲁ();
            ᲈᛷᲀᛳ r4 = r3 != null ? r3.ᛵᛸᛵᛴ : null;
            if (r4 != null) {
                int i3 = r4.ᲁᲈᛳᛸ;
                if (i == 0) {
                    r4.ᛸᛲᛵᲁ(i3 - 1);
                } else {
                    r4.ᛸᛲᛵᲁ(i3 + 1);
                }
            }
        }
    }

    public final void ᛸᛳᛱᛷ(boolean z) {
        if (this.ᛶᛲᲁᲀ != z) {
            this.ᛶᛲᲁᲀ = z;
            boolean z2 = this.ᲁᛱᲇᛳ;
            if (z) {
                if (z2) {
                    return;
                }
                ᲇᛸᛵᛶ(this.ᛲᛴᲁᛷ + 1);
            } else {
                if (z2) {
                    return;
                }
                ᲇᛸᛵᛶ(this.ᛲᛴᲁᛷ - 1);
            }
        }
    }

    public final void ᲀᛵᛵᲁ() {
        ᲈᲈᛱᛵ r0 = this.ᲇᲈᛱᛵ;
        ᲈᛷᲀᛳ r1 = r0.ᛷᲈᛸᲀ;
        Object obj = r0.ᛵᲇᛴᲇ;
        ᲀᛷᲈᲁ r4 = this.ᛶᛴᛵᲁ;
        if ((obj != null || r1.ᛶᛴᛵᲁ().ᛲᛲᛸᲈ() != null) && r0.ᲈᛶᛱᛳ) {
            r0.ᲈᛶᛱᛳ = false;
            r0.ᛵᲇᛴᲇ = r1.ᛶᛴᛵᲁ().ᛲᛲᛸᲈ();
            ᲀᛷᲈᲁ r2 = r4.ᛸᛳᛶᲁ();
            if (r2 != null) {
                ᲀᛷᲈᲁ.ᛶᛱᛸᛲ(r2, false, 7);
            }
        }
        ᲀᛴᲈᛴ r6 = this.ᛵᛷᛶ;
        if (r6 != null) {
            ᲈᛷᲀᛳ r3 = r6.ᛷᲈᛸᲀ;
            if (!(r6.ᲁᛵᛵᛶ == null && r3.ᛶᛴᛵᲁ().ᲈᛷᛵᛱ().ᲁᛵᲀᛵ.ᛲᛲᛸᲈ() == null) && r6.ᛲᲀᛳᛶ) {
                r6.ᛲᲀᛳᛶ = false;
                r6.ᲁᛵᛵᛶ = r3.ᛶᛴᛵᲁ().ᲈᛷᛵᛱ().ᲁᛵᲀᛵ.ᛲᛲᛸᲈ();
                if (ᛷᛵᛷᛳ.ᛵᛷᛶ(r4)) {
                    ᲀᛷᲈᲁ r7 = r4.ᛸᛳᛶᲁ();
                    if (r7 != null) {
                        ᲀᛷᲈᲁ.ᛶᛱᛸᛲ(r7, false, 7);
                        return;
                    }
                    return;
                }
                ᲀᛷᲈᲁ r8 = r4.ᛸᛳᛶᲁ();
                if (r8 != null) {
                    ᲀᛷᲈᲁ.ᛴᛸᲁᛷ(r8, false, 7);
                }
            }
        }
    }

    public final void ᲁᲈᲁᛶ(boolean z) {
        if (this.ᲁᛱᲇᛳ != z) {
            this.ᲁᛱᲇᛳ = z;
            boolean z2 = this.ᛶᛲᲁᲀ;
            if (z) {
                if (z2) {
                    return;
                }
                ᲇᛸᛵᛶ(this.ᛲᛴᲁᛷ + 1);
            } else {
                if (z2) {
                    return;
                }
                ᲇᛸᛵᛶ(this.ᛲᛴᲁᛷ - 1);
            }
        }
    }

    public final void ᲇᛲᛲᛳ(long j) {
        ᲀᛴᲈᛴ r3 = this.ᛵᛷᛶ;
        if (r3 != null) {
            ᲈᛷᲀᛳ r0 = r3.ᛷᲈᛸᲀ;
            r0.ᛸᛲᛵᲁ = 2;
            ᲀᛷᲈᲁ r1 = r0.ᛶᛴᛵᲁ;
            r0.ᲇᛸᛵᛶ = false;
            r3.ᲇᲀᛴᛸ = j;
            ᛱᲀᛶᲈ snapshotObserver = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r1).getSnapshotObserver();
            ᛳᛶᛱᲇ r4 = r3.ᛱᛸᛷᛸ;
            snapshotObserver.getClass();
            snapshotObserver.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r1, ᲀᛷᛱᲁ.ᲁᛱᲀᲈ, r4);
            r0.ᛴᛱᛲᛵ = true;
            r0.ᛲᛲᛸᲈ = true;
            boolean z = ᛷᛵᛷᛳ.ᛵᛷᛶ(r1);
            ᲈᲈᛱᛵ r5 = r0.ᲇᲈᛱᛵ;
            if (z) {
                r5.ᲇᲈᛷᲈ = true;
                r5.ᛳᲈᲁᛲ = true;
            } else {
                r5.ᛶᛱᛳᛸ = true;
            }
            r0.ᛸᛲᛵᲁ = 5;
        }
    }

    public final void ᲇᛸᛵᛶ(int i) {
        int i2 = this.ᛲᛴᲁᛷ;
        this.ᛲᛴᲁᛷ = i;
        if ((i2 == 0) != (i == 0)) {
            ᲀᛷᲈᲁ r3 = this.ᛶᛴᛵᲁ.ᛸᛳᛶᲁ();
            ᲈᛷᲀᛳ r4 = r3 != null ? r3.ᛵᛸᛵᛴ : null;
            if (r4 != null) {
                int i3 = r4.ᛲᛴᲁᛷ;
                if (i == 0) {
                    r4.ᲇᛸᛵᛶ(i3 - 1);
                } else {
                    r4.ᲇᛸᛵᛶ(i3 + 1);
                }
            }
        }
    }

    public final void ᲈᛵᲇᛶ() {
        int i = this.ᛶᛴᛵᲁ.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ;
        if (i == 3 || i == 4) {
            if (this.ᲇᲈᛱᛵ.ᛱᛸᛷᛸ) {
                ᛲᛲᛸᲈ(true);
            } else {
                ᛴᛱᛲᛵ(true);
            }
        }
        if (i == 4) {
            ᲀᛴᲈᛴ r0 = this.ᛵᛷᛶ;
            if (r0 == null || !r0.ᲇᲈᛷᲈ) {
                ᲁᲈᲁᛶ(true);
            } else {
                ᛸᛳᛱᛷ(true);
            }
        }
    }
}
