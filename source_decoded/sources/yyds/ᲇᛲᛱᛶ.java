package yyds;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex (restored from inlined class) */
public final /* synthetic */ class ᲇᛲᛱᛶ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᛷᛲᛱᲇ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛴᛸᛸᛱ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛷᛲᛱᲇ ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛷᛲᛱᲇ ᛷᲈᛸᲀ;
    public final /* synthetic */ ArrayList ᛸᛳᛱᛷ;
    public final /* synthetic */ ArrayList ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲀᛱᛵᛳ ᲁᛱᲇᛳ;
    public final /* synthetic */ ArrayList ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛷᛲᛱᲇ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲇᛲᛱᛶ(ᛴᛸᛸᛱ r1, ᛷᛲᛱᲇ r2, ᛷᛲᛱᲇ r3, ArrayList arrayList, ArrayList arrayList2, ᛷᛲᛱᲇ r6, ArrayList arrayList3, ᛷᛲᛱᲇ r8, ᲀᛱᛵᛳ r9) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = arrayList;
        this.ᲀᛵᛵᲁ = arrayList2;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = arrayList3;
        this.ᛶᛲᲁᲀ = r8;
        this.ᲁᛱᲇᛳ = r9;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01d8 A[LOOP:2: B:104:0x019b->B:115:0x01d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:258:0x01df A[EDGE_INSN: B:258:0x01df->B:116:0x01df BREAK  A[LOOP:2: B:104:0x019b->B:115:0x01d8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0171 A[EDGE_INSN: B:263:0x0171->B:89:0x0171 BREAK  A[LOOP:4: B:71:0x012c->B:87:0x0168], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0168 A[LOOP:4: B:71:0x012c->B:87:0x0168, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [int] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList] */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        boolean z;
        ᛲᛱᛴᲀ r23;
        Object[] objArr;
        boolean z2;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛴᛸᛸᛱ r2 = this.ᛴᛱᛲᛵ;
        ᛷᛲᛱᲇ r8 = this.ᛲᛲᛸᲈ;
        ᛷᛲᛱᲇ r9 = this.ᲁᲈᲁᛶ;
        ArrayList arrayList = this.ᛸᛳᛱᛷ;
        ArrayList arrayList2 = this.ᲀᛵᛵᲁ;
        ᛷᛲᛱᲇ r6 = this.ᛷᲈᛸᲀ;
        ?? r5 = this.ᲁᲈᛳᛸ;
        ᛷᛲᛱᲇ r7 = this.ᛶᛲᲁᲀ;
        ᲀᛱᛵᛳ r0 = this.ᲁᛱᲇᛳ;
        long jLongValue = ((Long) obj).longValue();
        ᛶᛵᲇᛴ r12 = ᛴᛸᛸᛱ.ᲇᲈᛷᲈ;
        synchronized (r2.ᲇᛲᛲᛳ) {
            z = r2.ᲈᛴᛱᲇ();
        }
        boolean z3 = false;
        if (z) {
            Trace.beginSection("Recomposer:animation");
            try {
                ((ᛲᛷᛷᲈ) r2.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ).ᲇᛲᛲᛳ(new ᛸᲇᲈᛶ(jLongValue));
                synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                    ᛷᛲᛱᲇ r11 = ᛲᲁᲈᲇ.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ;
                    z2 = r11 != null && r11.ᲁᲈᲁᛶ();
                }
                if (z2) {
                    ᛲᲁᲈᲇ.ᲇᛲᛲᛳ();
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        Trace.beginSection("Recomposer:recompose");
        try {
            r2.ᛶᲈᛸ();
            synchronized (r2.ᲇᛲᛲᛳ) {
                ᛵᲈᛴᛳ r13 = r2.ᛸᛳᛱᛷ;
                Object[] objArr2 = r13.ᛴᛱᛲᛵ;
                int i = r13.ᲁᲈᲁᛶ;
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add((ᲇᛸᲇᛶ) objArr2[i2]);
                }
                r2.ᛸᛳᛱᛷ.ᛲᛲᛸᲈ();
            }
            r8.ᲈᛵᲇᛶ();
            r9.ᲈᛵᲇᛶ();
            while (true) {
                if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                    break;
                }
                r23 = r1;
                try {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ᲇᛸᲇᛶ r14 = (ᲇᛸᲇᛶ) arrayList.get(i3);
                        ᲇᛸᲇᛶ r15 = r2.ᲇᛵᲀᛷ(r14, r8);
                        if (r15 != null) {
                            r5.add(r15);
                        }
                        r9.ᛶᛴᛵᲁ(r14);
                    }
                    arrayList.clear();
                    if (r8.ᲁᲈᲁᛶ() || r2.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ != 0) {
                        synchronized (r2.ᲇᛲᛲᛳ) {
                            List list = r2.ᛲᲀᛳᛶ();
                            int size2 = list.size();
                            for (int i4 = 0; i4 < size2; i4++) {
                                ᲇᛸᲇᛶ r16 = (ᲇᛸᲇᛶ) list.get(i4);
                                if (!r9.ᲇᛲᛲᛳ(r16) && r16.ᛵᲇᛴᲇ(r0)) {
                                    arrayList.add(r16);
                                }
                            }
                            ᛵᲈᛴᛳ r17 = r2.ᛸᛳᛱᛷ;
                            int i5 = r17.ᲁᲈᲁᛶ;
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                objArr = r17.ᛴᛱᛲᛵ;
                                if (i6 >= i5) {
                                    break;
                                }
                                ᲇᛸᲇᛶ r18 = (ᲇᛸᲇᛶ) objArr[i6];
                                if (!r9.ᲇᛲᛲᛳ(r18) && !arrayList.contains(r18)) {
                                    arrayList.add(r18);
                                    i7++;
                                } else if (i7 > 0) {
                                    Object[] objArr3 = r17.ᛴᛱᛲᛵ;
                                    objArr3[i6 - i7] = objArr3[i6];
                                }
                                i6++;
                            }
                            int i8 = i5 - i7;
                            Arrays.fill(objArr, i8, i5, (Object) null);
                            r17.ᲁᲈᲁᛶ = i8;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        try {
                            ᛴᛴᛱᛷ.ᛸᛳᛶᲁ(arrayList2, r2);
                            while (!arrayList2.isEmpty()) {
                                List list2 = r2.ᛱᛸᛷᛸ(arrayList2, r8);
                                r6.getClass();
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    r6.ᛸᛳᛱᛷ(it.next());
                                }
                                ᛴᛴᛱᛷ.ᛸᛳᛶᲁ(arrayList2, r2);
                            }
                        } catch (Throwable th2) {
                            r2.ᲀᲈᛳᲁ(th2, null);
                            ᛴᛴᛱᛷ.ᛵᛷᛶ(r2, arrayList, arrayList2, r5, r6, r7, r8, r9);
                        }
                    }
                    r1 = r23;
                    z3 = false;
                } catch (Throwable th3) {
                    try {
                        r2.ᲀᲈᛳᲁ(th3, null);
                        ᛴᛴᛱᛷ.ᛵᛷᛶ(r2, arrayList, arrayList2, r5, r6, r7, r8, r9);
                        arrayList.clear();
                    } catch (Throwable th4) {
                        arrayList.clear();
                        throw th4;
                    }
                }
                Trace.endSection();
                return r23;
            }
            ᛷᛳᲇᛲ r3 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
            ᛷᛳᲇᛲ r19 = r3 instanceof ᛷᲁᛷᛳ ? new ᲁᛵᲇᛸ((ᛷᲁᛷᛳ) r3, null, null, true, false) : new ᛴᛳᛱᲈ(r3, null, true, z3);
            try {
                ᛷᛳᲇᛲ r10 = r19.ᲀᛵᛵᲁ();
                try {
                    if (!r5.isEmpty()) {
                        try {
                            int size3 = r5.size();
                            for (?? r110 = z3; r110 < size3; r110++) {
                                r7.ᛶᛴᛵᲁ((ᲇᛸᲇᛶ) r5.get(r110));
                            }
                            int size4 = r5.size();
                            for (?? r111 = z3; r111 < size4; r111++) {
                                ((ᲇᛸᲇᛶ) r5.get(r111)).ᛸᛲᛵᲁ();
                            }
                            r5.clear();
                        } catch (Throwable th5) {
                            try {
                                r2.ᲀᲈᛳᲁ(th5, null);
                                ᛴᛴᛱᛷ.ᛵᛷᛶ(r2, arrayList, arrayList2, r5, r6, r7, r8, r9);
                                r5.clear();
                                ᛷᛳᲇᛲ.ᛵᛷᛶ(r10);
                                r19.ᲇᛲᛲᛳ();
                                Trace.endSection();
                                return r1;
                            } catch (Throwable th6) {
                                r5.clear();
                                throw th6;
                            }
                        }
                    }
                    if (r6.ᲁᲈᲁᛶ()) {
                        try {
                            r7.ᲀᛵᛵᲁ(r6);
                            Object[] objArr4 = r6.ᲈᛵᲇᛶ;
                            long[] jArr = r6.ᛶᛴᛵᲁ;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i9 = 0;
                                while (true) {
                                    long j = jArr[i9];
                                    Object[] objArr5 = objArr4;
                                    r23 = r1;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i9 != length) {
                                            break;
                                            break;
                                        }
                                        i9++;
                                        r1 = r23;
                                        objArr4 = objArr5;
                                    } else {
                                        int i10 = 8 - ((~(i9 - length)) >>> 31);
                                        for (int i11 = 0; i11 < i10; i11++) {
                                            if ((j & 255) < 128) {
                                                try {
                                                    ((ᲇᛸᲇᛶ) objArr5[(i9 << 3) + i11]).ᛴᛱᛲᛵ();
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    try {
                                                        r2.ᲀᲈᛳᲁ(th, null);
                                                        ᛴᛴᛱᛷ.ᛵᛷᛶ(r2, arrayList, arrayList2, r5, r6, r7, r8, r9);
                                                        r6.ᲈᛵᲇᛶ();
                                                        ᛷᛳᲇᛲ.ᛵᛷᛶ(r10);
                                                        r19.ᲇᛲᛲᛳ();
                                                        Trace.endSection();
                                                        return r23;
                                                    } catch (Throwable th8) {
                                                        r6.ᲈᛵᲇᛶ();
                                                        throw th8;
                                                    }
                                                }
                                            }
                                            j >>= 8;
                                        }
                                        if (i10 != 8) {
                                            break;
                                        }
                                        if (i9 != length) {
                                            break;
                                        }
                                        i9++;
                                        r1 = r23;
                                        objArr4 = objArr5;
                                    }
                                }
                            } else {
                                r23 = r1;
                            }
                            r6.ᲈᛵᲇᛶ();
                        } catch (Throwable th9) {
                            th = th9;
                            r23 = r1;
                        }
                    } else {
                        r23 = r1;
                    }
                    if (r7.ᲁᲈᲁᛶ()) {
                        try {
                            Object[] objArr6 = r7.ᲈᛵᲇᛶ;
                            long[] jArr2 = r7.ᛶᛴᛵᲁ;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j2 = jArr2[i12];
                                    Object[] objArr7 = objArr6;
                                    long[] jArr3 = jArr2;
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length2) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                        objArr6 = objArr7;
                                        jArr2 = jArr3;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j2 & 255) < 128) {
                                                ((ᲇᛸᲇᛶ) objArr7[(i12 << 3) + i14]).ᛲᛲᛸᲈ();
                                            }
                                            j2 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        }
                                        if (i12 != length2) {
                                            break;
                                        }
                                        i12++;
                                        objArr6 = objArr7;
                                        jArr2 = jArr3;
                                    }
                                }
                            }
                            r7.ᲈᛵᲇᛶ();
                        } catch (Throwable th10) {
                            try {
                                r2.ᲀᲈᛳᲁ(th10, null);
                                ᛴᛴᛱᛷ.ᛵᛷᛶ(r2, arrayList, arrayList2, r5, r6, r7, r8, r9);
                                r7.ᲈᛵᲇᛶ();
                                ᛷᛳᲇᛲ.ᛵᛷᛶ(r10);
                                r19.ᲇᛲᛲᛳ();
                                Trace.endSection();
                                return r23;
                            } catch (Throwable th11) {
                                r7.ᲈᛵᲇᛶ();
                                throw th11;
                            }
                        }
                    }
                    ᛷᛳᲇᛲ.ᛵᛷᛶ(r10);
                    r19.ᲇᛲᛲᛳ();
                    synchronized (r2.ᲇᛲᛲᛳ) {
                        if (r2.ᛸᛴᲈᛳ() != null) {
                            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("unexpected to get continuation here");
                        }
                    }
                    ᛲᲁᲈᲇ.ᲁᲈᲁᛶ().ᛶᛲᲁᲀ();
                    r9.ᲈᛵᲇᛶ();
                    r8.ᲈᛵᲇᛶ();
                    r2.ᛵᛷᛶ = null;
                    Trace.endSection();
                    return r23;
                } catch (Throwable th12) {
                    ᛷᛳᲇᛲ.ᛵᛷᛶ(r10);
                    throw th12;
                }
            } catch (Throwable th13) {
                r19.ᲇᛲᛲᛳ();
                throw th13;
            }
        } catch (Throwable th14) {
            Trace.endSection();
            throw th14;
        }
    }
}
