package yyds;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛳᛳᛵ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;
    public int ᛷᲈᛸᲀ;
    public boolean ᲀᛵᛵᲁ;
    public ᲇᛷᛵᛴ ᲇᛲᛲᛳ;
    public Object ᲈᛵᲇᛶ;
    public int ᛸᛲᛵᲁ = -1;
    public final ᛴᲀᛶᛷ ᲇᛸᛵᛶ = ᛱᛵᲀᛸ.ᛶᛲᲁᲀ();
    public final ᛴᲀᛶᛷ ᛴᛱᛲᛵ = new ᛴᲀᛶᛷ();
    public final ᛷᛲᛱᲇ ᛲᛲᛸᲈ = new ᛷᛲᛱᲇ();
    public final ᛵᲈᛴᛳ ᲁᲈᲁᛶ = new ᛵᲈᛴᛳ(new ᛱᛸᲇᛱ[16]);
    public final ᛴᛴᛸᛷ ᛸᛳᛱᛷ = new ᛴᛴᛸᛷ(this, (byte) 1);
    public final ᛴᲀᛶᛷ ᲁᲈᛳᛸ = ᛱᛵᲀᛸ.ᛶᛲᲁᲀ();
    public final HashMap ᛶᛲᲁᲀ = new HashMap();

    public ᲁᛳᛳᛵ(ᲀᛸᲁᛱ r2) {
        this.ᛶᛴᛵᲁ = r2;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x028d A[DONT_INVERT, PHI: r21
  0x028d: PHI (r21v12 boolean) = (r21v11 boolean), (r21v13 boolean) binds: [B:113:0x0264, B:121:0x028b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x028f A[LOOP:6: B:112:0x025a->B:123:0x028f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:189:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:227:0x0493 A[EDGE_INSN: B:227:0x0493->B:228:0x0494 BREAK  A[LOOP:20: B:212:0x0453->B:224:0x0489], PHI: r2
  0x0493: PHI (r2v8 boolean) = (r2v2 boolean), (r2v2 boolean), (r2v12 boolean) binds: [B:206:0x043e, B:210:0x044f, B:225:0x048c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:233:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:258:0x0500 A[DONT_INVERT, PHI: r0
  0x0500: PHI (r0v8 boolean) = (r0v7 boolean), (r0v9 boolean) binds: [B:249:0x04d6, B:257:0x04fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:259:0x0502 A[LOOP:14: B:248:0x04cc->B:259:0x0502, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:301:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:323:0x0297 A[EDGE_INSN: B:323:0x0297->B:125:0x0297 BREAK  A[LOOP:6: B:112:0x025a->B:123:0x028f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x0218 A[EDGE_INSN: B:328:0x0218->B:96:0x0218 BREAK  A[LOOP:8: B:82:0x01d8->B:93:0x020c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x0509 A[EDGE_INSN: B:342:0x0509->B:261:0x0509 BREAK  A[LOOP:14: B:248:0x04cc->B:259:0x0502], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x020a A[DONT_INVERT, PHI: r21
  0x020a: PHI (r21v19 boolean) = (r21v18 boolean), (r21v20 boolean) binds: [B:83:0x01e2, B:91:0x0208] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x020c A[Catch: all -> 0x022e, LOOP:8: B:82:0x01d8->B:93:0x020c, LOOP_END, TryCatch #2 {all -> 0x022e, blocks: (B:24:0x0072, B:26:0x0078, B:28:0x007c, B:31:0x0091, B:33:0x00a1, B:35:0x00ab, B:37:0x00b1, B:39:0x00d2, B:41:0x00d8, B:43:0x00dc, B:46:0x00f0, B:48:0x0100, B:50:0x010a, B:52:0x0110, B:54:0x0120, B:60:0x0132, B:66:0x0166, B:61:0x013d, B:62:0x014b, B:72:0x018e, B:73:0x01a0, B:75:0x01c0, B:77:0x01c6, B:79:0x01ca, B:82:0x01d8, B:84:0x01e4, B:86:0x01f0, B:88:0x01f6, B:89:0x0200, B:93:0x020c, B:94:0x020f, B:95:0x0215), top: B:309:0x0072 }] */
    public final boolean ᛶᛴᛵᲁ(Set set) throws Throwable {
        char c;
        long j;
        boolean z;
        Iterator it;
        ᲁᛳᛳᛵ r8;
        int i;
        ᲁᛳᛳᛵ r9;
        boolean z2;
        boolean z3;
        Object[] objArr;
        Iterator it2;
        int i2;
        Object[] objArr2;
        long j2;
        boolean z4;
        int i3;
        int i4;
        Object[] objArr3;
        ᲇᛷᛵᛴ r2;
        long[] jArr;
        Object[] objArr4;
        int i5;
        long[] jArr2;
        Object[] objArr5;
        int i6;
        int i7;
        long j3;
        int i8;
        int i9;
        Object obj;
        Object[] objArr6;
        int i10;
        long j4;
        Object[] objArr7;
        int i11;
        int i12;
        Object obj2;
        Object[] objArr8;
        Object[] objArr9;
        ᲁᛳᛳᛵ r1 = this;
        boolean z5 = set instanceof ᲀᛱᛵᛳ;
        ᛵᲈᛴᛳ r3 = r1.ᲁᲈᲁᛶ;
        ᛴᲀᛶᛷ r15 = r1.ᲁᲈᛳᛸ;
        HashMap map = r1.ᛶᛲᲁᲀ;
        ᛴᲀᛶᛷ r5 = r1.ᲇᛸᛵᛶ;
        ᛷᛲᛱᲇ r6 = r1.ᛲᛲᛸᲈ;
        if (z5) {
            ᛷᛲᛱᲇ r0 = ((ᲀᛱᛵᛳ) set).ᛴᛱᛲᛵ;
            Object[] objArr10 = r0.ᲈᛵᲇᛶ;
            long[] jArr3 = r0.ᛶᛴᛵᲁ;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i13 = 0;
                c = 7;
                z = false;
                j = -9187201950435737472L;
                while (true) {
                    long j5 = jArr3[i13];
                    int i14 = 8;
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i15 = 8 - ((~(i13 - length)) >>> 31);
                        int i16 = 0;
                        while (i16 < i15) {
                            if ((j5 & 255) < 128) {
                                Object obj3 = objArr10[(i13 << 3) + i16];
                                if (obj3 instanceof ᛶᛴᛸᲈ) {
                                    jArr2 = jArr3;
                                    if (!((ᛶᛴᛸᲈ) obj3).ᲇᛸᛵᛶ(2)) {
                                    }
                                    j5 = j3 >> 8;
                                    i16 = i9 + 1;
                                    jArr3 = jArr2;
                                    i14 = 8;
                                    objArr10 = objArr5;
                                    length = i6;
                                    i13 = i7;
                                    i15 = i8;
                                } else {
                                    jArr2 = jArr3;
                                }
                                if (r1.ᲀᛵᛵᲁ || !r15.ᲇᛲᛲᛳ(obj3)) {
                                    objArr5 = objArr10;
                                    i6 = length;
                                    i7 = i13;
                                    j3 = j5;
                                    i8 = i15;
                                    i9 = i16;
                                    obj = obj3;
                                } else {
                                    r1.ᲀᛵᛵᲁ = true;
                                    try {
                                        Object obj4 = r15.ᛲᛲᛸᲈ(obj3);
                                        if (obj4 != null) {
                                            if (obj4 instanceof ᛷᛲᛱᲇ) {
                                                ᛷᛲᛱᲇ r4 = (ᛷᛲᛱᲇ) obj4;
                                                Object[] objArr11 = r4.ᲈᛵᲇᛶ;
                                                long[] jArr4 = r4.ᛶᛴᛵᲁ;
                                                objArr5 = objArr10;
                                                int length2 = jArr4.length - 2;
                                                if (length2 >= 0) {
                                                    j3 = j5;
                                                    int i17 = 0;
                                                    Object[] objArr12 = objArr11;
                                                    while (true) {
                                                        long j6 = jArr4[i17];
                                                        i6 = length;
                                                        i7 = i13;
                                                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i18 = 8 - ((~(i17 - length2)) >>> 31);
                                                            int i19 = 0;
                                                            while (i19 < i18) {
                                                                if ((j6 & 255) < 128) {
                                                                    i10 = i19;
                                                                    ᛱᛸᲇᛱ r10 = (ᛱᛸᲇᛱ) objArr12[(i17 << 3) + i19];
                                                                    j4 = j6;
                                                                    Object obj5 = map.get(r10);
                                                                    r10.getClass();
                                                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r10.ᲁᲈᲁᛶ().ᛴᛱᛲᛵ, obj5)) {
                                                                        objArr7 = objArr12;
                                                                        i11 = i15;
                                                                        i12 = i16;
                                                                        obj2 = obj3;
                                                                        r3.ᲈᛵᲇᛶ(r10);
                                                                    } else {
                                                                        Object obj6 = r5.ᛲᛲᛸᲈ(r10);
                                                                        if (obj6 != null) {
                                                                            if (obj6 instanceof ᛷᛲᛱᲇ) {
                                                                                ᛷᛲᛱᲇ r11 = (ᛷᛲᛱᲇ) obj6;
                                                                                Object[] objArr13 = r11.ᲈᛵᲇᛶ;
                                                                                long[] jArr5 = r11.ᛶᛴᛵᲁ;
                                                                                int length3 = jArr5.length - 2;
                                                                                if (length3 >= 0) {
                                                                                    objArr7 = objArr12;
                                                                                    i11 = i15;
                                                                                    int i20 = 0;
                                                                                    while (true) {
                                                                                        long j7 = jArr5[i20];
                                                                                        i12 = i16;
                                                                                        obj2 = obj3;
                                                                                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                            int i21 = 8 - ((~(i20 - length3)) >>> 31);
                                                                                            int i22 = 0;
                                                                                            while (i22 < i21) {
                                                                                                if ((j7 & 255) < 128) {
                                                                                                    objArr9 = objArr13;
                                                                                                    r6.ᛶᛴᛵᲁ(objArr9[(i20 << 3) + i22]);
                                                                                                    z = true;
                                                                                                } else {
                                                                                                    objArr9 = objArr13;
                                                                                                }
                                                                                                j7 >>= i14;
                                                                                                i22++;
                                                                                                objArr13 = objArr9;
                                                                                            }
                                                                                            objArr8 = objArr13;
                                                                                            if (i21 != i14) {
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            objArr8 = objArr13;
                                                                                        }
                                                                                        if (i20 == length3) {
                                                                                            break;
                                                                                        }
                                                                                        i20++;
                                                                                        i16 = i12;
                                                                                        obj3 = obj2;
                                                                                        objArr13 = objArr8;
                                                                                        i14 = 8;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                objArr7 = objArr12;
                                                                                i11 = i15;
                                                                                i12 = i16;
                                                                                obj2 = obj3;
                                                                                r6.ᛶᛴᛵᲁ(obj6);
                                                                                z = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    i19 = i10 + 1;
                                                                    i14 = 8;
                                                                    j6 = j4 >> 8;
                                                                    i15 = i11;
                                                                    objArr12 = objArr7;
                                                                    i16 = i12;
                                                                    obj3 = obj2;
                                                                } else {
                                                                    i10 = i19;
                                                                    j4 = j6;
                                                                }
                                                                objArr7 = objArr12;
                                                                i11 = i15;
                                                                i12 = i16;
                                                                obj2 = obj3;
                                                                i19 = i10 + 1;
                                                                i14 = 8;
                                                                j6 = j4 >> 8;
                                                                i15 = i11;
                                                                objArr12 = objArr7;
                                                                i16 = i12;
                                                                obj3 = obj2;
                                                            }
                                                            objArr6 = objArr12;
                                                            i8 = i15;
                                                            i9 = i16;
                                                            obj = obj3;
                                                            if (i18 != i14) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr6 = objArr12;
                                                            i8 = i15;
                                                            i9 = i16;
                                                            obj = obj3;
                                                        }
                                                        if (i17 == length2) {
                                                            break;
                                                        }
                                                        i17++;
                                                        length = i6;
                                                        i13 = i7;
                                                        i15 = i8;
                                                        objArr12 = objArr6;
                                                        i16 = i9;
                                                        obj3 = obj;
                                                        i14 = 8;
                                                    }
                                                }
                                            } else {
                                                objArr5 = objArr10;
                                                i6 = length;
                                                i7 = i13;
                                                j3 = j5;
                                                i8 = i15;
                                                i9 = i16;
                                                obj = obj3;
                                                ᛱᛸᲇᛱ r7 = (ᛱᛸᲇᛱ) obj4;
                                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7.ᲁᲈᲁᛶ().ᛴᛱᛲᛵ, map.get(r7))) {
                                                    r3.ᲈᛵᲇᛶ(r7);
                                                } else {
                                                    Object obj7 = r5.ᛲᛲᛸᲈ(r7);
                                                    if (obj7 != null) {
                                                        if (obj7 instanceof ᛷᛲᛱᲇ) {
                                                            ᛷᛲᛱᲇ r12 = (ᛷᛲᛱᲇ) obj7;
                                                            Object[] objArr14 = r12.ᲈᛵᲇᛶ;
                                                            long[] jArr6 = r12.ᛶᛴᛵᲁ;
                                                            int length4 = jArr6.length - 2;
                                                            if (length4 >= 0) {
                                                                int i23 = 0;
                                                                while (true) {
                                                                    long j8 = jArr6[i23];
                                                                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                        if (i23 != length4) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i23++;
                                                                    } else {
                                                                        int i24 = 8 - ((~(i23 - length4)) >>> 31);
                                                                        for (int i25 = 0; i25 < i24; i25++) {
                                                                            if ((j8 & 255) < 128) {
                                                                                r6.ᛶᛴᛵᲁ(objArr14[(i23 << 3) + i25]);
                                                                                z = true;
                                                                            }
                                                                            j8 >>= 8;
                                                                        }
                                                                        if (i24 != 8) {
                                                                            break;
                                                                        }
                                                                        if (i23 != length4) {
                                                                            break;
                                                                        }
                                                                        i23++;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            r6.ᛶᛴᛵᲁ(obj7);
                                                            z = true;
                                                        }
                                                    }
                                                }
                                            }
                                            r1.ᲀᛵᛵᲁ = false;
                                        } else {
                                            objArr5 = objArr10;
                                        }
                                        i6 = length;
                                        i7 = i13;
                                        j3 = j5;
                                        i8 = i15;
                                        i9 = i16;
                                        obj = obj3;
                                        r1.ᲀᛵᛵᲁ = false;
                                    } catch (Throwable th) {
                                        r1.ᲀᛵᛵᲁ = false;
                                        throw th;
                                    }
                                }
                                Object obj8 = r5.ᛲᛲᛸᲈ(obj);
                                if (obj8 != null) {
                                    if (obj8 instanceof ᛷᛲᛱᲇ) {
                                        ᛷᛲᛱᲇ r13 = (ᛷᛲᛱᲇ) obj8;
                                        Object[] objArr15 = r13.ᲈᛵᲇᛶ;
                                        long[] jArr7 = r13.ᛶᛴᛵᲁ;
                                        int length5 = jArr7.length - 2;
                                        if (length5 >= 0) {
                                            int i26 = 0;
                                            while (true) {
                                                long j9 = jArr7[i26];
                                                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i26 != length5) {
                                                        break;
                                                        break;
                                                    }
                                                    i26++;
                                                } else {
                                                    int i27 = 8 - ((~(i26 - length5)) >>> 31);
                                                    long j10 = j9;
                                                    for (int i28 = 0; i28 < i27; i28++) {
                                                        if ((j10 & 255) < 128) {
                                                            r6.ᛶᛴᛵᲁ(objArr15[(i26 << 3) + i28]);
                                                            z = true;
                                                        }
                                                        j10 >>= 8;
                                                    }
                                                    if (i27 != 8) {
                                                        break;
                                                    }
                                                    if (i26 != length5) {
                                                        break;
                                                    }
                                                    i26++;
                                                }
                                            }
                                        }
                                    } else {
                                        r6.ᛶᛴᛵᲁ(obj8);
                                        z = true;
                                    }
                                }
                                j5 = j3 >> 8;
                                i16 = i9 + 1;
                                jArr3 = jArr2;
                                i14 = 8;
                                objArr10 = objArr5;
                                length = i6;
                                i13 = i7;
                                i15 = i8;
                            } else {
                                jArr2 = jArr3;
                            }
                            objArr5 = objArr10;
                            i6 = length;
                            i7 = i13;
                            j3 = j5;
                            i8 = i15;
                            i9 = i16;
                            j5 = j3 >> 8;
                            i16 = i9 + 1;
                            jArr3 = jArr2;
                            i14 = 8;
                            objArr10 = objArr5;
                            length = i6;
                            i13 = i7;
                            i15 = i8;
                        }
                        jArr = jArr3;
                        objArr4 = objArr10;
                        int i29 = length;
                        int i30 = i13;
                        if (i15 != i14) {
                            break;
                        }
                        length = i29;
                        i5 = i30;
                    } else {
                        jArr = jArr3;
                        objArr4 = objArr10;
                        i5 = i13;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i13 = i5 + 1;
                    jArr3 = jArr;
                    objArr10 = objArr4;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                z = false;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            Iterator it3 = set.iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                Object next = it3.next();
                if (!(next instanceof ᛶᛴᛸᲈ) || ((ᛶᛴᛸᲈ) next).ᲇᛸᛵᛶ(2)) {
                    if (r1.ᲀᛵᛵᲁ || !r15.ᲇᛲᛲᛳ(next)) {
                        it = it3;
                        r8 = r1;
                        i = 0;
                    } else {
                        r1.ᲀᛵᛵᲁ = true;
                        try {
                            Object obj9 = r15.ᛲᛲᛸᲈ(next);
                            if (obj9 != null) {
                                try {
                                    if (obj9 instanceof ᛷᛲᛱᲇ) {
                                        ᛷᛲᛱᲇ r14 = (ᛷᛲᛱᲇ) obj9;
                                        Object[] objArr16 = r14.ᲈᛵᲇᛶ;
                                        long[] jArr8 = r14.ᛶᛴᛵᲁ;
                                        int length6 = jArr8.length - 2;
                                        if (length6 >= 0) {
                                            boolean z7 = z6;
                                            int i31 = 0;
                                            while (true) {
                                                long j11 = jArr8[i31];
                                                long[] jArr9 = jArr8;
                                                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i32 = 8 - ((~(i31 - length6)) >>> 31);
                                                    int i33 = 0;
                                                    while (i33 < i32) {
                                                        if ((j11 & 255) < 128) {
                                                            it2 = it3;
                                                            ᛱᛸᲇᛱ r16 = (ᛱᛸᲇᛱ) objArr16[(i31 << 3) + i33];
                                                            i2 = i33;
                                                            Object obj10 = map.get(r16);
                                                            r16.getClass();
                                                            objArr2 = objArr16;
                                                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r16.ᲁᲈᲁᛶ().ᛴᛱᛲᛵ, obj10)) {
                                                                j2 = j11;
                                                                r3.ᲈᛵᲇᛶ(r16);
                                                            } else {
                                                                Object obj11 = r5.ᛲᛲᛸᲈ(r16);
                                                                if (obj11 == null) {
                                                                    j2 = j11;
                                                                    z4 = z7;
                                                                    break;
                                                                }
                                                                if (obj11 instanceof ᛷᛲᛱᲇ) {
                                                                    ᛷᛲᛱᲇ r17 = (ᛷᛲᛱᲇ) obj11;
                                                                    Object[] objArr17 = r17.ᲈᛵᲇᛶ;
                                                                    long[] jArr10 = r17.ᛶᛴᛵᲁ;
                                                                    int length7 = jArr10.length - 2;
                                                                    if (length7 >= 0) {
                                                                        boolean z8 = z7;
                                                                        j2 = j11;
                                                                        int i34 = 0;
                                                                        while (true) {
                                                                            long j12 = jArr10[i34];
                                                                            long[] jArr11 = jArr10;
                                                                            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                int i35 = 8 - ((~(i34 - length7)) >>> 31);
                                                                                for (int i36 = 0; i36 < i35; i36++) {
                                                                                    if ((j12 & 255) < 128) {
                                                                                        r6.ᛶᛴᛵᲁ(objArr17[(i34 << 3) + i36]);
                                                                                        z8 = true;
                                                                                    }
                                                                                    j12 >>= 8;
                                                                                }
                                                                                if (i35 != 8) {
                                                                                    z4 = z8;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            if (i34 != length7) {
                                                                                i34++;
                                                                                jArr10 = jArr11;
                                                                            } else {
                                                                                z7 = z8;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        j2 = j11;
                                                                    }
                                                                    z4 = z7;
                                                                    break;
                                                                } else {
                                                                    j2 = j11;
                                                                    r6.ᛶᛴᛵᲁ(obj11);
                                                                    z4 = true;
                                                                }
                                                                z7 = z4;
                                                            }
                                                        } else {
                                                            it2 = it3;
                                                            i2 = i33;
                                                            objArr2 = objArr16;
                                                            j2 = j11;
                                                        }
                                                        j11 = j2 >> 8;
                                                        i33 = i2 + 1;
                                                        objArr16 = objArr2;
                                                        it3 = it2;
                                                    }
                                                    it = it3;
                                                    objArr = objArr16;
                                                    if (i32 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    it = it3;
                                                    objArr = objArr16;
                                                }
                                                if (i31 == length6) {
                                                    break;
                                                }
                                                i31++;
                                                it3 = it;
                                                jArr8 = jArr9;
                                                objArr16 = objArr;
                                            }
                                            z6 = z7;
                                        } else {
                                            it = it3;
                                        }
                                    } else {
                                        it = it3;
                                        ᛱᛸᲇᛱ r18 = (ᛱᛸᲇᛱ) obj9;
                                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r18.ᲁᲈᲁᛶ().ᛴᛱᛲᛵ, map.get(r18))) {
                                            r3.ᲈᛵᲇᛶ(r18);
                                        } else {
                                            Object obj12 = r5.ᛲᛲᛸᲈ(r18);
                                            if (obj12 == null) {
                                                z3 = z6;
                                                break;
                                            }
                                            if (obj12 instanceof ᛷᛲᛱᲇ) {
                                                ᛷᛲᛱᲇ r19 = (ᛷᛲᛱᲇ) obj12;
                                                Object[] objArr18 = r19.ᲈᛵᲇᛶ;
                                                long[] jArr12 = r19.ᛶᛴᛵᲁ;
                                                int length8 = jArr12.length - 2;
                                                if (length8 < 0) {
                                                    z3 = z6;
                                                    break;
                                                }
                                                boolean z9 = z6;
                                                int i37 = 0;
                                                while (true) {
                                                    long j13 = jArr12[i37];
                                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i38 = 8 - ((~(i37 - length8)) >>> 31);
                                                        long j14 = j13;
                                                        for (int i39 = 0; i39 < i38; i39++) {
                                                            if ((j14 & 255) < 128) {
                                                                r6.ᛶᛴᛵᲁ(objArr18[(i37 << 3) + i39]);
                                                                z9 = true;
                                                            }
                                                            j14 >>= 8;
                                                        }
                                                        if (i38 != 8) {
                                                            z3 = z9;
                                                            break;
                                                        }
                                                    }
                                                    if (i37 == length8) {
                                                        z6 = z9;
                                                        z3 = z6;
                                                        break;
                                                    }
                                                    i37++;
                                                }
                                            } else {
                                                r6.ᛶᛴᛵᲁ(obj12);
                                                z3 = true;
                                            }
                                            z6 = z3;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    z2 = false;
                                    r9 = this;
                                    r9.ᲀᛵᛵᲁ = z2;
                                    throw th;
                                }
                            } else {
                                it = it3;
                            }
                            i = 0;
                            r8 = this;
                            r8.ᲀᛵᛵᲁ = false;
                        } catch (Throwable th3) {
                            th = th3;
                            r9 = r1;
                            z2 = false;
                        }
                    }
                    boolean z10 = z6;
                    Object obj13 = r5.ᛲᛲᛸᲈ(next);
                    if (obj13 != null) {
                        if (obj13 instanceof ᛷᛲᛱᲇ) {
                            ᛷᛲᛱᲇ r20 = (ᛷᛲᛱᲇ) obj13;
                            Object[] objArr19 = r20.ᲈᛵᲇᛶ;
                            long[] jArr13 = r20.ᛶᛴᛵᲁ;
                            int length9 = jArr13.length - 2;
                            if (length9 >= 0) {
                                int i40 = i;
                                while (true) {
                                    long j15 = jArr13[i40];
                                    if ((((~j15) << 7) & j15 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i40 != length9) {
                                            break;
                                            break;
                                        }
                                        i40++;
                                    } else {
                                        int i41 = 8 - ((~(i40 - length9)) >>> 31);
                                        long j16 = j15;
                                        for (int i42 = i; i42 < i41; i42++) {
                                            if ((j16 & 255) < 128) {
                                                r6.ᛶᛴᛵᲁ(objArr19[(i40 << 3) + i42]);
                                                z10 = true;
                                            }
                                            j16 >>= 8;
                                        }
                                        if (i41 != 8) {
                                            break;
                                        }
                                        if (i40 != length9) {
                                            break;
                                        }
                                        i40++;
                                    }
                                }
                            }
                        } else {
                            r6.ᛶᛴᛵᲁ(obj13);
                            z10 = true;
                        }
                    }
                    z6 = z10;
                } else {
                    it = it3;
                    r8 = r1;
                }
                it3 = it;
                r1 = r8;
            }
            z = z6;
        }
        ᲁᛳᛳᛵ r21 = r1;
        int i43 = 0;
        if (!r21.ᲀᛵᛵᲁ && (i3 = r3.ᲁᲈᲁᛶ) != 0) {
            Object[] objArr20 = r3.ᛴᛱᛲᛵ;
            int i44 = 0;
            while (i44 < i3) {
                ᛱᛸᲇᛱ r22 = (ᛱᛸᲇᛱ) objArr20[i44];
                int iHashCode = Long.hashCode(ᛲᲁᲈᲇ.ᲁᲈᲁᛶ().ᛲᛲᛸᲈ());
                Object obj14 = r5.ᛲᛲᛸᲈ(r22);
                if (obj14 != null) {
                    boolean z11 = obj14 instanceof ᛷᛲᛱᲇ;
                    ᛴᲀᛶᛷ r110 = r21.ᛴᛱᛲᛵ;
                    if (z11) {
                        ᛷᛲᛱᲇ r23 = (ᛷᛲᛱᲇ) obj14;
                        Object[] objArr21 = r23.ᲈᛵᲇᛶ;
                        long[] jArr14 = r23.ᛶᛴᛵᲁ;
                        int length10 = jArr14.length - 2;
                        if (length10 >= 0) {
                            int i45 = i43;
                            while (true) {
                                long j17 = jArr14[i45];
                                objArr3 = objArr20;
                                if ((((~j17) << c) & j17 & j) != j) {
                                    int i46 = 8 - ((~(i45 - length10)) >>> 31);
                                    int i47 = 0;
                                    while (i47 < i46) {
                                        if ((j17 & 255) < 128) {
                                            Object obj15 = objArr21[(i45 << 3) + i47];
                                            ᲇᛷᛵᛴ r28 = (ᲇᛷᛵᛴ) r110.ᛲᛲᛸᲈ(obj15);
                                            if (r28 == null) {
                                                r2 = new ᲇᛷᛵᛴ();
                                                r110.ᲁᲈᛳᛸ(obj15, r2);
                                            } else {
                                                r2 = r28;
                                            }
                                            r21.ᲈᛵᲇᛶ(r22, iHashCode, obj15, r2);
                                        }
                                        j17 >>= 8;
                                        i47++;
                                        i3 = i3;
                                    }
                                    i4 = i3;
                                    if (i46 != 8) {
                                        break;
                                    }
                                } else {
                                    i4 = i3;
                                }
                                if (i45 == length10) {
                                    break;
                                }
                                i45++;
                                objArr20 = objArr3;
                                i3 = i4;
                            }
                        } else {
                            i4 = i3;
                            objArr3 = objArr20;
                        }
                    } else {
                        i4 = i3;
                        objArr3 = objArr20;
                        ᲇᛷᛵᛴ r24 = (ᲇᛷᛵᛴ) r110.ᛲᛲᛸᲈ(obj14);
                        if (r24 == null) {
                            r24 = new ᲇᛷᛵᛴ();
                            r110.ᲁᲈᛳᛸ(obj14, r24);
                        }
                        r21.ᲈᛵᲇᛶ(r22, iHashCode, obj14, r24);
                    }
                } else {
                    i4 = i3;
                    objArr3 = objArr20;
                }
                i44++;
                objArr20 = objArr3;
                i3 = i4;
                i43 = 0;
            }
            r3.ᛲᛲᛸᲈ();
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c8  */
    public final void ᲇᛲᛲᛳ() {
        long[] jArr;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        boolean z;
        Object obj;
        long j3;
        Object obj2;
        ᛴᲀᛶᛷ r1 = this.ᛴᛱᛲᛵ;
        long[] jArr3 = r1.ᛶᛴᛵᲁ;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j4 = jArr3[i2];
            char c2 = 7;
            long j5 = -9187201950435737472L;
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((j4 & 255) < 128) {
                        int i6 = (i2 << 3) + i5;
                        c = c2;
                        Object obj3 = r1.ᲈᛵᲇᛶ[i6];
                        j2 = j5;
                        ᲇᛷᛵᛴ r11 = (ᲇᛷᛵᛴ) r1.ᲇᛲᛲᛳ[i6];
                        boolean z2 = ((ᛱᛱᲇᛸ) obj3).ᲈᛶᛱᛳ();
                        if (z2) {
                            jArr2 = jArr3;
                            j = j4;
                            z = z2;
                        } else {
                            Object[] objArr = r11.ᲈᛵᲇᛶ;
                            int[] iArr = r11.ᲇᛲᛲᛳ;
                            long[] jArr4 = r11.ᛶᛴᛵᲁ;
                            int i7 = i3;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                jArr2 = jArr3;
                                j = j4;
                                int i8 = 0;
                                while (true) {
                                    long j6 = jArr4[i8];
                                    long[] jArr5 = jArr4;
                                    z = z2;
                                    if ((((~j6) << c) & j6 & j2) != j2) {
                                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                        int i10 = 0;
                                        while (i10 < i9) {
                                            if ((j6 & 255) < 128) {
                                                int i11 = (i8 << 3) + i10;
                                                j3 = j6;
                                                Object obj4 = objArr[i11];
                                                int i12 = iArr[i11];
                                                ᛴᲀᛶᛷ r7 = this.ᲇᛸᛵᛶ;
                                                ᛱᛵᲀᛸ.ᛳᲈᲁᛲ(r7, obj4, obj3);
                                                obj2 = obj3;
                                                if ((obj4 instanceof ᛱᛸᲇᛱ) && !r7.ᲇᛲᛲᛳ(obj4)) {
                                                    ᛱᛵᲀᛸ.ᛲᲀᛳᛶ(this.ᲁᲈᛳᛸ, obj4);
                                                    this.ᛶᛲᲁᲀ.remove(obj4);
                                                }
                                            } else {
                                                j3 = j6;
                                                obj2 = obj3;
                                            }
                                            j6 = j3 >> i7;
                                            i10++;
                                            obj3 = obj2;
                                        }
                                        obj = obj3;
                                        if (i9 != i7) {
                                            break;
                                        }
                                    } else {
                                        obj = obj3;
                                    }
                                    if (i8 == length2) {
                                        break;
                                    }
                                    i8++;
                                    z2 = z;
                                    jArr4 = jArr5;
                                    obj3 = obj;
                                    i7 = 8;
                                }
                            } else {
                                jArr2 = jArr3;
                                j = j4;
                                z = z2;
                            }
                        }
                        if (!z) {
                            r1.ᛷᲈᛸᲀ(i6);
                        }
                        i = 8;
                    } else {
                        jArr2 = jArr3;
                        j = j4;
                        c = c2;
                        j2 = j5;
                        i = i3;
                    }
                    i5++;
                    i3 = i;
                    j4 = j >> i;
                    c2 = c;
                    j5 = j2;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i4 != i3) {
                    return;
                }
            } else {
                jArr = jArr3;
            }
            if (i2 == length) {
                return;
            }
            i2++;
            jArr3 = jArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x008b A[LOOP:0: B:14:0x0046->B:27:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x008e A[EDGE_INSN: B:36:0x008e->B:28:0x008e BREAK  A[LOOP:0: B:14:0x0046->B:27:0x008b], SYNTHETIC] */
    public final void ᲈᛵᲇᛶ(Object obj, int i, Object obj2, ᲇᛷᛵᛴ r24) {
        int i2;
        if (this.ᛷᲈᛸᲀ <= 0) {
            int i3 = r24.ᲈᛵᲇᛶ(obj);
            if (i3 < 0) {
                i3 = ~i3;
                i2 = -1;
            } else {
                i2 = r24.ᲇᛲᛲᛳ[i3];
            }
            r24.ᲈᛵᲇᛶ[i3] = obj;
            r24.ᲇᛲᛲᛳ[i3] = i;
            if ((obj instanceof ᛱᛸᲇᛱ) && i2 != i) {
                ᲁᛱᲀᛴ r2 = ((ᛱᛸᲇᛱ) obj).ᲁᲈᲁᛶ();
                this.ᛶᛲᲁᲀ.put(obj, r2.ᛴᛱᛲᛵ);
                ᲇᛷᛵᛴ r3 = r2.ᲇᛸᛵᛶ;
                ᛴᲀᛶᛷ r4 = this.ᲁᲈᛳᛸ;
                ᛱᛵᲀᛸ.ᛲᲀᛳᛶ(r4, obj);
                Object[] objArr = r3.ᲈᛵᲇᛶ;
                long[] jArr = r3.ᛶᛴᛵᲁ;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((j & 255) < 128) {
                                    ᛵᛶᛷᲀ r9 = (ᛵᛶᛷᲀ) objArr[(i4 << 3) + i6];
                                    if (r9 instanceof ᛶᛴᛸᲈ) {
                                        ((ᛶᛴᛸᲈ) r9).ᛴᛱᛲᛵ(2);
                                    }
                                    ᛱᛵᲀᛸ.ᛲᛲᛸᲈ(r4, r9, obj);
                                }
                                j >>= 8;
                            }
                            if (i5 != 8) {
                                break;
                            } else if (i4 != length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
            }
            if (i2 == -1) {
                if (obj instanceof ᛶᛴᛸᲈ) {
                    ((ᛶᛴᛸᲈ) obj).ᛴᛱᛲᛵ(2);
                }
                ᛱᛵᲀᛸ.ᛲᛲᛸᲈ(this.ᲇᛸᛵᛶ, obj, obj2);
            }
        }
    }
}
