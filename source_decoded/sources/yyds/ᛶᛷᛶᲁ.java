package yyds;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛷᛶᲁ extends ᛳᛱ implements ᛱ, ᛸᛳᛳᛷ {
    public boolean ᛲᛴᲁᛷ;
    public ᛲᲁᛴᲁ ᛵᛷᛶ;
    public ᛴᛳᲇᛵ ᛶᛲᲁᲀ;
    public ᛲᲈᛵᛵ ᛷᲈᛸᲀ;
    public ᛴᲀᛶᛷ ᛸᛳᛶᲁ;
    public boolean ᲁᛱᲇᛳ;
    public ᲀᛸᲁᛱ ᲁᲈᛳᛸ;
    public final ᲀᲈᲇᛵ ᲇᲈᛱᛵ = new ᲀᲈᲇᛵ(this, 0);

    public static void ᛳᛶᲇᛵ(ᛴᛶᛴᲀ r1) {
        ᲀᲇᲇᲇ r2;
        ᛴᛶᛴᲀ r0 = r1.ᲈᛶᛱᛳ;
        ᲀᛷᲈᲁ r3 = r1.ᲁᛵᲀᛵ;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0 != null ? r0.ᲁᛵᲀᛵ : null, r3)) {
            r3.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛲᲀᛳᛶ.ᲁᲈᲁᛶ();
            return;
        }
        ᛶᲇᛱᛲ r4 = r3.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛳᲈᲁᛲ();
        if (r4 == null || (r2 = ((ᲈᲈᛱᛵ) r4).ᛲᲀᛳᛶ) == null) {
            return;
        }
        r2.ᲁᲈᲁᛶ();
    }

    public abstract ᲀᛷᲈᲁ ᛱᲀᛲᲀ();

    public abstract ᛶᛷᛶᲁ ᛲᛲᛱᲀ();

    public abstract void ᛲᛸᛱᛷ();

    public abstract boolean ᛳᛵᲀᛶ();

    public abstract ᛸᛳᛸᛷ ᛵᛵᛴ();

    public abstract long ᛶᛱᲇᛶ();

    public abstract ᲇᲁᛴᛷ ᛶᛵᛵᛷ();

    public abstract int ᛷᲇᛲᛷ(ᛳᛵᛳᛷ r1);

    @Override // yyds.ᛸᛳᛳᛷ
    public final void ᛷᲈᛸᲀ() {
        ᛶᛷᛶᲁ r0 = ᲈᛵᛷᛶ();
        ᲀᛷᲈᲁ r1 = r0 != null ? r0.ᛱᲀᛲᲀ() : null;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1, ᛱᲀᛲᲀ())) {
            return;
        }
        if ((r1 != null ? r1.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ : 0) == 3 || r1 == null) {
            return;
        }
        int i = r1.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x019c A[EDGE_INSN: B:112:0x019c->B:90:0x019c BREAK  A[LOOP:6: B:73:0x0156->B:89:0x0199], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0197 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0199 A[LOOP:6: B:73:0x0156->B:89:0x0199, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ᛸᛲᛱᲀ(ᛴᛳᲇᛵ r23, long j, long j2) {
        char c;
        long j3;
        long j4;
        long j5;
        ᲀᛷᲈᲁ r10;
        int i;
        char c2;
        long j6;
        ᛶᛷᛶᲁ r7;
        ᛷᛲᛱᲇ r6;
        ᛱᲀᛶᲈ snapshotObserver;
        ᛴᲀᛶᛷ r8 = this.ᛸᛳᛶᲁ;
        ᛲᲁᛴᲁ r0 = this.ᛵᛷᛶ;
        if (r0 == null) {
            r0 = new ᛲᲁᛴᲁ();
            this.ᛵᛷᛶ = r0;
        }
        ᛲᲁᛴᲁ r9 = r0;
        ᲈᛲᛵᛷ r1 = ᛱᲀᛲᲀ().ᲁᛵᲀᛵ;
        if (r1 != null && (snapshotObserver = r1.getSnapshotObserver()) != null) {
            snapshotObserver.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r23, ᲀᛷᛱᲁ.ᛲᲀᛳᛶ, new ᲁᛲᛸᲈ(this, j, j2, r23));
        }
        boolean z = ᲁᛱᲇᛳ();
        ᛷᛲᛱᲇ r2 = (ᛷᛲᛱᲇ) r9.ᲇᛸᛵᛶ;
        ᛷᛲᛱᲇ r3 = (ᛷᛲᛱᲇ) r9.ᛴᛱᛲᛵ;
        int i2 = r9.ᛶᛴᛵᲁ;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = ((byte[]) r9.ᛸᛲᛵᲁ)[i3];
            if (b == 3) {
                r3.ᛸᛳᛱᛷ(((ᛴᛲᛱᛷ[]) r9.ᲈᛵᲇᛶ)[i3]);
            } else if (b != 0 && r8 != null && (r6 = (ᛷᛲᛱᲇ) r8.ᲀᛵᛵᲁ(((ᛴᛲᛱᛷ[]) r9.ᲈᛵᲇᛶ)[i3])) != null) {
                r2.ᲀᛵᛵᲁ(r6);
            }
        }
        int i4 = r9.ᛶᛴᛵᲁ;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = (byte[]) r9.ᛸᛲᛵᲁ;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                ᛴᛲᛱᛷ[] r11 = (ᛴᛲᛱᛷ[]) r9.ᲈᛵᲇᛶ;
                r11[i6 - i5] = r11[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = r9.ᛶᛴᛵᲁ;
        for (int i8 = i7 - i5; i8 < i7; i8++) {
            ((ᛴᛲᛱᛷ[]) r9.ᲈᛵᲇᛶ)[i8] = null;
        }
        r9.ᛶᛴᛵᲁ -= i5;
        ᛶᛷᛶᲁ r4 = ᲈᛵᛷᛶ();
        Object[] objArr = r3.ᲈᛵᲇᛶ;
        long[] jArr = r3.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            j4 = 128;
            int i10 = 0;
            while (true) {
                long j8 = jArr[i10];
                j5 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            ᛴᛲᛱᛷ r14 = (ᛴᛲᛱᛷ) objArr[(i10 << 3) + i12];
                            j6 = j7;
                            ᛶᛷᛶᲁ r15 = r4 == null ? this : r4;
                            i = i9;
                            ᛶᛷᛶᲁ r5 = r15;
                            while (true) {
                                ᛲᲁᛴᲁ r12 = r5.ᛵᛷᛶ;
                                if ((r12 != null && ᲁᲇᲁᲈ.ᛷᲇᛲᛷ(r14, (ᛴᛲᛱᛷ[]) r12.ᲈᛵᲇᛶ) >= 0) || (r7 = r5.ᲈᛵᛷᛶ()) == null) {
                                    break;
                                } else {
                                    r5 = r7;
                                }
                            }
                            ᛴᲀᛶᛷ r13 = r5.ᛸᛳᛶᲁ;
                            ᛷᛲᛱᲇ r16 = r13 != null ? (ᛷᛲᛱᲇ) r13.ᲀᛵᛵᲁ(r14) : null;
                            if (r16 != null) {
                                r15.ᛸᛸᛶᲈ(r16);
                            }
                        } else {
                            i = i9;
                            c2 = c3;
                            j6 = j7;
                        }
                        j8 >>= i;
                        i12++;
                        c3 = c2;
                        j7 = j6;
                        i9 = i;
                    }
                    c = c3;
                    j3 = j7;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    c = c3;
                    j3 = j7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j7 = j3;
                i9 = 8;
            }
        } else {
            c = 7;
            j3 = -9187201950435737472L;
            j4 = 128;
            j5 = 255;
        }
        r3.ᲈᛵᲇᛶ();
        Object[] objArr2 = r2.ᲈᛵᲇᛶ;
        long[] jArr2 = r2.ᛶᛴᛵᲁ;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j9 = jArr2[i13];
                if ((((~j9) << c) & j9 & j3) == j3) {
                    if (i13 != length2) {
                        break;
                        break;
                    }
                    i13++;
                } else {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j9 & j5) < j4 && (r10 = (ᲀᛷᲈᲁ) ((ᲇᲀᛲᲈ) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (z) {
                                r10.ᛶᛵ(false);
                            } else {
                                r10.ᛳᲁᲇ(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    } else if (i13 != length2) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
        }
        r2.ᲈᛵᲇᛶ();
    }

    public final ᛲᲈᛵᛵ ᛸᛷᛶᛳ() {
        ᛲᲈᛵᛵ r0 = this.ᛷᲈᛸᲀ;
        if (r0 != null) {
            return r0;
        }
        ᛲᲈᛵᛵ r1 = new ᛲᲈᛵᛵ(this);
        this.ᛷᲈᛸᲀ = r1;
        return r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᛸᛸᛶᲈ(ᛷᛲᛱᲇ r14) {
        ᲀᛷᲈᲁ r9;
        Object[] objArr = r14.ᲈᛵᲇᛶ;
        long[] jArr = r14.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128 && (r9 = (ᲀᛷᲈᲁ) ((ᲇᲀᛲᲈ) objArr[(i << 3) + i3]).get()) != null) {
                        if (ᲁᛱᲇᛳ()) {
                            r9.ᛶᛵ(false);
                        } else {
                            r9.ᛳᲁᲇ(false);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[LOOP:0: B:10:0x0019->B:20:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0053 A[EDGE_INSN: B:47:0x0053->B:21:0x0053 BREAK  A[LOOP:0: B:10:0x0019->B:20:0x0050], SYNTHETIC] */
    public final void ᛸᲀᲇᛲ(ᛸᛳᛸᛷ r15) {
        long j;
        long j2;
        ᛴᲀᛶᛷ r0 = this.ᛸᛳᛶᲁ;
        if (this.ᛲᛴᲁᛷ) {
            return;
        }
        ᲀᛸᲁᛱ r1 = r15.ᛸᛲᛵᲁ();
        if (r1 != null) {
            boolean z = this.ᲁᲈᛳᛸ != r1;
            if (z || !ᛸᛷᛶᛳ().ᛴᛱᛲᛵ) {
                j = 0;
                j2 = 9223372034707292159L;
            } else {
                ᲇᲁᛴᛷ r2 = ᛶᛵᛵᛷ();
                long j3 = ᲁᛱᛶᛷ.ᛱᛸᛷᛸ(r2.ᲇᛲᛲᛳ(0L));
                long j4 = r2.ᲀᲈᛳᲁ();
                j2 = j3;
                j = j4;
                z = (ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(j3, ᛸᛷᛶᛳ().ᛲᛲᛸᲈ) && ᛸᲇᛵᛶ.ᛶᛴᛵᲁ(j4, ᛸᛷᛶᛳ().ᲁᲈᲁᛶ)) ? false : true;
            }
            if (z) {
                ᛴᛳᲇᛵ r3 = this.ᛶᛲᲁᲀ;
                if (r3 != null) {
                    r3.ᛴᛱᛲᛵ = r15;
                } else {
                    r3 = new ᛴᛳᲇᛵ(r15, this);
                    this.ᛶᛲᲁᲀ = r3;
                }
                ᛸᛲᛱᲀ(r3, j2, j);
                this.ᲁᲈᛳᛸ = r15.ᛸᛲᛵᲁ();
                return;
            }
            return;
        }
        if (r0 != null) {
            Object[] objArr = r0.ᲇᛲᛲᛳ;
            long[] jArr = r0.ᛶᛴᛵᲁ;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j5 = jArr[i];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j5) < 128) {
                                ᛸᛸᛶᲈ((ᛷᛲᛱᲇ) objArr[(i << 3) + i3]);
                            }
                            j5 >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            r0.ᛶᛴᛵᲁ();
        }
    }

    @Override // yyds.ᛱ
    public final ᛸᛳᛸᛷ ᲀᛷᛲᲈ(int i, int i2, Map map, ᲁᛷᛸᲇ r12, ᲀᛸᲁᛱ r13) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new ᛲᛱᛶᛷ(i, i2, map, r12, r13, this);
    }

    @Override // yyds.ᛱ
    public boolean ᲁᛱᲇᛳ() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Code duplicated, block: B:65:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x015e A[LOOP:4: B:53:0x011c->B:66:0x015e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x0161 A[EDGE_INSN: B:87:0x0161->B:67:0x0161 BREAK  A[LOOP:4: B:53:0x011c->B:66:0x015e], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ᲇᛳᛸᛱ(ᲀᛷᲈᲁ r32, ᛴᛲᛱᛷ r33) {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        char c2;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        ᛴᲀᛶᛷ r2 = this.ᛸᛳᛶᲁ;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i5 = 8;
        if (r2 != null) {
            Object[] objArr = r2.ᲇᛲᛲᛳ;
            long[] jArr3 = r2.ᛶᛴᛵᲁ;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                long j8 = 128;
                while (true) {
                    long j9 = jArr3[i6];
                    j2 = 255;
                    if ((((~j9) << c3) & j9 & j7) != j7) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j9 & 255) < j8) {
                                c2 = c3;
                                ᛷᛲᛱᲇ r7 = (ᛷᛲᛱᲇ) objArr[(i6 << 3) + i8];
                                j5 = j7;
                                Object[] objArr2 = r7.ᲈᛵᲇᛶ;
                                long[] jArr4 = r7.ᛶᛴᛵᲁ;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j6 = j8;
                                    int i9 = 0;
                                    int i10 = i5;
                                    while (true) {
                                        int i11 = length2;
                                        long j10 = jArr4[i9];
                                        jArr2 = jArr3;
                                        j4 = j9;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i12 = 8 - ((~(i9 - i11)) >>> 31);
                                            int i13 = 0;
                                            while (i13 < i12) {
                                                if ((j10 & 255) < j6) {
                                                    int i14 = (i9 << 3) + i13;
                                                    ᲀᛷᲈᲁ r29 = (ᲀᛷᲈᲁ) ((ᲇᲀᛲᲈ) objArr2[i14]).get();
                                                    i3 = i13;
                                                    if (r29 != null) {
                                                        boolean z = r29.ᲇᛵᲀᛷ();
                                                        i4 = i8;
                                                        if (z) {
                                                        }
                                                    } else {
                                                        i4 = i8;
                                                    }
                                                    r7.ᲁᲈᛳᛸ(i14);
                                                } else {
                                                    i3 = i13;
                                                    i4 = i8;
                                                }
                                                j10 >>= i10;
                                                i13 = i3 + 1;
                                                i8 = i4;
                                            }
                                            i = i8;
                                            if (i12 != i10) {
                                                break;
                                            }
                                        } else {
                                            i = i8;
                                        }
                                        length2 = i11;
                                        if (i9 == length2) {
                                            break;
                                        }
                                        i9++;
                                        jArr3 = jArr2;
                                        j9 = j4;
                                        i8 = i;
                                        i10 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j4 = j9;
                                    i = i8;
                                    j6 = j8;
                                }
                                i2 = 8;
                            } else {
                                jArr2 = jArr3;
                                j4 = j9;
                                i = i8;
                                c2 = c3;
                                j5 = j7;
                                j6 = j8;
                                i2 = i5;
                            }
                            i5 = i2;
                            j9 = j4 >> i2;
                            c3 = c2;
                            j7 = j5;
                            j8 = j6;
                            i8 = i + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                        if (i7 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c3 = c;
                    j7 = j;
                    j8 = j3;
                    jArr3 = jArr;
                    i5 = 8;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 255;
                j3 = 128;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 255;
            j3 = 128;
        }
        ᛴᲀᛶᛷ r3 = this.ᛸᛳᛶᲁ;
        if (r3 != null) {
            long[] jArr5 = r3.ᛶᛴᛵᲁ;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i15 = 0;
                while (true) {
                    long j11 = jArr5[i15];
                    if ((((~j11) << c) & j11 & j) == j) {
                        if (i15 != length3) {
                            break;
                            break;
                        }
                        i15++;
                    } else {
                        int i16 = 8 - ((~(i15 - length3)) >>> 31);
                        for (int i17 = 0; i17 < i16; i17++) {
                            if ((j11 & j2) < j3) {
                                int i18 = (i15 << 3) + i17;
                                if (((ᛷᛲᛱᲇ) r3.ᲇᛲᛲᛳ[i18]).ᛲᛲᛸᲈ()) {
                                    r3.ᛷᲈᛸᲀ(i18);
                                }
                            }
                            j11 >>= 8;
                        }
                        if (i16 != 8) {
                            break;
                        } else if (i15 != length3) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                }
            }
        }
        ᛴᲀᛶᛷ r4 = this.ᛸᛳᛶᲁ;
        if (r4 == null) {
            r4 = new ᛴᲀᛶᛷ();
            this.ᛸᛳᛶᲁ = r4;
        }
        Object obj = r4.ᛲᛲᛸᲈ(r33);
        if (obj == null) {
            obj = new ᛷᛲᛱᲇ();
            r4.ᲁᲈᛳᛸ(r33, obj);
        }
        ((ᛷᛲᛱᲇ) obj).ᛸᛳᛱᛷ(new ᲇᲀᛲᲈ(r32));
    }

    public final int ᲇᛴᲈᲈ(ᛳᛵᛳᛷ r5) {
        int i;
        if (!ᛳᛵᲀᛶ() || (i = ᛷᲇᛲᛷ(r5)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        return i + ((int) (this.ᲀᛵᛵᲁ & 4294967295L));
    }

    public abstract ᛶᛷᛶᲁ ᲈᛵᛷᛶ();
}
