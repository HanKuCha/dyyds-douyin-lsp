package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛶᛲᛴ {
    public ᛸᛴᲀᲈ ᛲᛲᛸᲈ;
    public ᛱᛶᲀᲁ ᛴᛱᛲᛵ;
    public final ᲁᲁᲀᛶ ᛶᛴᛵᲁ;
    public final ᛳᲇᲈᛲ ᛷᲈᛸᲀ;
    public ᲁᛷᛶᲀ ᛸᛲᛵᲁ;
    public ᲈᛳᛳᛸ ᛸᛳᛱᛷ;
    public final ᛳᲇᲈᛲ ᲀᛵᛵᲁ;
    public long ᲁᲈᛳᛸ;
    public long ᲁᲈᲁᛶ = 9205357640488583168L;
    public ᲈᛸᲁᛲ ᲇᛲᛲᛳ;
    public ᲇᲁᲁᛳ ᲇᛸᛵᛶ;
    public ᛶᛱᲀᲀ ᲈᛵᲇᛶ;

    public ᲁᛶᛲᛴ(ᲁᲁᲀᛶ r3) {
        this.ᛶᛴᛵᲁ = r3;
        ᛳᲇᲈᛲ r4 = new ᛳᲇᲈᛲ((byte) 5);
        r4.ᲇᛲᛲᛳ = new ᛸᛱᛴᛸ();
        this.ᲀᛵᛵᲁ = r4;
        ᛳᲇᲈᛲ r5 = new ᛳᲇᲈᛲ((byte) 7);
        r5.ᲇᛲᛲᛳ = new ᛳᛶᲀ();
        this.ᛷᲈᛸᲀ = r5;
        this.ᲁᲈᛳᛸ = 0L;
    }

    public static void ᲇᛲᛲᛳ(ᲁᛶᛲᛴ r4, ᛳᛷᲈᛴ r5, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        ᲁᲁᲀᛶ r10 = r4.ᛶᛴᛵᲁ;
        ᲁᛷᛶᲀ r0 = r4.ᛸᛲᛵᲁ;
        if (r0 == null) {
            r0 = new ᲁᛷᛶᲀ();
            r0.ᛷᲈᛸᲀ = null;
            r0.ᲁᲈᛳᛸ = Long.MAX_VALUE;
            r0.ᛶᛲᲁᲀ = false;
            r4.ᛸᛲᛵᲁ = r0;
        }
        r0.ᛷᲈᛸᲀ = r5;
        r0.ᲁᲈᛳᛸ = j;
        ᲈᛳᛳᛸ r6 = r4.ᛸᛳᛱᛷ;
        int i2 = r10.ᛸᛴᲈᛳ;
        if (r6 == null) {
            r4.ᛸᛳᛱᛷ = new ᲈᛳᛳᛸ(i2);
        } else {
            r6.ᛶᛴᛵᲁ = i2;
            r6.ᲈᛵᲇᛶ = j2;
        }
        r0.ᛶᛲᲁᲀ = false;
        r4.ᛴᛱᛲᛵ = r0;
    }

    public final void ᛴᛱᛲᛵ(ᛳᛷᲈᛴ r11, ᛳᛷᲈᛴ r12, ᲀᛳᛸᲇ r13, long j) {
        if (this.ᛲᛲᛸᲈ == null) {
            this.ᛲᛲᛸᲈ = new ᛸᛴᲀᲈ((byte) 17);
        }
        this.ᲁᲈᛳᛸ = 0L;
        ᛸᛴᲀᲈ r2 = ᛸᛲᛵᲁ();
        ᲁᲁᲀᛶ r9 = this.ᛶᛴᛵᲁ;
        ᛶᛸᛵᛶ.ᲇᛲᛲᛳ(r2, r11, r9.ᛸᛴᲈᛳ, r13, this.ᲀᛵᛵᲁ, this.ᲁᲈᛳᛸ);
        long j2 = ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(ᛶᛸᛵᛶ.ᲀᲈᛳᲁ(r12, r9.ᛸᛴᲈᛳ, r13), j);
        r9.ᲈᛴᛱᲇ.getClass();
        if (Boolean.TRUE.booleanValue()) {
            this.ᲁᲈᲁᛶ = ᛴᛵᲈᛷ.ᲁᛱᲇᛳ(r9).ᲇᛲᛲᛳ(0L);
            r9.ᲈᛸᲇᛴ(new ᛶᲀᛶ(j2));
        }
        ᛳᲇᲈᛲ r10 = this.ᛷᲈᛸᲀ;
        r10.ᲈᛵᲇᛶ = 0;
        ((ᛳᛶᲀ) r10.ᲇᛲᛲᛳ).ᲈᛵᲇᛶ = 0;
    }

    public final void ᛶᛴᛵᲁ() {
        ᛶᛱᲀᲀ r0 = this.ᲈᛵᲇᛶ;
        if (r0 == null) {
            r0 = new ᛶᛱᲀᲀ();
            r0.ᛷᲈᛸᲀ = 3;
            r0.ᲁᲈᛳᛸ = false;
            this.ᲈᛵᲇᛶ = r0;
        }
        r0.ᛷᲈᛸᲀ = 3;
        r0.ᲁᲈᛳᛸ = false;
        this.ᛴᛱᛲᛵ = r0;
    }

    public final ᛸᛴᲀᲈ ᛸᛲᛵᲁ() {
        ᛸᛴᲀᲈ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            return r0;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Velocity Tracker not initialized.");
        return null;
    }

    public final void ᲇᛸᛵᛶ(ᛳᛷᲈᛴ r15, ᲀᛳᛸᲇ r16, long j) {
        ᲁᲁᲀᛶ r2 = this.ᛶᛴᛵᲁ;
        long j2 = ᛴᛵᲈᛷ.ᲁᛱᲇᛳ(r2).ᲇᛲᛲᛳ(0L);
        if (!ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, 9205357640488583168L) && !ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(j2, this.ᲁᲈᲁᛶ)) {
            this.ᲁᲈᛳᛸ = ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(this.ᲁᲈᛳᛸ, ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(j2, this.ᲁᲈᲁᛶ));
        }
        this.ᲁᲈᲁᛶ = j2;
        int i = r2.ᛸᛴᲈᛳ;
        ᛲᲈᛵᲇ r4 = ᛷᲁᛸᛲ.ᛶᛴᛵᲁ;
        if (Math.abs(Float.intBitsToFloat((int) (i == 1 ? j & 4294967295L : j >> 32))) > 2.0f) {
            ᛶᛸᛵᛶ.ᲇᛲᛲᛳ(ᛸᛲᛵᲁ(), r15, r2.ᛸᛴᲈᛳ, r16, this.ᲀᛵᛵᲁ, this.ᲁᲈᛳᛸ);
            ᛳᲇᲈᛲ r14 = this.ᛷᲈᛸᲀ;
            ᛳᛶᲀ r7 = (ᛳᛶᲀ) r14.ᲇᛲᛲᛳ;
            int i2 = r7.ᲈᛵᲇᛶ;
            if (i2 == 3) {
                int i3 = r14.ᲈᛵᲇᛶ;
                r14.ᲈᛵᲇᛶ = i3 + 1;
                if (i3 < 0 || i3 >= i2) {
                    ᲀᛵᛴᛶ.ᛶᲈᛸ("Index must be between 0 and size");
                    throw null;
                }
                long[] jArr = r7.ᛶᛴᛵᲁ;
                long j3 = jArr[i3];
                jArr[i3] = j;
            } else {
                r7.ᛶᛴᛵᲁ(j);
            }
            if (r14.ᲈᛵᲇᛶ == 3) {
                r14.ᲈᛵᲇᛶ = 0;
            }
            long[] jArr2 = r7.ᛶᛴᛵᲁ;
            int i4 = r7.ᲈᛵᲇᛶ;
            float fIntBitsToFloat = 0.0f;
            float fIntBitsToFloat2 = 0.0f;
            for (int i5 = 0; i5 < i4; i5++) {
                fIntBitsToFloat2 += Float.intBitsToFloat((int) (jArr2[i5] >> 32));
            }
            int i6 = r7.ᲈᛵᲇᛶ;
            float f = fIntBitsToFloat2 / i6;
            long[] jArr3 = r7.ᛶᛴᛵᲁ;
            for (int i7 = 0; i7 < i6; i7++) {
                fIntBitsToFloat += Float.intBitsToFloat((int) (jArr3[i7] & 4294967295L));
            }
            r2.ᲈᛸᲇᛴ(new ᛶᛱᛱ((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat / r7.ᲈᛵᲇᛶ)) & 4294967295L)));
        }
    }

    public final void ᲈᛵᲇᛶ(ᛳᛷᲈᛴ r4, long j, ᲈᛳᛳᛸ r7) {
        ᲇᲁᲁᛳ r0 = this.ᲇᛸᛵᛶ;
        if (r0 == null) {
            r0 = new ᲇᲁᲁᛳ();
            r0.ᛷᲈᛸᲀ = null;
            r0.ᲁᲈᛳᛸ = Long.MAX_VALUE;
            this.ᲇᛸᛵᛶ = r0;
        }
        r0.ᛷᲈᛸᲀ = r4;
        r0.ᲁᲈᛳᛸ = j;
        r7.ᲈᛵᲇᛶ = 0L;
        this.ᛴᛱᛲᛵ = r0;
    }
}
