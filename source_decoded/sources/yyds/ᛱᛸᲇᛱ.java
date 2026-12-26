package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᲇᛱ extends ᛶᛴᛸᲈ implements ᛷᲇᛸᛸ {
    public final ᛷᛲᲁᛶ ᛲᛲᛸᲈ;
    public ᲁᛱᲀᛴ ᲁᲈᲁᛶ = new ᲁᛱᲀᛴ(ᛲᲁᲈᲇ.ᲁᲈᲁᛶ().ᛲᛲᛸᲈ());

    public ᛱᛸᲇᛱ(ᛷᛲᲁᛶ r3) {
        this.ᛲᛲᛸᲈ = r3;
    }

    @Override // yyds.ᛷᲇᛸᛸ
    public final Object getValue() {
        ᲀᛸᲁᛱ r0 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ().ᲇᛸᛵᛶ();
        if (r0 != null) {
            r0.ᲁᲈᲁᛶ(this);
        }
        ᛷᛳᲇᛲ r1 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
        return ᛲᛲᛸᲈ((ᲁᛱᲀᛴ) ᛲᲁᲈᲇ.ᛲᛲᛸᲈ(this.ᲁᲈᲁᛶ, r1), r1, true, this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        ᲁᛱᲀᛴ r1 = (ᲁᛱᲀᛴ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᲁᲈᲁᛶ);
        sb.append(r1.ᲇᛲᛲᛳ(this, ᛲᲁᲈᲇ.ᲁᲈᲁᛶ()) ? String.valueOf(r1.ᛴᛱᛲᛵ) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0095 A[Catch: all -> 0x00ab, LOOP:1: B:14:0x0045->B:28:0x0095, LOOP_END, TryCatch #3 {all -> 0x00ab, blocks: (B:8:0x0023, B:10:0x002f, B:11:0x0037, B:14:0x0045, B:16:0x0055, B:18:0x0061, B:20:0x006b, B:22:0x0083, B:24:0x0089, B:28:0x0095, B:29:0x0098), top: B:87:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0098 A[EDGE_INSN: B:92:0x0098->B:29:0x0098 BREAK  A[LOOP:1: B:14:0x0045->B:28:0x0095], SYNTHETIC] */
    public final ᲁᛱᲀᛴ ᛲᛲᛸᲈ(ᲁᛱᲀᛴ r21, ᛷᛳᲇᛲ r22, boolean z, ᛷᛲᲁᛶ r24) {
        ᛷᛳᲇᛲ r3;
        ᛶᛶᛶᲁ r6;
        ᲁᛱᲀᛴ r7;
        ᲀᛸᲇ r0;
        int i;
        if (!r21.ᲇᛲᛲᛳ(this, r22)) {
            ᲇᛷᛵᛴ r1 = new ᲇᛷᛵᛴ();
            ᲁᛴᛱᛵ r2 = ᲈᛲᛴᛸ.ᛶᛴᛵᲁ;
            ᲀᛸᲇ r4 = (ᲀᛸᲇ) r2.ᛲᛴᲁᛷ();
            if (r4 == null) {
                r4 = new ᲀᛸᲇ();
                r2.ᛶᛱᛳᛸ(r4);
            }
            int i2 = r4.ᛶᛴᛵᲁ;
            ᛵᲈᛴᛳ r5 = ᲈᛲᛴᛸ.ᛶᛴᛵᲁ();
            Object[] objArr = r5.ᛴᛱᛲᛵ;
            int i3 = r5.ᲁᲈᲁᛶ;
            for (int i4 = 0; i4 < i3; i4++) {
                ((ᛴᛴᛸᛷ) objArr[i4]).ᲈᛵᲇᛶ();
            }
            try {
                r4.ᛶᛴᛵᲁ = i2 + 1;
                Object obj = ᛸᲁᛴᛵ.ᛳᲈᲁᛲ(new ᲇᛱᛷᲈ(this, r4, r1, i2), r24);
                r4.ᛶᛴᛵᲁ = i2;
                Object[] objArr2 = r5.ᛴᛱᛲᛵ;
                int i5 = r5.ᲁᲈᲁᛶ;
                for (int i6 = 0; i6 < i5; i6++) {
                    ((ᛴᛴᛸᛷ) objArr2[i6]).ᛶᛴᛵᲁ();
                }
                Object obj2 = ᛲᲁᲈᲇ.ᲇᛲᛲᛳ;
                synchronized (obj2) {
                    r3 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                    ᲁᛱᲀᛴ r8 = this.ᲁᲈᲁᛶ;
                    synchronized (obj2) {
                        r6 = ᛲᲁᲈᲇ.ᛷᲈᛸᲀ(r8, this);
                        r6.ᛶᛴᛵᲁ(r8);
                        r6.ᛶᛴᛵᲁ = r3.ᛲᛲᛸᲈ();
                    }
                    r0 = (ᲀᛸᲇ) ᲈᛲᛴᛸ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ();
                    if (r0 != null || r0.ᛶᛴᛵᲁ != 0) {
                        return r7;
                    }
                    ᛲᲁᲈᲇ.ᲁᲈᲁᛶ().ᛶᛲᲁᲀ();
                    synchronized (obj2) {
                        ᛷᛳᲇᛲ r9 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                        r7.ᲇᛲᛲᛳ = r9.ᛲᛲᛸᲈ();
                        r7.ᛸᛲᛵᲁ = r9.ᲁᲈᲁᛶ();
                    }
                    return r7;
                }
                r7 = (ᲁᛱᲀᛴ) r6;
                r7.ᲇᛸᛵᛶ = r1;
                r7.ᛲᛲᛸᲈ = r7.ᛸᛲᛵᲁ(this, r3);
                r7.ᛴᛱᛲᛵ = obj;
                r0 = (ᲀᛸᲇ) ᲈᛲᛴᛸ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ();
                if (r0 != null) {
                }
                return r7;
            } catch (Throwable th) {
                Object[] objArr3 = r5.ᛴᛱᛲᛵ;
                int i7 = r5.ᲁᲈᲁᛶ;
                for (int i8 = 0; i8 < i7; i8++) {
                    ((ᛴᛴᛸᛷ) objArr3[i8]).ᛶᛴᛵᲁ();
                }
                throw th;
            }
        }
        if (z) {
            ᛵᲈᛴᛳ r10 = ᲈᛲᛴᛸ.ᛶᛴᛵᲁ();
            Object[] objArr4 = r10.ᛴᛱᛲᛵ;
            int i9 = r10.ᲁᲈᲁᛶ;
            for (int i10 = 0; i10 < i9; i10++) {
                ((ᛴᛴᛸᛷ) objArr4[i10]).ᲈᛵᲇᛶ();
            }
            try {
                ᲇᛷᛵᛴ r11 = r21.ᲇᛸᛵᛶ;
                ᲁᛴᛱᛵ r12 = ᲈᛲᛴᛸ.ᛶᛴᛵᲁ;
                ᲀᛸᲇ r13 = (ᲀᛸᲇ) r12.ᛲᛴᲁᛷ();
                if (r13 == null) {
                    r13 = new ᲀᛸᲇ();
                    r12.ᛶᛱᛳᛸ(r13);
                }
                int i11 = r13.ᛶᛴᛵᲁ;
                Object[] objArr5 = r11.ᲈᛵᲇᛶ;
                int[] iArr = r11.ᲇᛲᛲᛳ;
                long[] jArr = r11.ᛶᛴᛵᲁ;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j = jArr[i12];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i12 != length) {
                                break;
                                break;
                            }
                            i12++;
                        } else {
                            int i13 = 8;
                            int i14 = 8 - ((~(i12 - length)) >>> 31);
                            int i15 = 0;
                            while (i15 < i14) {
                                if ((j & 255) < 128) {
                                    int i16 = (i12 << 3) + i15;
                                    ᛵᛶᛷᲀ r14 = (ᛵᛶᛷᲀ) objArr5[i16];
                                    i = i13;
                                    r13.ᛶᛴᛵᲁ = i11 + iArr[i16];
                                    ᲀᛸᲁᛱ r15 = r22.ᲇᛸᛵᛶ();
                                    if (r15 != null) {
                                        r15.ᲁᲈᲁᛶ(r14);
                                    }
                                } else {
                                    i = i13;
                                }
                                j >>= i;
                                i15++;
                                i13 = i;
                            }
                            if (i14 != i13) {
                                break;
                            }
                            if (i12 != length) {
                                break;
                            }
                            i12++;
                        }
                    }
                }
                r13.ᛶᛴᛵᲁ = i11;
            } finally {
                Object[] objArr6 = r10.ᛴᛱᛲᛵ;
                int i17 = r10.ᲁᲈᲁᛶ;
                for (int i18 = 0; i18 < i17; i18++) {
                    ((ᛴᛴᛸᛷ) objArr6[i18]).ᛶᛴᛵᲁ();
                }
            }
        }
        return r21;
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final ᛶᛶᛶᲁ ᛶᛴᛵᲁ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final ᲁᛱᲀᛴ ᲁᲈᲁᛶ() {
        ᛷᛳᲇᛲ r0 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
        return ᛲᛲᛸᲈ((ᲁᛱᲀᛴ) ᛲᲁᲈᲇ.ᛲᛲᛸᲈ(this.ᲁᲈᲁᛶ, r0), r0, false, this.ᛲᛲᛸᲈ);
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final void ᲇᛲᛲᛳ(ᛶᛶᛶᲁ r1) {
        this.ᲁᲈᲁᛶ = (ᲁᛱᲀᛴ) r1;
    }
}
