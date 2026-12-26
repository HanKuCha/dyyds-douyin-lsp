package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛴᲈᛴ extends ᛳᛱ implements ᛲᲈᲀᲇ, ᛶᲇᛱᛲ, ᛸᛳᛳᛷ {
    public boolean ᛵᛷᛶ;
    public final ᲈᛷᲀᛳ ᛷᲈᛸᲀ;
    public ᛴᲁᛸᛵ ᛸᛳᛶᲁ;
    public boolean ᲀᲈᛳᲁ;
    public Object ᲁᛵᛵᛶ;
    public boolean ᲁᲈᛳᛸ;
    public boolean ᲇᲈᛱᛵ;
    public boolean ᲇᲈᛷᲈ;
    public ᲀᛸᲁᛱ ᲈᛶᛱᛳ;
    public int ᛶᛲᲁᲀ = Integer.MAX_VALUE;
    public int ᲁᛱᲇᛳ = Integer.MAX_VALUE;
    public int ᛲᛴᲁᛷ = 3;
    public long ᲁᛵᲀᛵ = 0;
    public int ᛵᲇᛴᲇ = 3;
    public final ᲀᲇᲇᲇ ᛸᛴᲈᛳ = new ᲀᲇᲇᲇ(this, 1);
    public final ᛵᲈᛴᛳ ᲈᛴᛱᲇ = new ᛵᲈᛴᛳ(new ᲀᛴᲈᛴ[16]);
    public boolean ᛶᛱᛳᛸ = true;
    public final ᛳᛶᛱᲇ ᛳᲈᲁᛲ = new ᛳᛶᛱᲇ(this, 0);
    public boolean ᛲᲀᛳᛶ = true;
    public long ᲇᲀᛴᛸ = ᛴᛸᛶᛶ.ᲈᛵᲇᛶ(0, 0, 15);
    public final ᛳᛶᛱᲇ ᛱᛸᛷᛸ = new ᛳᛶᛱᲇ(this, 2);
    public final ᛳᛶᛱᲇ ᲇᛵᲀᛷ = new ᛳᛶᛱᲇ(this, 1);

    public ᲀᛴᲈᛴ(ᲈᛷᲀᛳ r4) {
        this.ᛷᲈᛸᲀ = r4;
        this.ᲁᛵᛵᛶ = r4.ᲇᲈᛱᛵ.ᛵᲇᛴᲇ;
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final void requestLayout() {
        this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ.ᛶᛵ(false);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:3:0x0006, B:5:0x000d, B:9:0x0016, B:10:0x0018, B:12:0x001c, B:13:0x0021, B:15:0x0030, B:17:0x0034, B:20:0x003a, B:19:0x0038, B:21:0x003d, B:23:0x0047, B:27:0x004f, B:29:0x007b, B:28:0x0064), top: B:34:0x0006 }] */
    public final void ᛲᛲᛱᲀ(long j, ᲀᛸᲁᛱ r11) {
        ᲈᛷᲀᛳ r0 = this.ᛷᲈᛸᲀ;
        ᲀᛷᲈᲁ r1 = r0.ᛶᛴᛵᲁ;
        ᲀᛷᲈᲁ r2 = r0.ᛶᛴᛵᲁ;
        try {
            ᲀᛷᲈᲁ r3 = r1.ᛸᛳᛶᲁ();
            if ((r3 != null ? r3.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ : 0) == 4) {
                r0.ᲇᛲᛲᛳ = false;
            }
            if (r2.ᛴᛸᲁᛷ) {
                ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("place is called on a deactivated node");
            }
            r0.ᛸᛲᛵᲁ = 4;
            this.ᲇᲈᛱᛵ = true;
            this.ᲀᲈᛳᲁ = false;
            if (!ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(j, this.ᲁᛵᲀᛵ)) {
                if (r0.ᲁᛱᲇᛳ || r0.ᛶᛲᲁᲀ) {
                    r0.ᛴᛱᛲᛵ = true;
                }
                ᛸᲀᲇᛲ();
            }
            ᲈᛲᛵᛷ r5 = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r2);
            this.ᲁᛵᲀᛵ = j;
            if (r0.ᛴᛱᛲᛵ) {
                r0.ᲁᲈᲁᛶ(false);
                this.ᛸᛴᲈᛳ.ᲇᛲᛲᛳ = false;
                ᛱᲀᛶᲈ snapshotObserver = r5.getSnapshotObserver();
                ᛳᛶᛱᲇ r10 = this.ᲇᛵᲀᛷ;
                snapshotObserver.getClass();
                snapshotObserver.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r2, ᲀᛷᛱᲁ.ᛶᲈᛸ, r10);
            } else {
                if (this.ᛵᲇᛴᲇ != 3) {
                    ᲁᛶᛵᲀ r4 = r0.ᛶᛴᛵᲁ().ᲈᛷᛵᛱ();
                    r4.ᲇᲀᛵᛴ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(j, r4.ᲀᛵᛵᲁ));
                    ᲇᛴᲈᲈ();
                } else {
                    r0.ᲁᲈᲁᛶ(false);
                    this.ᛸᛴᲈᛳ.ᲇᛲᛲᛳ = false;
                    ᛱᲀᛶᲈ snapshotObserver2 = r5.getSnapshotObserver();
                    ᛳᛶᛱᲇ r12 = this.ᲇᛵᲀᛷ;
                    snapshotObserver2.getClass();
                    snapshotObserver2.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r2, ᲀᛷᛱᲁ.ᛶᲈᛸ, r12);
                }
            }
            this.ᲈᛶᛱᛳ = r11;
            r0.ᛸᛲᛵᲁ = 5;
        } catch (Throwable th) {
            r1.ᲀᛱᛶ(th);
            throw null;
        }
    }

    @Override // yyds.ᛳᛱ, yyds.ᛲᲈᲀᲇ
    public final Object ᛲᛲᛸᲈ() {
        return this.ᲁᛵᛵᛶ;
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final ᛶᲇᛱᛲ ᛳᲈᲁᛲ() {
        ᲈᛷᲀᛳ r0;
        ᲀᛷᲈᲁ r1 = this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ.ᛸᛳᛶᲁ();
        if (r1 == null || (r0 = r1.ᛵᛸᛵᛴ) == null) {
            return null;
        }
        return r0.ᛵᛷᛶ;
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final void ᛵᲇᛴᲇ(ᲁᛷᛸᲇ r4) {
        ᛵᲈᛴᛳ r3 = this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ.ᲈᛴᛱᲇ();
        Object[] objArr = r3.ᛴᛱᛲᛵ;
        int i = r3.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            r4.ᲁᲈᲁᛶ(((ᲀᛷᲈᲁ) objArr[i2]).ᛵᛸᛵᛴ.ᛵᛷᛶ);
        }
    }

    @Override // yyds.ᛳᛱ
    public final void ᛶᛱᛸᛲ(long j, float f, ᲀᛸᲁᛱ r4) {
        ᛲᛲᛱᲀ(j, r4);
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final ᛲᲁᲇᛲ ᛶᛲᲁᲀ() {
        return (ᛲᲁᲇᛲ) this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ.ᛶᲈᛸ.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final ᲇᲇᛳᛳ ᛶᛴᛵᲁ() {
        return this.ᛸᛴᲈᛳ;
    }

    public final boolean ᛶᛵᛵᛷ(long j) {
        ᲈᛷᲀᛳ r0 = this.ᛷᲈᛸᲀ;
        ᲀᛷᲈᲁ r1 = r0.ᛶᛴᛵᲁ;
        ᲀᛷᲈᲁ r2 = r0.ᛶᛴᛵᲁ;
        try {
            if (r1.ᛴᛸᲁᛷ) {
                ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("measure is called on a deactivated node");
            }
            ᲀᛷᲈᲁ r3 = r2.ᛸᛳᛶᲁ();
            r2.ᲀᲈᛳᲁ = r2.ᲀᲈᛳᲁ || (r3 != null && r3.ᲀᲈᛳᲁ);
            if (!r2.ᛵᛸᛵᛴ.ᲇᛸᛵᛶ) {
                ᛴᲁᛸᛵ r4 = this.ᛸᛳᛶᲁ;
                if (r4 == null ? false : ᛴᲁᛸᛵ.ᛶᛴᛵᲁ(r4.ᛶᛴᛵᲁ, j)) {
                    ᲈᛲᛵᛷ r13 = r2.ᲁᛵᲀᛵ;
                    if (r13 != null) {
                        r13.ᲀᛵᛵᲁ(r2, true);
                    }
                    r2.ᛶᛷᛷᛶ();
                    return false;
                }
            }
            this.ᛸᛳᛶᲁ = new ᛴᲁᛸᛵ(j);
            ᛳᛱᲈᛳ(j);
            this.ᛸᛴᲈᛳ.ᲈᛵᲇᛶ = false;
            ᛵᲈᛴᛳ r5 = r2.ᲈᛴᛱᲇ();
            Object[] objArr = r5.ᛴᛱᛲᛵ;
            int i = r5.ᲁᲈᲁᛶ;
            for (int i2 = 0; i2 < i; i2++) {
                ((ᲀᛷᲈᲁ) objArr[i2]).ᛵᛸᛵᛴ.ᛵᛷᛶ.ᛸᛴᲈᛳ.getClass();
            }
            long j2 = this.ᛵᛷᛶ ? this.ᲁᲈᲁᛶ : -9223372034707292160L;
            this.ᛵᛷᛶ = true;
            ᲁᛶᛵᲀ r6 = r0.ᛶᛴᛵᲁ().ᲈᛷᛵᛱ();
            if (r6 == null) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Lookahead result from lookaheadRemeasure cannot be null");
            }
            r0.ᲇᛲᛲᛳ(j);
            ᛸᛲᲁᲀ((((long) r6.ᛴᛱᛲᛵ) << 32) | (((long) r6.ᛲᛲᛸᲈ) & 4294967295L));
            return (((int) (j2 >> 32)) == r6.ᛴᛱᛲᛵ && ((int) (j2 & 4294967295L)) == r6.ᛲᛲᛸᲈ) ? false : true;
        } catch (Throwable th) {
            r1.ᲀᛱᛶ(th);
            throw null;
        }
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final int ᛶᲈᛸ() {
        return this.ᲁᛱᲇᛳ;
    }

    public final void ᛷᲇᛲᛷ(boolean z) {
        if (z) {
            if (ᲇᛳᛸᛱ()) {
                return;
            }
        } else if (!ᲇᛳᛸᛱ()) {
            return;
        }
        this.ᛵᲇᛴᲇ = 3;
        ᛵᲈᛴᛳ r3 = this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ.ᲈᛴᛱᲇ();
        Object[] objArr = r3.ᛴᛱᛲᛵ;
        int i = r3.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ((ᲀᛷᲈᲁ) objArr[i2]).ᛵᛸᛵᛴ.ᛵᛷᛶ.ᛷᲇᛲᛷ(true);
        }
    }

    @Override // yyds.ᛸᛳᛳᛷ
    public final void ᛷᲈᛸᲀ() {
        ᲈᛷᲀᛳ r2 = this.ᛷᲈᛸᲀ;
        if (Boolean.FALSE.equals(r2.ᛶᛴᛵᲁ().ᲈᛷᛵᛱ() != null ? Boolean.FALSE : null)) {
            return;
        }
        r2.ᛶᛴᛵᲁ().ᲈᛷᛵᛱ();
    }

    public final void ᛸᛲᛱᲀ() {
        int i = this.ᛵᲇᛴᲇ;
        ᲈᛷᲀᛳ r1 = this.ᛷᲈᛸᲀ;
        boolean z = r1.ᲇᛲᛲᛳ;
        ᲀᛷᲈᲁ r3 = r1.ᛶᛴᛵᲁ;
        if (z) {
            this.ᛵᲇᛴᲇ = 2;
        } else {
            this.ᛵᲇᛴᲇ = 1;
        }
        if (i != 1 && r1.ᲇᛸᛵᛶ) {
            ᲀᛷᲈᲁ.ᛴᛸᲁᛷ(r3, true, 6);
        }
        ᛵᲈᛴᛳ r6 = r3.ᲈᛴᛱᲇ();
        Object[] objArr = r6.ᛴᛱᛲᛵ;
        int i2 = r6.ᲁᲈᲁᛶ;
        for (int i3 = 0; i3 < i2; i3++) {
            ᲀᛷᲈᲁ r2 = (ᲀᛷᲈᲁ) objArr[i3];
            ᲀᛴᲈᛴ r4 = r2.ᛵᛸᛵᛴ.ᛵᛷᛶ;
            if (r4 == null) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                return;
            }
            if (r4.ᲁᛱᲇᛳ != Integer.MAX_VALUE) {
                r4.ᛸᛲᛱᲀ();
                ᲀᛷᲈᲁ.ᛸᛲᲁᲀ(r2);
            }
        }
    }

    public final void ᛸᲀᲇᛲ() {
        ᲈᛷᲀᛳ r6 = this.ᛷᲈᛸᲀ;
        if (r6.ᛲᛴᲁᛷ > 0) {
            ᛵᲈᛴᛳ r7 = r6.ᛶᛴᛵᲁ.ᲈᛴᛱᲇ();
            Object[] objArr = r7.ᛴᛱᛲᛵ;
            int i = r7.ᲁᲈᲁᛶ;
            for (int i2 = 0; i2 < i; i2++) {
                ᲀᛷᲈᲁ r3 = (ᲀᛷᲈᲁ) objArr[i2];
                ᲈᛷᲀᛳ r4 = r3.ᛵᛸᛵᛴ;
                if ((r4.ᛶᛲᲁᲀ || r4.ᲁᛱᲇᛳ) && !r4.ᛴᛱᛲᛵ) {
                    r3.ᛶᛵ(false);
                }
                ᲀᛴᲈᛴ r5 = r4.ᛵᛷᛶ;
                if (r5 != null) {
                    r5.ᛸᲀᲇᛲ();
                }
            }
        }
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final void ᲁᛱᲀᲈ() {
        ᲀᛷᲈᲁ.ᛴᛸᲁᛷ(this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ, false, 7);
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final void ᲁᛵᛵᛶ() {
        this.ᲇᲈᛷᲈ = true;
        ᲀᲇᲇᲇ r1 = this.ᛸᛴᲈᛳ;
        r1.ᲁᲈᛳᛸ();
        ᲈᛷᲀᛳ r2 = this.ᛷᲈᛸᲀ;
        boolean z = r2.ᛴᛱᛲᛵ;
        ᲀᛷᲈᲁ r4 = r2.ᛶᛴᛵᲁ;
        if (z) {
            ᛵᲈᛴᛳ r3 = r4.ᲈᛴᛱᲇ();
            Object[] objArr = r3.ᛴᛱᛲᛵ;
            int i = r3.ᲁᲈᲁᛶ;
            for (int i2 = 0; i2 < i; i2++) {
                ᲀᛷᲈᲁ r8 = (ᲀᛷᲈᲁ) objArr[i2];
                if (r8.ᛵᛸᛵᛴ.ᲇᛸᛵᛶ && r8.ᛵᛷᛶ() == 1) {
                    ᲀᛴᲈᛴ r9 = r8.ᛵᛸᛵᛴ.ᛵᛷᛶ;
                    if (r9.ᛶᛵᛵᛷ((r9 != null ? r9.ᛸᛳᛶᲁ : null).ᛶᛴᛵᲁ)) {
                        ᲀᛷᲈᲁ.ᛴᛸᲁᛷ(r4, false, 7);
                    }
                }
            }
        }
        ᛷᛳᛱ r0 = ᛶᛲᲁᲀ().ᛳᛱᲈᛳ;
        if (r2.ᛲᛲᛸᲈ || (!r0.ᛲᛴᲁᛷ && r2.ᛴᛱᛲᛵ)) {
            r2.ᛴᛱᛲᛵ = false;
            int i3 = r2.ᛸᛲᛵᲁ;
            r2.ᛸᛲᛵᲁ = 4;
            r2.ᛸᛳᛱᛷ(false);
            ᛱᲀᛶᲈ snapshotObserver = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r4).getSnapshotObserver();
            snapshotObserver.getClass();
            snapshotObserver.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r4, ᲀᛷᛱᲁ.ᛵᛸᛵᛴ, this.ᛳᲈᲁᛲ);
            r2.ᛸᛲᛵᲁ = i3;
            if (r2.ᛶᛲᲁᲀ && r0.ᛲᛴᲁᛷ) {
                requestLayout();
            }
            r2.ᛲᛲᛸᲈ = false;
        }
        if (r1.ᛶᛴᛵᲁ && r1.ᛴᛱᛲᛵ()) {
            r1.ᛷᲈᛸᲀ();
        }
        this.ᲇᲈᛷᲈ = false;
    }

    public final boolean ᲇᛳᛸᛱ() {
        ᲈᛷᲀᛳ r1 = this.ᛷᲈᛸᲀ;
        return ᛷᛵᛷᛳ.ᛵᛷᛶ(r1.ᛶᛴᛵᲁ) || r1.ᲇᛲᛲᛳ;
    }

    public final void ᲇᛴᲈᲈ() {
        int i;
        this.ᲀᲈᛳᲁ = true;
        ᲈᛷᲀᛳ r1 = this.ᛷᲈᛸᲀ;
        ᲀᛷᲈᲁ r2 = r1.ᛶᛴᛵᲁ.ᛸᛳᛶᲁ();
        int i2 = this.ᛵᲇᛴᲇ;
        if ((i2 != 1 && !r1.ᲇᛲᛲᛳ) || (i2 != 2 && r1.ᲇᛲᛲᛳ)) {
            ᛸᛲᛱᲀ();
            if (this.ᲁᲈᛳᛸ && r2 != null) {
                r2.ᛶᛵ(false);
            }
        }
        if (r2 != null) {
            ᲈᛷᲀᛳ r3 = r2.ᛵᛸᛵᛴ;
            if (!this.ᲁᲈᛳᛸ && ((i = r3.ᛸᛲᛵᲁ) == 3 || i == 4)) {
                if (this.ᲁᛱᲇᛳ != Integer.MAX_VALUE) {
                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Place was called on a node which was placed already");
                }
                int i3 = r3.ᲁᲈᲁᛶ;
                this.ᲁᛱᲇᛳ = i3;
                r3.ᲁᲈᲁᛶ = i3 + 1;
            }
        } else {
            this.ᲁᛱᲇᛳ = 0;
        }
        ᲁᛵᛵᛶ();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // yyds.ᛲᲈᲀᲇ
    public final ᛳᛱ ᲇᛸᛵᛶ(long j) {
        ᲈᛷᲀᛳ r0 = this.ᛷᲈᛸᲀ;
        ᲀᛷᲈᲁ r1 = r0.ᛶᛴᛵᲁ;
        ᲀᛷᲈᲁ r2 = r0.ᛶᛴᛵᲁ;
        ᲀᛷᲈᲁ r3 = r1.ᛸᛳᛶᲁ();
        int i = 2;
        if ((r3 != null ? r3.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ : 0) == 2) {
            r0.ᲈᛵᲇᛶ = false;
        } else {
            ᲀᛷᲈᲁ r4 = r2.ᛸᛳᛶᲁ();
            if ((r4 != null ? r4.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ : 0) == 4) {
                r0.ᲈᛵᲇᛶ = false;
            }
        }
        ᲀᛷᲈᲁ r5 = r2.ᛸᛳᛶᲁ();
        if (r5 != null) {
            ᲈᛷᲀᛳ r6 = r5.ᛵᛸᛵᛴ;
            if (this.ᛲᛴᲁᛷ != 3 && !r2.ᲀᲈᛳᲁ) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r6.ᛸᛲᛵᲁ);
            if (i2 == 0 || i2 == 1) {
                i = 1;
            } else if (i2 != 2 && i2 != 3) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(ᲁᛴᛸᛱ.ᛲᲀᛳᛶ(r6.ᛸᛲᛵᲁ)));
                return null;
            }
            this.ᛲᛴᲁᛷ = i;
        } else {
            this.ᛲᛴᲁᛷ = 3;
        }
        if (r2.ᛳᲁᲇ == 3) {
            r2.ᲇᛸᛵᛶ();
        }
        ᛶᛵᛵᛷ(j);
        return this;
    }
}
