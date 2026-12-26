package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᛲᛲ {
    public boolean ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ;
    public final ᲈᛲᛵᛷ ᛶᛴᛵᲁ;
    public final ᛱᲈᛲᲀ ᛷᲈᛸᲀ;
    public final ᛸᛱᛴᛸ ᛸᛲᛵᲁ;
    public long ᛸᛳᛱᛷ;
    public final ᛸᲇᛷᛶ ᲀᛵᛵᲁ;
    public ᲀᛱᛶ ᲁᲈᲁᛶ;
    public final ᛵᛸᛳᛷ ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public final ᛲᛸᛱᲇ ᲈᛵᲇᛶ;

    public ᛱᛳᛲᛲ(ᲈᛲᛵᛷ r3) {
        this.ᛶᛴᛵᲁ = r3;
        ᛲᛸᛱᲇ r4 = new ᛲᛸᛱᲇ((byte) 6);
        r4.ᲇᛲᛲᛳ = new long[192];
        r4.ᛸᛲᛵᲁ = new long[192];
        this.ᲈᛵᲇᛶ = r4;
        this.ᲇᛲᛲᛳ = new ᛵᛸᛳᛷ();
        this.ᛸᛲᛵᲁ = new ᛸᛱᛴᛸ();
        this.ᛸᛳᛱᛷ = -1L;
        this.ᲀᛵᛵᲁ = new ᛸᲇᛷᛶ(this, (byte) 10);
        this.ᛷᲈᛸᲀ = new ᛱᲈᛲᲀ();
    }

    public static void ᲁᲈᲁᛶ(ᲀᛷᲈᲁ r5) {
        if (!r5.ᲁᲈᲁᛶ || ᲇᛲᛲᛳ((ᛴᛶᛴᲀ) r5.ᛶᲈᛸ.ᛸᛳᛱᛷ)) {
            return;
        }
        r5.ᲁᲈᲁᛶ = false;
        if (r5.ᲀᛵᛵᲁ) {
            r5.ᛸᛳᛱᛷ = ᲇᛸᛵᛶ(r5);
            r5.ᲀᛵᛵᲁ = false;
        }
        if (ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(r5.ᛸᛳᛱᛷ, 9223372034707292159L)) {
            return;
        }
        ᛵᲈᛴᛳ r6 = r5.ᲈᛴᛱᲇ();
        Object[] objArr = r6.ᛴᛱᛲᛵ;
        int i = r6.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ᲁᲈᲁᛶ((ᲀᛷᲈᲁ) objArr[i2]);
        }
    }

    public static boolean ᲇᛲᛲᛳ(ᛴᛶᛴᲀ r0) {
        ᛸᛸᛵᲁ r1 = r0.ᛴᛸᲁᛷ;
        return (r1 == null || ᛲᛸᛸᛲ.ᲁᛱᲇᛳ(((ᛱᲀᛲᛱ) r1).ᲈᛵᲇᛶ())) ? false : true;
    }

    public static long ᲇᛸᛵᛶ(ᲀᛷᲈᲁ r5) {
        ᛶᛸᲁᛳ r6 = r5.ᛶᲈᛸ;
        ᛴᛶᛴᲀ r0 = (ᛴᛶᛴᲀ) r6.ᛸᛳᛱᛷ;
        long j = 0;
        for (ᛴᛶᛴᲀ r7 = (ᛲᲁᲇᛲ) r6.ᲁᲈᲁᛶ; r7 != null && r7 != r0; r7 = r7.ᛵᲇᛴᲇ) {
            if (ᲇᛲᛲᛳ(r7)) {
                return 9223372034707292159L;
            }
            j = ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(j, r7.ᛱᛸᛷᛸ);
        }
        return j;
    }

    public final void ᛲᛲᛸᲈ(ᲀᛷᲈᲁ r11) {
        if (r11.ᲁᲈᛳᛸ) {
            int i = r11.ᛲᛲᛸᲈ & 33554431;
            ᛲᛸᛱᲇ r2 = this.ᲈᛵᲇᛶ;
            long[] jArr = (long[]) r2.ᲇᛲᛲᛳ;
            int i2 = r2.ᲈᛵᲇᛶ;
            for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
                int i4 = i3 + 2;
                if ((((int) jArr[i4]) & 33554431) == i) {
                    jArr[i3] = -1;
                    jArr[i3 + 1] = -1;
                    jArr[i4] = 1125899906842623L;
                    break;
                }
            }
            r11.ᲁᲈᛳᛸ = false;
            r11.ᛷᲈᛸᲀ = true;
            this.ᲇᛸᛵᛶ = true;
            this.ᛲᛲᛸᲈ = true;
        }
    }

    public final void ᛴᛱᛲᛵ(ᲀᛷᲈᲁ r34) {
        long j;
        boolean z = r34.ᲀᲈᛳᲁ();
        ᛶᛸᲁᛳ r3 = r34.ᛶᲈᛸ;
        if (z && r34.ᛷᲈᛸᲀ) {
            ᲀᛷᲈᲁ r2 = r34.ᛸᛳᛶᲁ();
            if (r2 == null) {
                j = 0;
            } else if (r2.ᲁᲈᲁᛶ) {
                j = 9223372034707292159L;
            } else {
                if (r2.ᲀᛵᛵᲁ) {
                    r2.ᲀᛵᛵᲁ = false;
                    r2.ᛸᛳᛱᛷ = ᲇᛸᛵᛶ(r2);
                }
                j = r2.ᛸᛳᛱᛷ;
            }
            ᛴᛶᛴᲀ r9 = (ᛴᛶᛴᲀ) r3.ᛸᛳᛱᛷ;
            if (ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(j, 9223372034707292159L) || ᲇᛲᛲᛳ(r9)) {
                ᛸᛲᛵᲁ(r34);
            } else if (r34.ᲁᲈᲁᛶ) {
                ᛸᛲᛵᲁ(r34);
                ᲁᲈᲁᛶ(r34);
            } else {
                long j2 = ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(j, r9.ᛱᛸᛷᛸ);
                ᲈᲈᛱᛵ r4 = r34.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ;
                int i = r4.ᛶᛵ();
                int i2 = r4.ᲇᛱᲈᛵ();
                int i3 = r34.ᛲᛲᛸᲈ;
                boolean z2 = r34.ᲁᲈᛳᛸ;
                ᛲᛸᛱᲇ r12 = this.ᲈᛵᲇᛶ;
                long j3 = 4294967295L;
                if (!z2) {
                    r34.ᲁᲈᛳᛸ = true;
                    boolean z3 = r3.ᲇᛲᛲᛳ(1024);
                    boolean z4 = r3.ᲇᛲᛲᛳ(16);
                    boolean z5 = this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(i3);
                    if (r2 != null) {
                        int i4 = r2.ᛲᛲᛸᲈ;
                        int i5 = (int) (j2 >> 32);
                        int i6 = (int) (j2 & 4294967295L);
                        int i7 = i3 & 33554431;
                        long[] jArr = (long[]) r12.ᲇᛲᛲᛳ;
                        for (int i8 = r12.ᲈᛵᲇᛶ - 3; i8 >= 0; i8 -= 3) {
                            if ((((int) jArr[i8 + 2]) & 33554431) == i4) {
                                long j4 = jArr[i8];
                                int i9 = ((int) (j4 >> 32)) + i5;
                                int i10 = ((int) j4) + i6;
                                r12.ᲈᛵᲇᛶ(i7, i9, i10, i9 + i, i10 + i2, i4, z3, z4, z5, i8);
                                break;
                            }
                        }
                    } else {
                        int i11 = (int) (j2 >> 32);
                        int i12 = (int) (j2 & 4294967295L);
                        r12.ᲈᛵᲇᛶ(i3, i11, i12, i11 + i, i12 + i2, (544 & 32) != 0 ? -1 : 0, z3, z4, z5, -1);
                    }
                } else if (r2 != null) {
                    int i13 = r2.ᛲᛲᛸᲈ;
                    int i14 = (int) (j2 >> 32);
                    int i15 = (int) (j2 & 4294967295L);
                    int i16 = i3 & 33554431;
                    long[] jArr2 = (long[]) r12.ᲇᛲᛲᛳ;
                    int i17 = r12.ᲈᛵᲇᛶ;
                    int i18 = 0;
                    loop0: while (i18 < jArr2.length - 2 && i18 < i17) {
                        long j5 = j3;
                        if ((((int) jArr2[i18 + 2]) & 33554431) == i13) {
                            long j6 = jArr2[i18];
                            int i19 = ((int) (j6 >> 32)) + i14;
                            int i20 = ((int) j6) + i15;
                            int i21 = i19 + i;
                            int i22 = i20 + i2;
                            i18 += 3;
                            while (i18 < jArr2.length - 2 && i18 < i17) {
                                int i23 = i18 + 2;
                                int i24 = i13;
                                int i25 = i14;
                                long j7 = jArr2[i23];
                                int i26 = i15;
                                if ((((int) j7) & 33554431) == i16) {
                                    long j8 = jArr2[i18];
                                    int i27 = i19 - ((int) (j8 >> 32));
                                    int i28 = i20 - ((int) j8);
                                    jArr2[i18] = (((long) i19) << 32) | (((long) i20) & j5);
                                    jArr2[i18 + 1] = (((long) i21) << 32) | (((long) i22) & j5);
                                    jArr2[i23] = j7 | (((j7 >> 63) & 1) << 60);
                                    if (i27 != 0 || i28 != 0) {
                                        r12.ᛲᛲᛸᲈ(i27, i28, (j7 & (-1125899873288193L)) | (((long) ((i18 + 3) & 33554431)) << 25));
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                i18 += 3;
                                i13 = i24;
                                i14 = i25;
                                i15 = i26;
                            }
                        }
                        i18 += 3;
                        j3 = j5;
                        i13 = i13;
                        i14 = i14;
                        i15 = i15;
                    }
                } else {
                    int i29 = (int) (j2 >> 32);
                    int i30 = (int) (j2 & 4294967295L);
                    int i31 = i + i29;
                    int i32 = i30 + i2;
                    int i33 = i3 & 33554431;
                    long[] jArr3 = (long[]) r12.ᲇᛲᛲᛳ;
                    int i34 = r12.ᲈᛵᲇᛶ;
                    for (int i35 = 0; i35 < jArr3.length - 2 && i35 < i34; i35 += 3) {
                        int i36 = i35 + 2;
                        long j9 = jArr3[i36];
                        if ((((int) j9) & 33554431) == i33) {
                            long j10 = jArr3[i35];
                            jArr3[i35] = (((long) i29) << 32) | (((long) i30) & 4294967295L);
                            jArr3[i35 + 1] = (((long) i31) << 32) | (((long) i32) & 4294967295L);
                            jArr3[i36] = (((j9 >> 63) & 1) << 60) | j9;
                            int i37 = i29 - ((int) (j10 >> 32));
                            int i38 = i30 - ((int) j10);
                            if (!(i37 != 0) && !(i38 != 0)) {
                                break;
                            }
                            r12.ᛲᛲᛸᲈ(i37, i38, (j9 & (-1125899873288193L)) | (((long) ((i35 + 3) & 33554431)) << 25));
                            break;
                        }
                    }
                }
            }
            r34.ᛷᲈᛸᲀ = false;
            this.ᲇᛸᛵᛶ = true;
            ᛸᛳᛱᛷ();
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x012c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00da A[LOOP:3: B:37:0x00a5->B:50:0x00da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x0118  */
    /* JADX WARN: Code duplicated, block: B:70:0x013e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0149  */
    /* JADX WARN: Code duplicated, block: B:75:0x0156  */
    /* JADX WARN: Code duplicated, block: B:77:0x0160  */
    /* JADX WARN: Code duplicated, block: B:86:0x0179 A[LOOP:6: B:73:0x014a->B:86:0x0179, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x017c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x00e8 A[EDGE_INSN: B:97:0x00e8->B:53:0x00e8 BREAK  A[LOOP:3: B:37:0x00a5->B:50:0x00da], SYNTHETIC] */
    public final void ᛶᛴᛵᲁ() {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        int length;
        int i;
        long j4;
        int i2;
        int i3;
        long[] jArr2;
        long[] jArr3;
        int i4;
        int i5;
        int i6;
        ᲀᛱᛶ r1 = this.ᲁᲈᲁᛶ;
        if (r1 != null) {
            this.ᛶᛴᛵᲁ.removeCallbacks(r1);
            this.ᲁᲈᲁᛶ = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = this.ᲇᛸᛵᛶ;
        boolean z2 = z || this.ᛴᛱᛲᛵ;
        ᛲᛸᛱᲇ r7 = this.ᲈᛵᲇᛶ;
        ᛵᛸᛳᛷ r8 = this.ᲇᛲᛲᛳ;
        if (z) {
            this.ᲇᛸᛵᛶ = false;
            ᛸᛱᛴᛸ r3 = this.ᛸᛲᛵᲁ;
            Object[] objArr = r3.ᛶᛴᛵᲁ;
            int i7 = r3.ᲈᛵᲇᛶ;
            for (int i8 = 0; i8 < i7; i8++) {
                ((ᛷᛲᲁᛶ) objArr[i8]).ᲈᛵᲇᛶ();
            }
            long[] jArr4 = (long[]) r7.ᲇᛲᛲᛳ;
            int i9 = r7.ᲈᛵᲇᛶ;
            for (int i10 = 0; i10 < jArr4.length - 2 && i10 < i9; i10 += 3) {
                long j5 = jArr4[i10 + 2];
                if ((((int) (j5 >> 60)) & 1) != 0) {
                    long j6 = jArr4[i10];
                    long j7 = jArr4[i10 + 1];
                    if (r8.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(((int) j5) & 33554431) != null) {
                        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                        return;
                    }
                }
            }
            long[] jArr5 = (long[]) r7.ᲇᛲᛲᛳ;
            int i11 = r7.ᲈᛵᲇᛶ;
            for (int i12 = 0; i12 < jArr5.length - 2 && i12 < i11; i12 += 3) {
                int i13 = i12 + 2;
                jArr5[i13] = jArr5[i13] & (-1152921504606846977L);
            }
        }
        if (this.ᛴᛱᛲᛵ) {
            this.ᛴᛱᛲᛵ = false;
            ᛱᛲᛱᲀ r4 = r8.ᛶᛴᛵᲁ;
            c = 7;
            Object[] objArr2 = r4.ᲇᛲᛲᛳ;
            long[] jArr6 = r4.ᛶᛴᛵᲁ;
            j = 128;
            int length2 = jArr6.length - 2;
            if (length2 >= 0) {
                int i14 = 0;
                j2 = 255;
                while (true) {
                    long j8 = jArr6[i14];
                    j3 = -9187201950435737472L;
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i14 != length2) {
                            break;
                            break;
                        }
                        i14++;
                    } else {
                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                        for (int i16 = 0; i16 < i15; i16++) {
                            if ((j8 & 255) < 128 && objArr2[(i14 << 3) + i16] != null) {
                                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                return;
                            }
                            j8 >>= 8;
                        }
                        if (i15 != 8) {
                            break;
                        } else if (i14 != length2) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                }
            }
            if (z2) {
                r8.getClass();
            }
            if (this.ᛲᛲᛸᲈ) {
                this.ᛲᛲᛸᲈ = false;
                jArr2 = (long[]) r7.ᲇᛲᛲᛳ;
                int i17 = r7.ᲈᛵᲇᛶ;
                jArr3 = (long[]) r7.ᛸᛲᛵᲁ;
                i5 = 0;
                for (i4 = 0; i4 < jArr2.length - 2 && i5 < jArr3.length - 2 && i4 < i17; i4 += 3) {
                    i6 = i4 + 2;
                    if (jArr2[i6] != 1125899906842623L) {
                        jArr3[i5] = jArr2[i4];
                        jArr3[i5 + 1] = jArr2[i4 + 1];
                        jArr3[i5 + 2] = jArr2[i6];
                        i5 += 3;
                    }
                }
                r7.ᲈᛵᲇᛶ = i5;
                r7.ᲇᛲᛲᛳ = jArr3;
                r7.ᛸᛲᛵᲁ = jArr2;
            }
            r8.getClass();
            if (-1 <= jCurrentTimeMillis) {
                return;
            }
            ᛱᛲᛱᲀ r0 = r8.ᛶᛴᛵᲁ;
            Object[] objArr3 = r0.ᲇᛲᛲᛳ;
            jArr = r0.ᛶᛴᛵᲁ;
            length = jArr.length - 2;
            if (length >= 0) {
                return;
            }
            i = 0;
            while (true) {
                j4 = jArr[i];
                if ((((~j4) << c) & j4 & j3) != j3) {
                    i2 = 8 - ((~(i - length)) >>> 31);
                    for (i3 = 0; i3 < i2; i3++) {
                        if ((j4 & j2) >= j && objArr3[(i << 3) + i3] != null) {
                            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                            return;
                        }
                        j4 >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i != length) {
                    return;
                } else {
                    i++;
                }
            }
        } else {
            c = 7;
            j = 128;
        }
        j2 = 255;
        j3 = -9187201950435737472L;
        if (z2) {
            r8.getClass();
        }
        if (this.ᛲᛲᛸᲈ) {
            this.ᛲᛲᛸᲈ = false;
            jArr2 = (long[]) r7.ᲇᛲᛲᛳ;
            int i18 = r7.ᲈᛵᲇᛶ;
            jArr3 = (long[]) r7.ᛸᛲᛵᲁ;
            i5 = 0;
            while (i4 < jArr2.length - 2) {
                i6 = i4 + 2;
                if (jArr2[i6] != 1125899906842623L) {
                    jArr3[i5] = jArr2[i4];
                    jArr3[i5 + 1] = jArr2[i4 + 1];
                    jArr3[i5 + 2] = jArr2[i6];
                    i5 += 3;
                }
            }
            r7.ᲈᛵᲇᛶ = i5;
            r7.ᲇᛲᛲᛳ = jArr3;
            r7.ᛸᛲᛵᲁ = jArr2;
        }
        r8.getClass();
        if (-1 <= jCurrentTimeMillis) {
            return;
        }
        ᛱᛲᛱᲀ r2 = r8.ᛶᛴᛵᲁ;
        Object[] objArr4 = r2.ᲇᛲᛲᛳ;
        jArr = r2.ᛶᛴᛵᲁ;
        length = jArr.length - 2;
        if (length >= 0) {
            return;
        }
        i = 0;
        while (true) {
            j4 = jArr[i];
            if ((((~j4) << c) & j4 & j3) != j3) {
                i2 = 8 - ((~(i - length)) >>> 31);
                while (i3 < i2) {
                    if ((j4 & j2) >= j) {
                    }
                    j4 >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i != length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:33:0x0103  */
    public final void ᛸᛲᛵᲁ(ᲀᛷᲈᲁ r23) {
        boolean z;
        ᲀᛷᲈᲁ r2;
        int i;
        boolean z2 = true;
        r23.ᲁᲈᲁᛶ = true;
        ᛶᛸᲁᛳ r3 = r23.ᛶᲈᛸ;
        ᲈᲈᛱᛵ r5 = r23.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ;
        int i2 = r5.ᛶᛵ();
        float f = r5.ᲇᛱᲈᛵ();
        ᛱᲈᛲᲀ r7 = this.ᛷᲈᛸᲀ;
        r7.ᛶᛴᛵᲁ = 0.0f;
        r7.ᲈᛵᲇᛶ = 0.0f;
        r7.ᲇᛲᛲᛳ = i2;
        r7.ᛸᛲᛵᲁ = f;
        for (ᛴᛶᛴᲀ r4 = (ᛴᛶᛴᲀ) r3.ᛸᛳᛱᛷ; r4 != null; r4 = r4.ᛵᲇᛴᲇ) {
            ᲀᛷᲈᲁ r9 = r4.ᲁᛵᲀᛵ;
            if (r4 == ((ᛴᛶᛴᲀ) r9.ᛶᲈᛸ.ᛸᛳᛱᛷ) && !r9.ᲁᲈᲁᛶ) {
                long j = ᲈᛵᲇᛶ(r9);
                if (!ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(j, 9223372034707292159L)) {
                    r7.ᲇᛲᛲᛳ((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L));
                    break;
                }
            }
            ᛸᛸᛵᲁ r10 = r4.ᛴᛸᲁᛷ;
            if (r10 != null) {
                float[] fArr = ((ᛱᲀᛲᛱ) r10).ᲈᛵᲇᛶ();
                if (!ᛲᛸᛸᛲ.ᲁᛱᲇᛳ(fArr)) {
                    ᛱᛵᲀᛸ.ᛵᲇᛴᲇ(fArr, r7);
                }
            }
            long j2 = r4.ᛱᛸᛷᛸ;
            r7.ᲇᛲᛲᛳ((((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L));
        }
        int i3 = (int) r7.ᛶᛴᛵᲁ;
        int i4 = (int) r7.ᲈᛵᲇᛶ;
        int i5 = (int) r7.ᲇᛲᛲᛳ;
        int i6 = (int) r7.ᛸᛲᛵᲁ;
        int i7 = r23.ᛲᛲᛸᲈ;
        boolean z3 = r23.ᲁᲈᛳᛸ;
        r23.ᲁᲈᛳᛸ = true;
        ᛲᛸᛱᲇ r11 = this.ᲈᛵᲇᛶ;
        if (z3) {
            int i8 = i7 & 33554431;
            long[] jArr = (long[]) r11.ᲇᛲᛲᛳ;
            int i9 = r11.ᲈᛵᲇᛶ;
            int i10 = 0;
            while (true) {
                if (i10 >= jArr.length - 2 || i10 >= i9) {
                    z = z2;
                    r2 = r23.ᛸᛳᛶᲁ();
                    if (r2 != null) {
                        i = r2.ᛲᛲᛸᲈ;
                    } else {
                        i = -1;
                    }
                    r11.ᲈᛵᲇᛶ(i7, i3, i4, i5, i6, (544 & 32) != 0 ? -1 : i, r3.ᲇᛲᛲᛳ(1024), r3.ᲇᛲᛲᛳ(16), this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(i7), -1);
                } else {
                    int i11 = i10 + 2;
                    long j3 = jArr[i11];
                    z = z2;
                    if ((((int) j3) & 33554431) == i8) {
                        jArr[i10] = (((long) i3) << 32) | (((long) i4) & 4294967295L);
                        jArr[i10 + 1] = (((long) i5) << 32) | (((long) i6) & 4294967295L);
                        jArr[i11] = j3 | (((j3 >> 63) & 1) << 60);
                    } else {
                        i10 += 3;
                        z2 = z;
                    }
                }
            }
        } else {
            z = z2;
            r2 = r23.ᛸᛳᛶᲁ();
            if (r2 != null) {
                i = r2.ᛲᛲᛸᲈ;
            } else {
                i = -1;
            }
            r11.ᲈᛵᲇᛶ(i7, i3, i4, i5, i6, (544 & 32) != 0 ? -1 : i, r3.ᲇᛲᛲᛳ(1024), r3.ᲇᛲᛲᛳ(16), this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(i7), -1);
        }
        r23.ᛷᲈᛸᲀ = false;
        this.ᲇᛸᛵᛶ = z;
        ᛵᲈᛴᛳ r1 = r23.ᲈᛴᛱᲇ();
        Object[] objArr = r1.ᛴᛱᛲᛵ;
        int i12 = r1.ᲁᲈᲁᛶ;
        for (int i13 = 0; i13 < i12; i13++) {
            ᲀᛷᲈᲁ r6 = (ᲀᛷᲈᲁ) objArr[i13];
            if (r6.ᲀᲈᛳᲁ()) {
                ᛸᛲᛵᲁ(r6);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void ᛸᛳᛱᛷ() {
        boolean z = this.ᲁᲈᲁᛶ != null;
        this.ᲇᛲᛲᛳ.getClass();
        if (z) {
            return;
        }
        if (this.ᛸᛳᛱᛷ == -1 && z) {
            return;
        }
        ᲀᛱᛶ r0 = this.ᲁᲈᲁᛶ;
        ᲈᛲᛵᛷ r2 = this.ᛶᛴᛵᲁ;
        if (r0 != null) {
            r2.removeCallbacks(r0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jMax = Math.max(-1L, 16 + jCurrentTimeMillis);
        this.ᛸᛳᛱᛷ = jMax;
        ᲀᛱᛶ r1 = new ᲀᛱᛶ(this.ᲀᛵᛵᲁ, (byte) 1);
        r2.postDelayed(r1, jMax - jCurrentTimeMillis);
        this.ᲁᲈᲁᛶ = r1;
    }

    public final long ᲈᛵᲇᛶ(ᲀᛷᲈᲁ r9) {
        long j;
        int i = r9.ᛲᛲᛸᲈ & 33554431;
        ᛲᛸᛱᲇ r8 = this.ᲈᛵᲇᛶ;
        long[] jArr = (long[]) r8.ᲇᛲᛲᛳ;
        int i2 = r8.ᲈᛵᲇᛶ;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                j = Long.MAX_VALUE;
                break;
            }
            if ((((int) jArr[i3 + 2]) & 33554431) == i) {
                j = jArr[i3];
                break;
            }
            i3 += 3;
        }
        if (j == Long.MAX_VALUE) {
            return 9223372034707292159L;
        }
        return (((long) ((int) (j >> 32))) << 32) | (((long) ((int) j)) & 4294967295L);
    }
}
