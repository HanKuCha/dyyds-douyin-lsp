package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᛱᛵ extends ᛳᛱ implements ᛲᲈᲀᲇ, ᛶᲇᛱᛲ, ᛸᛳᛳᛷ {
    public boolean ᛱᛸᛷᛸ;
    public boolean ᛲᛴᲁᛷ;
    public final ᲀᲇᲇᲇ ᛲᲀᛳᛶ;
    public boolean ᛳᲈᲁᛲ;
    public float ᛵᛸᛵᛴ;
    public Object ᛵᲇᛴᲇ;
    public boolean ᛶᛱᛳᛸ;
    public float ᛶᛲᲈᲈ;
    public final ᲀᛳᛴᛱ ᛶᲈᛸ;
    public ᲀᛸᲁᛱ ᛷᲀᛴᛱ;
    public final ᲈᛷᲀᛳ ᛷᲈᛸᲀ;
    public ᲀᛸᲁᛱ ᛸᛳᛶᲁ;
    public boolean ᛸᛴᲈᛳ;
    public boolean ᲁᛱᲀᲈ;
    public boolean ᲁᛳᛵᲀ;
    public float ᲁᛵᲀᛵ;
    public boolean ᲁᲈᛳᛸ;
    public boolean ᲇᲈᛱᛵ;
    public boolean ᲇᲈᛷᲈ;
    public boolean ᲈᛴᛱᲇ;
    public int ᛶᛲᲁᲀ = Integer.MAX_VALUE;
    public int ᲁᛱᲇᛳ = Integer.MAX_VALUE;
    public int ᛶᛵ = 3;
    public long ᛵᛷᛶ = 0;
    public boolean ᲈᛶᛱᛳ = true;
    public final ᛵᲈᛴᛳ ᲁᛵᛵᛶ = new ᛵᲈᛴᛳ(new ᲈᲈᛱᛵ[16]);
    public boolean ᲇᲀᛴᛸ = true;
    public long ᲇᛵᲀᛷ = ᛴᛸᛶᛶ.ᲈᛵᲇᛶ(0, 0, 15);
    public final ᲀᛳᛴᛱ ᲀᲈᛳᲁ = new ᲀᛳᛴᛱ(this, 1);
    public long ᛵᛱᛲᛴ = 0;
    public final ᲀᛳᛴᛱ ᲇᛱᲈᛵ = new ᲀᛳᛴᛱ(this, 2);

    public ᲈᲈᛱᛵ(ᲈᛷᲀᛳ r7) {
        this.ᛷᲈᛸᲀ = r7;
        byte b = 0;
        this.ᛲᲀᛳᛶ = new ᲀᲇᲇᲇ(this, b);
        this.ᛶᲈᛸ = new ᲀᛳᛴᛱ(this, b);
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final void requestLayout() {
        this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ.ᛳᲁᲇ(false);
    }

    public final boolean ᛲᛲᛱᲀ(long j) {
        ᲈᛷᲀᛳ r0 = this.ᛷᲈᛸᲀ;
        ᲀᛷᲈᲁ r1 = r0.ᛶᛴᛵᲁ;
        ᲀᛷᲈᲁ r2 = r0.ᛶᛴᛵᲁ;
        try {
            if (r1.ᛴᛸᲁᛷ) {
                ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("measure is called on a deactivated node");
            }
            ᲈᛲᛵᛷ r3 = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r2);
            ᲀᛷᲈᲁ r4 = r2.ᛸᛳᛶᲁ();
            boolean z = true;
            r2.ᲀᲈᛳᲁ = r2.ᲀᲈᛳᲁ || (r4 != null && r4.ᲀᲈᛳᲁ);
            if (!r2.ᛲᛴᲁᛷ() && ᛴᲁᛸᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, j)) {
                r3.ᲀᛵᛵᲁ(r2, false);
                r2.ᛶᛷᛷᛶ();
                return false;
            }
            this.ᛲᲀᛳᛶ.ᲈᛵᲇᛶ = false;
            ᛵᲈᛴᛳ r5 = r2.ᲈᛴᛱᲇ();
            Object[] objArr = r5.ᛴᛱᛲᛵ;
            int i = r5.ᲁᲈᲁᛶ;
            for (int i2 = 0; i2 < i; i2++) {
                ((ᲀᛷᲈᲁ) objArr[i2]).ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛲᲀᛳᛶ.getClass();
            }
            this.ᛲᛴᲁᛷ = true;
            long j2 = r0.ᛶᛴᛵᲁ().ᲁᲈᲁᛶ;
            ᛳᛱᲈᛳ(j);
            if (r0.ᛸᛲᛵᲁ != 5) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("layout state is not idle before measure starts");
            }
            this.ᲇᛵᲀᛷ = j;
            r0.ᛸᛲᛵᲁ = 1;
            this.ᛶᛱᛳᛸ = false;
            ᛱᲀᛶᲈ snapshotObserver = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r2).getSnapshotObserver();
            ᲀᛳᛴᛱ r11 = this.ᲀᲈᛳᲁ;
            snapshotObserver.getClass();
            snapshotObserver.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r2, ᲀᛷᛱᲁ.ᛷᲀᛴᛱ, r11);
            if (r0.ᛸᛲᛵᲁ == 1) {
                this.ᲇᲈᛷᲈ = true;
                this.ᛳᲈᲁᛲ = true;
                r0.ᛸᛲᛵᲁ = 5;
            }
            if (ᛸᲇᛵᛶ.ᛶᛴᛵᲁ(r0.ᛶᛴᛵᲁ().ᲁᲈᲁᛶ, j2) && r0.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ == this.ᛴᛱᛲᛵ && r0.ᛶᛴᛵᲁ().ᛲᛲᛸᲈ == this.ᛲᛲᛸᲈ) {
                z = false;
            }
            ᛸᛲᲁᲀ((((long) r0.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ) << 32) | (((long) r0.ᛶᛴᛵᲁ().ᛲᛲᛸᲈ) & 4294967295L));
            return z;
        } catch (Throwable th) {
            r1.ᲀᛱᛶ(th);
            throw null;
        }
    }

    @Override // yyds.ᛳᛱ, yyds.ᛲᲈᲀᲇ
    public final Object ᛲᛲᛸᲈ() {
        return this.ᛵᲇᛴᲇ;
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final ᛶᲇᛱᛲ ᛳᲈᲁᛲ() {
        ᲈᛷᲀᛳ r0;
        ᲀᛷᲈᲁ r1 = this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ.ᛸᛳᛶᲁ();
        if (r1 == null || (r0 = r1.ᛵᛸᛵᛴ) == null) {
            return null;
        }
        return r0.ᲇᲈᛱᛵ;
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final void ᛵᲇᛴᲇ(ᲁᛷᛸᲇ r4) {
        ᛵᲈᛴᛳ r3 = this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ.ᲈᛴᛱᲇ();
        Object[] objArr = r3.ᛴᛱᛲᛵ;
        int i = r3.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            r4.ᲁᲈᲁᛶ(((ᲀᛷᲈᲁ) objArr[i2]).ᛵᛸᛵᛴ.ᲇᲈᛱᛵ);
        }
    }

    @Override // yyds.ᛳᛱ
    public final void ᛶᛱᛸᛲ(long j, float f, ᲀᛸᲁᛱ r11) {
        ᲈᛷᲀᛳ r0 = this.ᛷᲈᛸᲀ;
        ᲀᛷᲈᲁ r1 = r0.ᛶᛴᛵᲁ;
        try {
            this.ᲈᛴᛱᲇ = true;
            if ((!ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(j, this.ᛵᛷᛶ) || r11 != this.ᛸᛳᛶᲁ || this.ᲁᛳᛵᲀ) && (r0.ᛷᲈᛸᲀ || r0.ᲀᛵᛵᲁ || this.ᲁᛳᛵᲀ)) {
                this.ᲇᲈᛷᲈ = true;
                this.ᲁᛳᛵᲀ = false;
            }
            ᲀᛴᲈᛴ r3 = r0.ᛵᛷᛶ;
            if (r3 != null) {
                ᲈᛷᲀᛳ r5 = r3.ᛷᲈᛸᲀ;
                if (r3.ᛵᲇᛴᲇ == 3 && !ᛷᛵᛷᛳ.ᛵᛷᛶ(r5.ᛶᛴᛵᲁ)) {
                    r5.ᲇᛲᛲᛳ = true;
                }
            }
            ᲀᛴᲈᛴ r4 = r0.ᛵᛷᛶ;
            if (r4 != null && r4.ᲇᛳᛸᛱ()) {
                ᛴᛶᛴᲀ r2 = r0.ᛶᛴᛵᲁ().ᛵᲇᛴᲇ;
                ᛵᲈᛸᛶ placementScope = r2 != null ? r2.ᲇᲈᛱᛵ : ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r1).getPlacementScope();
                ᲀᛴᲈᛴ r6 = r0.ᛵᛷᛶ;
                ᲀᛷᲈᲁ r7 = r1.ᛸᛳᛶᲁ();
                if (r7 != null) {
                    r7.ᛵᛸᛵᛴ.ᲁᲈᲁᛶ = 0;
                }
                r6.ᲁᛱᲇᛳ = Integer.MAX_VALUE;
                ᛵᲈᛸᛶ.ᛲᛲᛸᲈ(placementScope, r6, (int) (j >> 32), (int) (4294967295L & j));
            }
            ᲀᛴᲈᛴ r8 = r0.ᛵᛷᛶ;
            if (r8 != null && !r8.ᲇᲈᛱᛵ) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Error: Placement happened before lookahead.");
            }
            ᲇᛴᲈᲈ(j, f, r11);
        } catch (Throwable th) {
            r1.ᲀᛱᛶ(th);
            throw null;
        }
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final ᛲᲁᲇᛲ ᛶᛲᲁᲀ() {
        return (ᛲᲁᲇᛲ) this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ.ᛶᲈᛸ.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final ᲇᲇᛳᛳ ᛶᛴᛵᲁ() {
        return this.ᛲᲀᛳᛶ;
    }

    @Override // yyds.ᛳᛱ
    public final int ᛶᛵ() {
        return this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ().ᛶᛵ();
    }

    public final void ᛶᛵᛵᛷ() {
        ᲈᛷᲀᛳ r3 = this.ᛷᲈᛸᲀ;
        ᲀᛷᲈᲁ r0 = r3.ᛶᛴᛵᲁ;
        ᲀᛷᲈᲁ r1 = r3.ᛶᛴᛵᲁ;
        if (!r0.ᲀᲈᛳᲁ() || r3.ᲁᲈᛳᛸ <= 0) {
            return;
        }
        ᲈᛷᲀᛳ r4 = r1.ᛵᛸᛵᛴ;
        if ((r4.ᲀᛵᛵᲁ || r4.ᛷᲈᛸᲀ) && !r4.ᲇᲈᛱᛵ.ᲇᲈᛷᲈ) {
            r1.ᛳᲁᲇ(false);
        }
        ᛵᲈᛴᛳ r5 = r1.ᲈᛴᛱᲇ();
        Object[] objArr = r5.ᛴᛱᛲᛵ;
        int i = r5.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ((ᲀᛷᲈᲁ) objArr[i2]).ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛶᛵᛵᛷ();
        }
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final int ᛶᲈᛸ() {
        return this.ᲁᛱᲇᛳ;
    }

    public final void ᛷᲇᛲᛷ() {
        boolean z = this.ᛸᛴᲈᛳ;
        this.ᛸᛴᲈᛳ = true;
        ᲈᛷᲀᛳ r5 = this.ᛷᲈᛸᲀ;
        ᲀᛷᲈᲁ r2 = r5.ᛶᛴᛵᲁ;
        ᛶᛸᲁᛳ r3 = r2.ᛶᲈᛸ;
        if (!z) {
            ((ᛲᲁᲇᛲ) r3.ᲁᲈᲁᛶ).ᲇᲇᛸᲁ();
            ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r2).getRectManager().ᛴᛱᛲᛵ(r5.ᛶᛴᛵᲁ);
            if (r2.ᛲᛴᲁᛷ()) {
                ᲀᛷᲈᲁ.ᛶᛱᛸᛲ(r2, true, 6);
            } else if (r2.ᛵᛸᛵᛴ.ᲇᛸᛵᛶ) {
                ᲀᛷᲈᲁ.ᛴᛸᲁᛷ(r2, true, 6);
            }
        }
        ᛴᛶᛴᲀ r0 = ((ᛲᲁᲇᛲ) r3.ᲁᲈᲁᛶ).ᲈᛶᛱᛳ;
        for (ᛴᛶᛴᲀ r6 = (ᛴᛶᛴᲀ) r3.ᛸᛳᛱᛷ; !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r6, r0) && r6 != null; r6 = r6.ᲈᛶᛱᛳ) {
            if (r6.ᛶᛵ) {
                r6.ᛶᛴᛵᛷ();
            }
        }
        ᛵᲈᛴᛳ r7 = r2.ᲈᛴᛱᲇ();
        Object[] objArr = r7.ᛴᛱᛲᛵ;
        int i = r7.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ᲀᛷᲈᲁ r4 = (ᲀᛷᲈᲁ) objArr[i2];
            if (r4.ᲁᛵᲀᛵ() != Integer.MAX_VALUE) {
                r4.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛷᲇᛲᛷ();
                ᲀᛷᲈᲁ.ᛸᛲᲁᲀ(r4);
            }
        }
    }

    @Override // yyds.ᛸᛳᛳᛷ
    public final void ᛷᲈᛸᲀ() {
        this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ().getClass();
    }

    public final void ᛸᛲᛱᲀ() {
        if (this.ᛸᛴᲈᛳ) {
            this.ᛸᛴᲈᛳ = false;
            ᲈᛷᲀᛳ r4 = this.ᛷᲈᛸᲀ;
            ᲀᛷᲈᲁ r1 = r4.ᛶᛴᛵᲁ;
            ᲀᛷᲈᲁ r5 = r4.ᛶᛴᛵᲁ;
            ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r1).getRectManager().ᛲᛲᛸᲈ(r5);
            ᛶᛸᲁᛳ r2 = r5.ᛶᲈᛸ;
            ᛴᛶᛴᲀ r3 = ((ᛲᲁᲇᛲ) r2.ᲁᲈᲁᛶ).ᲈᛶᛱᛳ;
            for (ᛴᛶᛴᲀ r6 = (ᛴᛶᛴᲀ) r2.ᛸᛳᛱᛷ; !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r6, r3) && r6 != null; r6 = r6.ᲈᛶᛱᛳ) {
                r6.ᲈᛳᛴᲁ();
                r6.ᲈᲇᛳᛴ();
            }
            ᛵᲈᛴᛳ r7 = r5.ᲈᛴᛱᲇ();
            Object[] objArr = r7.ᛴᛱᛲᛵ;
            int i = r7.ᲁᲈᲁᛶ;
            for (int i2 = 0; i2 < i; i2++) {
                ((ᲀᛷᲈᲁ) objArr[i2]).ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛸᛲᛱᲀ();
            }
        }
    }

    public final void ᛸᲀᲇᛲ() {
        this.ᲁᛱᲀᲈ = true;
        ᲈᛷᲀᛳ r1 = this.ᛷᲈᛸᲀ;
        ᲀᛷᲈᲁ r2 = r1.ᛶᛴᛵᲁ.ᛸᛳᛶᲁ();
        float f = ᛶᛲᲁᲀ().ᲇᛵᲀᛷ;
        ᲀᛷᲈᲁ r3 = r1.ᛶᛴᛵᲁ;
        ᛶᛸᲁᛳ r4 = r3.ᛶᲈᛸ;
        ᛴᛶᛴᲀ r5 = (ᛴᛶᛴᲀ) r4.ᛸᛳᛱᛷ;
        ᛲᲁᲇᛲ r6 = (ᛲᲁᲇᛲ) r4.ᲁᲈᲁᛶ;
        while (r5 != r6) {
            ᛵᛶᲇ r7 = (ᛵᛶᲇ) r5;
            f += r7.ᲇᛵᲀᛷ;
            r5 = r7.ᲈᛶᛱᛳ;
        }
        if (f != this.ᛵᛸᛵᛴ) {
            this.ᛵᛸᛵᛴ = f;
            if (r2 != null) {
                r2.ᛵᛱᛲᛴ();
                r2.ᛳᲈᲁᛲ();
            }
        }
        if (!ᛶᛲᲁᲀ().ᛲᛴᲁᛷ) {
            boolean z = this.ᛸᛴᲈᛳ;
            if (!z || this.ᛲᲀᛳᛶ.ᲇᛸᛵᛶ()) {
                ᛷᲇᛲᛷ();
            }
            if (z) {
                ((ᛲᲁᲇᛲ) r3.ᛶᲈᛸ.ᲁᲈᲁᛶ).ᲇᲇᛸᲁ();
            } else {
                if (r2 != null) {
                    r2.ᛳᲈᲁᛲ();
                }
                if (this.ᲁᲈᛳᛸ && r2 != null) {
                    r2.ᛳᲁᲇ(false);
                }
            }
        }
        if (r2 != null) {
            ᲈᛷᲀᛳ r8 = r2.ᛵᛸᛵᛴ;
            if (!this.ᲁᲈᛳᛸ && r8.ᛸᛲᛵᲁ == 3) {
                if (this.ᲁᛱᲇᛳ != Integer.MAX_VALUE) {
                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Place was called on a node which was placed already");
                }
                int i = r8.ᛸᛳᛱᛷ;
                this.ᲁᛱᲇᛳ = i;
                r8.ᛸᛳᛱᛷ = i + 1;
            }
        } else {
            this.ᲁᛱᲇᛳ = 0;
        }
        ᲁᛵᛵᛶ();
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final void ᲁᛱᲀᲈ() {
        ᲀᛷᲈᲁ.ᛶᛱᛸᛲ(this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ, false, 7);
    }

    @Override // yyds.ᛶᲇᛱᛲ
    public final void ᲁᛵᛵᛶ() {
        this.ᛱᛸᛷᛸ = true;
        ᲀᲇᲇᲇ r1 = this.ᛲᲀᛳᛶ;
        r1.ᲁᲈᛳᛸ();
        boolean z = this.ᲇᲈᛷᲈ;
        ᲈᛷᲀᛳ r3 = this.ᛷᲈᛸᲀ;
        if (z) {
            ᛵᲈᛴᛳ r2 = r3.ᛶᛴᛵᲁ.ᲈᛴᛱᲇ();
            Object[] objArr = r2.ᛴᛱᛲᛵ;
            int i = r2.ᲁᲈᲁᛶ;
            for (int i2 = 0; i2 < i; i2++) {
                ᲀᛷᲈᲁ r7 = (ᲀᛷᲈᲁ) objArr[i2];
                if (r7.ᛲᛴᲁᛷ() && r7.ᲇᲈᛱᛵ() == 1 && ᲀᛷᲈᲁ.ᛶᛲᲈᲈ(r7)) {
                    ᲀᛷᲈᲁ.ᛶᛱᛸᛲ(r3.ᛶᛴᛵᲁ, false, 7);
                }
            }
        }
        if (this.ᛳᲈᲁᛲ || (!ᛶᛲᲁᲀ().ᛲᛴᲁᛷ && this.ᲇᲈᛷᲈ)) {
            this.ᲇᲈᛷᲈ = false;
            int i3 = r3.ᛸᛲᛵᲁ;
            r3.ᛸᛲᛵᲁ = 3;
            r3.ᛲᛲᛸᲈ(false);
            ᲀᛷᲈᲁ r4 = r3.ᛶᛴᛵᲁ;
            ᛱᲀᛶᲈ snapshotObserver = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r4).getSnapshotObserver();
            snapshotObserver.getClass();
            snapshotObserver.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r4, ᲀᛷᛱᲁ.ᲇᛵᲀᛷ, this.ᛶᲈᛸ);
            r3.ᛸᛲᛵᲁ = i3;
            this.ᛳᲈᲁᛲ = false;
        }
        if (r1.ᛶᛴᛵᲁ && r1.ᛴᛱᛲᛵ()) {
            r1.ᛷᲈᛸᲀ();
        }
        this.ᛱᛸᛷᛸ = false;
    }

    @Override // yyds.ᛳᛱ
    public final int ᲇᛱᲈᛵ() {
        return this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ().ᲇᛱᲈᛵ();
    }

    public final List ᲇᛳᛸᛱ() {
        ᲈᛷᲀᛳ r0 = this.ᛷᲈᛸᲀ;
        r0.ᛶᛴᛵᲁ.ᲀᛷᛲᲈ();
        boolean z = this.ᲇᲀᛴᛸ;
        ᛵᲈᛴᛳ r2 = this.ᲁᛵᛵᛶ;
        if (!z) {
            return r2.ᛴᛱᛲᛵ();
        }
        ᲀᛷᲈᲁ r1 = r0.ᛶᛴᛵᲁ;
        ᛵᲈᛴᛳ r3 = r1.ᲈᛴᛱᲇ();
        Object[] objArr = r3.ᛴᛱᛲᛵ;
        int i = r3.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ᲀᛷᲈᲁ r6 = (ᲀᛷᲈᲁ) objArr[i2];
            int i3 = r2.ᲁᲈᲁᛶ;
            ᲈᲈᛱᛵ r7 = r6.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ;
            if (i3 <= i2) {
                r2.ᲈᛵᲇᛶ(r7);
            } else {
                Object[] objArr2 = r2.ᛴᛱᛲᛵ;
                Object obj = objArr2[i2];
                objArr2[i2] = r7;
            }
        }
        r2.ᲁᲈᛳᛸ(((ᛳᛶᛸᲀ) r1.ᲁᲈᛳᛸ()).ᛴᛱᛲᛵ.ᲁᲈᲁᛶ, r2.ᲁᲈᲁᛶ);
        this.ᲇᲀᛴᛸ = false;
        return r2.ᛴᛱᛲᛵ();
    }

    public final void ᲇᛴᲈᲈ(long j, float f, ᲀᛸᲁᛱ r9) {
        ᲈᛷᲀᛳ r0 = this.ᛷᲈᛸᲀ;
        ᲀᛷᲈᲁ r1 = r0.ᛶᛴᛵᲁ;
        ᲀᛷᲈᲁ r2 = r0.ᛶᛴᛵᲁ;
        if (r1.ᛴᛸᲁᛷ) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("place is called on a deactivated node");
        }
        r0.ᛸᛲᛵᲁ = 3;
        this.ᛵᛷᛶ = j;
        this.ᲁᛵᲀᛵ = f;
        this.ᛸᛳᛶᲁ = r9;
        this.ᲁᛱᲀᲈ = false;
        ᲈᛲᛵᛷ r3 = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r2);
        if (this.ᲇᲈᛷᲈ || !this.ᛸᛴᲈᛳ) {
            this.ᛲᲀᛳᛶ.ᲇᛲᛲᛳ = false;
            r0.ᛴᛱᛲᛵ(false);
            this.ᛷᲀᛴᛱ = r9;
            this.ᛵᛱᛲᛴ = j;
            this.ᛶᛲᲈᲈ = f;
            ᛱᲀᛶᲈ snapshotObserver = r3.getSnapshotObserver();
            snapshotObserver.getClass();
            snapshotObserver.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r2, ᲀᛷᛱᲁ.ᲀᲈᛳᲁ, this.ᲇᛱᲈᛵ);
        } else {
            ᛴᛶᛴᲀ r4 = r0.ᛶᛴᛵᲁ();
            r4.ᛳᛴᛴᛴ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(j, r4.ᲀᛵᛵᲁ), f, r9);
            ᛸᲀᲇᛲ();
        }
        r0.ᛸᛲᛵᲁ = 5;
        if (r0.ᛶᛴᛵᲁ().ᛲᛴᲁᛷ && (r0.ᛷᲈᛸᲀ || r0.ᲀᛵᛵᲁ)) {
            requestLayout();
        }
        this.ᲇᲈᛱᛵ = true;
    }

    @Override // yyds.ᛲᲈᲀᲇ
    public final ᛳᛱ ᲇᛸᛵᛶ(long j) {
        int i;
        ᲈᛷᲀᛳ r0 = this.ᛷᲈᛸᲀ;
        ᲀᛷᲈᲁ r1 = r0.ᛶᛴᛵᲁ;
        ᲀᛷᲈᲁ r2 = r0.ᛶᛴᛵᲁ;
        if (r1.ᛳᲁᲇ == 3) {
            r1.ᲇᛸᛵᛶ();
        }
        if (ᛷᛵᛷᛳ.ᛵᛷᛶ(r2)) {
            ᲀᛴᲈᛴ r3 = r0.ᛵᛷᛶ;
            r3.ᛲᛴᲁᛷ = 3;
            r3.ᲇᛸᛵᛶ(j);
        }
        ᲀᛷᲈᲁ r4 = r2.ᛸᛳᛶᲁ();
        if (r4 != null) {
            ᲈᛷᲀᛳ r5 = r4.ᛵᛸᛵᛴ;
            if (this.ᛶᛵ != 3 && !r2.ᲀᲈᛳᲁ) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r5.ᛸᛲᛵᲁ);
            if (i2 != 0) {
                i = 2;
                if (i2 != 2) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(ᲁᛴᛸᛱ.ᛲᲀᛳᛶ(r5.ᛸᛲᛵᲁ)));
                    return null;
                }
            } else {
                i = 1;
            }
            this.ᛶᛵ = i;
        } else {
            this.ᛶᛵ = 3;
        }
        ᛲᛲᛱᲀ(j);
        return this;
    }
}
