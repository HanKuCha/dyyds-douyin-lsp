package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛱᲀᛴ extends ᛶᛶᛶᲁ {
    public static final Object ᲁᲈᲁᛶ = new Object();
    public int ᛲᛲᛸᲈ;
    public Object ᛴᛱᛲᛵ;
    public int ᛸᛲᛵᲁ;
    public long ᲇᛲᛲᛳ;
    public ᲇᛷᛵᛴ ᲇᛸᛵᛶ;

    public ᲁᛱᲀᛴ(long j) {
        super(j);
        this.ᲇᛸᛵᛶ = ᲁᲀᲇᲀ.ᛶᛴᛵᲁ;
        this.ᛴᛱᛲᛵ = ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛶᛶᛶᲁ
    public final void ᛶᛴᛵᲁ(ᛶᛶᛶᲁ r2) {
        ᲁᛱᲀᛴ r3 = (ᲁᛱᲀᛴ) r2;
        this.ᲇᛸᛵᛶ = r3.ᲇᛸᛵᛶ;
        this.ᛴᛱᛲᛵ = r3.ᛴᛱᛲᛵ;
        this.ᛲᛲᛸᲈ = r3.ᛲᛲᛸᲈ;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d6 A[PHI: r11
  0x00d6: PHI (r11v1 int) = (r11v0 int), (r11v2 int) binds: [B:30:0x00a9, B:38:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9 A[Catch: all -> 0x014f, LOOP:3: B:29:0x009c->B:42:0x00d9, LOOP_END, TryCatch #1 {all -> 0x014f, blocks: (B:12:0x0025, B:15:0x0032, B:17:0x0041, B:19:0x004f, B:21:0x0059, B:24:0x0076, B:26:0x007a, B:29:0x009c, B:31:0x00ab, B:33:0x00b5, B:35:0x00bb, B:36:0x00cb, B:45:0x00f3, B:42:0x00d9, B:44:0x00e3), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3 A[EDGE_INSN: B:82:0x00f3->B:45:0x00f3 BREAK  A[LOOP:3: B:29:0x009c->B:42:0x00d9], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [yyds.ᲁᛱᲀᛴ] */
    /* JADX WARN: Type inference failed for: r13v5, types: [yyds.ᛶᛶᛶᲁ] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object, yyds.ᛶᛶᛶᲁ] */
    /* JADX WARN: Type inference failed for: r18v3, types: [int] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [int] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    public final int ᛸᛲᛵᲁ(ᛱᛸᲇᛱ r31, ᛷᛳᲇᛲ r32) {
        ᲇᛷᛵᛴ r2;
        int iIdentityHashCode;
        long[] jArr;
        int i;
        Object[] objArr;
        long[] jArr2;
        ?? r25;
        Object[] objArr2;
        long j;
        long j2;
        int i2;
        ?? r26;
        ?? r13;
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            r2 = this.ᲇᛸᛵᛶ;
        }
        int i3 = 7;
        if (r2.ᲇᛸᛵᛶ == 0) {
            return 7;
        }
        ᛵᲈᛴᛳ r1 = ᲈᛲᛴᛸ.ᛶᛴᛵᲁ();
        Object[] objArr3 = r1.ᛴᛱᛲᛵ;
        int i4 = r1.ᲁᲈᲁᛶ;
        boolean z = false;
        for (int i5 = 0; i5 < i4; i5++) {
            ((ᛴᛴᛸᛷ) objArr3[i5]).ᲈᛵᲇᛶ();
        }
        try {
            Object[] objArr4 = r2.ᲈᛵᲇᛶ;
            int[] iArr = r2.ᲇᛲᛲᛳ;
            long[] jArr3 = r2.ᛶᛴᛵᲁ;
            int length = jArr3.length - 2;
            if (length < 0) {
                iIdentityHashCode = i3;
                break;
            }
            iIdentityHashCode = 7;
            int i6 = 0;
            while (true) {
                long j3 = jArr3[i6];
                long j4 = -9187201950435737472L;
                if ((((~j3) << i3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8;
                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                    i = i3;
                    ?? r3 = z;
                    while (r3 < i8) {
                        if ((j3 & 255) < 128) {
                            ?? r18 = (i6 << 3) + r3;
                            j2 = j4;
                            ᛵᛶᛷᲀ r15 = (ᛵᛶᛷᲀ) objArr4[r18];
                            int i9 = i7;
                            if (iArr[r18] != 1) {
                                jArr2 = jArr3;
                                r25 = r3;
                                objArr2 = objArr4;
                                j = j3;
                            } else {
                                if (r15 instanceof ᛱᛸᲇᛱ) {
                                    ᛱᛸᲇᛱ r16 = (ᛱᛸᲇᛱ) r15;
                                    r13 = r16.ᛲᛲᛸᲈ((ᲁᛱᲀᛴ) ᛲᲁᲈᲇ.ᛲᛲᛸᲈ(r16.ᲁᲈᲁᛶ, r32), r32, z, r16.ᛲᛲᛸᲈ);
                                    ᲇᛷᛵᛴ r14 = r13.ᲇᛸᛵᛶ;
                                    Object[] objArr5 = r14.ᲈᛵᲇᛶ;
                                    long[] jArr4 = r14.ᛶᛴᛵᲁ;
                                    int length2 = jArr4.length - 2;
                                    jArr2 = jArr3;
                                    r26 = r3;
                                    objArr2 = objArr4;
                                    if (length2 >= 0) {
                                        int i10 = 0;
                                        while (true) {
                                            long j5 = jArr4[i10];
                                            j = j3;
                                            int iIdentityHashCode2 = iIdentityHashCode;
                                            if ((((~j5) << i) & j5 & j2) != j2) {
                                                int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                for (int i12 = 0; i12 < i11; i12++) {
                                                    if ((j5 & 255) < 128) {
                                                        iIdentityHashCode2 = (iIdentityHashCode2 * 31) + System.identityHashCode((ᛵᛶᛷᲀ) objArr5[(i10 << 3) + i12]);
                                                    }
                                                    j5 >>= i9;
                                                }
                                                if (i11 != i9) {
                                                    iIdentityHashCode = iIdentityHashCode2;
                                                    break;
                                                }
                                                iIdentityHashCode = iIdentityHashCode2;
                                                if (i10 != length2) {
                                                    break;
                                                }
                                                i10++;
                                                j3 = j;
                                                i9 = 8;
                                            } else {
                                                iIdentityHashCode = iIdentityHashCode2;
                                                if (i10 != length2) {
                                                    break;
                                                    break;
                                                }
                                                i10++;
                                                j3 = j;
                                                i9 = 8;
                                            }
                                        }
                                    } else {
                                        j = j3;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    r26 = r3;
                                    objArr2 = objArr4;
                                    j = j3;
                                    r13 = ᛲᲁᲈᲇ.ᛲᛲᛸᲈ(r15.ᛶᛴᛵᲁ(), r32);
                                }
                                iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(r13)) * 31) + Long.hashCode(r13.ᛶᛴᛵᲁ);
                                r25 = r26;
                            }
                            i2 = 8;
                        } else {
                            jArr2 = jArr3;
                            r25 = r3;
                            objArr2 = objArr4;
                            j = j3;
                            j2 = j4;
                            i2 = i7;
                        }
                        j3 = j >> i2;
                        i7 = i2;
                        j4 = j2;
                        objArr4 = objArr2;
                        z = false;
                        r3 = r25 + 1;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    objArr = objArr4;
                    if (i8 != i7) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    i = i3;
                    objArr = objArr4;
                }
                if (i6 == length) {
                    i3 = iIdentityHashCode;
                    iIdentityHashCode = i3;
                    break;
                }
                i6++;
                i3 = i;
                jArr3 = jArr;
                objArr4 = objArr;
                z = false;
            }
            Object[] objArr6 = r1.ᛴᛱᛲᛵ;
            int i13 = r1.ᲁᲈᲁᛶ;
            for (int i14 = 0; i14 < i13; i14++) {
                ((ᛴᛴᛸᛷ) objArr6[i14]).ᛶᛴᛵᲁ();
            }
            return iIdentityHashCode;
        } catch (Throwable th) {
            Object[] objArr7 = r1.ᛴᛱᛲᛵ;
            int i15 = r1.ᲁᲈᲁᛶ;
            for (int i16 = 0; i16 < i15; i16++) {
                ((ᛴᛴᛸᛷ) objArr7[i16]).ᛶᛴᛵᲁ();
            }
            throw th;
        }
    }

    public final boolean ᲇᛲᛲᛳ(ᛱᛸᲇᛱ r7, ᛷᛳᲇᛲ r8) {
        boolean z;
        boolean z2;
        Object obj = ᛲᲁᲈᲇ.ᲇᛲᛲᛳ;
        synchronized (obj) {
            z = true;
            z2 = (this.ᲇᛲᛲᛳ == r8.ᛲᛲᛸᲈ() && this.ᛸᛲᛵᲁ == r8.ᲁᲈᲁᛶ()) ? false : true;
        }
        if (this.ᛴᛱᛲᛵ == ᲁᲈᲁᛶ || (z2 && this.ᛲᛲᛸᲈ != ᛸᛲᛵᲁ(r7, r8))) {
            z = false;
        }
        if (!z || !z2) {
            return z;
        }
        synchronized (obj) {
            this.ᲇᛲᛲᛳ = r8.ᛲᛲᛸᲈ();
            this.ᛸᛲᛵᲁ = r8.ᲁᲈᲁᛶ();
        }
        return z;
    }
}
