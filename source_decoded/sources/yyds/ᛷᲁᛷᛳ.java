package yyds;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛷᲁᛷᛳ extends ᛷᛳᲇᛲ {
    public static final int[] ᲁᛱᲇᛳ = new int[0];
    public int ᛲᛲᛸᲈ;
    public final ᲀᛸᲁᛱ ᛴᛱᛲᛵ;
    public boolean ᛶᛲᲁᲀ;
    public int[] ᛷᲈᛸᲀ;
    public ArrayList ᛸᛳᛱᛷ;
    public ᛶᛳᛶᛳ ᲀᛵᛵᲁ;
    public int ᲁᲈᛳᛸ;
    public ᛷᛲᛱᲇ ᲁᲈᲁᛶ;
    public final ᲀᛸᲁᛱ ᲇᛸᛵᛶ;

    public ᛷᲁᛷᛳ(long j, ᛶᛳᛶᛳ r3, ᲀᛸᲁᛱ r4, ᲀᛸᲁᛱ r5) {
        super(j, r3);
        this.ᲇᛸᛵᛶ = r4;
        this.ᛴᛱᛲᛵ = r5;
        this.ᲀᛵᛵᲁ = ᛶᛳᛶᛳ.ᲀᛵᛵᲁ;
        this.ᛷᲈᛸᲀ = ᲁᛱᲇᛳ;
        this.ᲁᲈᛳᛸ = 1;
    }

    public final void ᛲᲀᛳᛶ(long j) {
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            this.ᲀᛵᛵᲁ = this.ᲀᛵᛵᲁ.ᲇᛸᛵᛶ(j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x016f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0194  */
    /* JADX WARN: Code duplicated, block: B:78:0x019b A[LOOP:3: B:77:0x0199->B:78:0x019b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:85:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final ᛷᛴᛱᲀ ᛳᲈᲁᛲ(long j, ᛷᛲᛱᲇ r30, HashMap map, ᛶᛳᛶᛳ r32) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size;
        int i;
        ArrayList arrayList4;
        int size2;
        int i2;
        ᛵᛶᛷᲀ r7;
        ᛶᛶᛶᲁ r6;
        ᛶᛳᛶᛳ r25;
        Object[] objArr;
        long[] jArr;
        ᛶᛳᛶᛳ r26;
        Object[] objArr2;
        long[] jArr2;
        int i3;
        long j2;
        ᛶᛶᛶᲁ r13;
        ᛶᛶᛶᲁ r8;
        ᛶᛳᛶᛳ r5 = ᛸᛲᛵᲁ().ᲇᛸᛵᛶ(ᛲᛲᛸᲈ()).ᛸᛲᛵᲁ(this.ᲀᛵᛵᲁ);
        Object[] objArr3 = r30.ᲈᛵᲇᛶ;
        long[] jArr3 = r30.ᛶᛴᛵᲁ;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i4 = 0;
            arrayList3 = null;
            arrayList2 = null;
            while (true) {
                long j3 = jArr3[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            ᛵᛶᛷᲀ r9 = (ᛵᛶᛷᲀ) objArr3[(i4 << 3) + i6];
                            jArr2 = jArr3;
                            ᛶᛶᛶᲁ r10 = r9.ᛶᛴᛵᲁ();
                            i3 = i6;
                            ArrayList arrayList5 = arrayList3;
                            ᛶᛶᛶᲁ r12 = ᛲᲁᲈᲇ.ᛸᛳᛶᲁ(r10, j, r32);
                            ArrayList arrayList6 = arrayList2;
                            j2 = j3;
                            if (r12 == null || (r13 = ᛲᲁᲈᲇ.ᛸᛳᛶᲁ(r10, ᛲᛲᛸᲈ(), r5)) == null || r13.ᛶᛴᛵᲁ == 1 || r12.equals(r13)) {
                                r26 = r5;
                            } else {
                                r26 = r5;
                                ᛶᛶᛶᲁ r11 = ᛲᲁᲈᲇ.ᛸᛳᛶᲁ(r10, ᛲᛲᛸᲈ(), ᛸᛲᛵᲁ());
                                if (r11 == null) {
                                    ᛲᲁᲈᲇ.ᛵᛷᛶ();
                                    throw null;
                                }
                                if (map == null || (r8 = (ᛶᛶᛶᲁ) map.get(r12)) == null) {
                                    r8 = r9.ᲈᛵᲇᛶ(r13, r12, r11);
                                }
                                if (r8 == null) {
                                    return new ᛱᛳᲁᛸ(this);
                                }
                                if (!r8.equals(r11)) {
                                    if (r8.equals(r12)) {
                                        ArrayList arrayList7 = arrayList5 == null ? new ArrayList() : arrayList5;
                                        arrayList7.add(new ᲇᲀᛶᛲ(r9, r12.ᲈᛵᲇᛶ(ᛲᛲᛸᲈ())));
                                        arrayList2 = arrayList6 == null ? new ArrayList() : arrayList6;
                                        arrayList2.add(r9);
                                        arrayList3 = arrayList7;
                                    } else {
                                        arrayList3 = arrayList5 == null ? new ArrayList() : arrayList5;
                                        arrayList3.add(!r8.equals(r13) ? new ᲇᲀᛶᛲ(r9, r8) : new ᲇᲀᛶᛲ(r9, r13.ᲈᛵᲇᛶ(ᛲᛲᛸᲈ())));
                                    }
                                }
                                arrayList2 = arrayList6;
                            }
                            arrayList3 = arrayList5;
                            arrayList2 = arrayList6;
                        } else {
                            r26 = r5;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i3 = i6;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i6 = i3 + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        r5 = r26;
                    }
                    r25 = r5;
                    objArr = objArr3;
                    jArr = jArr3;
                    arrayList3 = arrayList3;
                    arrayList2 = arrayList2;
                    if (i5 != 8) {
                        break;
                    }
                } else {
                    r25 = r5;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i4 != length) {
                    i4++;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    r5 = r25;
                } else {
                    arrayList = arrayList3;
                }
            }
            if (arrayList3 != null) {
                ᛸᛴᲈᛳ();
                size2 = arrayList3.size();
                for (i2 = 0; i2 < size2; i2++) {
                    ᲇᲀᛶᛲ r14 = (ᲇᲀᛶᛲ) arrayList3.get(i2);
                    r7 = (ᛵᛶᛷᲀ) r14.ᛴᛱᛲᛵ;
                    r6 = (ᛶᛶᛶᲁ) r14.ᛲᛲᛸᲈ;
                    r6.ᛶᛴᛵᲁ = j;
                    synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                        r6.ᲈᛵᲇᛶ = r7.ᛶᛴᛵᲁ();
                        r7.ᲇᛲᛲᛳ(r6);
                    }
                }
            }
            if (arrayList2 != null) {
                size = arrayList2.size();
                for (i = 0; i < size; i++) {
                    r30.ᛷᲈᛸᲀ((ᛵᛶᛷᲀ) arrayList2.get(i));
                }
                arrayList4 = this.ᛸᛳᛱᛷ;
                if (arrayList4 != null) {
                    arrayList2 = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(arrayList4, arrayList2);
                }
                this.ᛸᛳᛱᛷ = arrayList2;
            }
            return ᲇᛳᛲᛳ.ᛲᛲᛸᲈ;
        }
        arrayList = null;
        arrayList2 = null;
        arrayList3 = arrayList;
        if (arrayList3 != null) {
            ᛸᛴᲈᛳ();
            size2 = arrayList3.size();
            while (i2 < size2) {
                ᲇᲀᛶᛲ r15 = (ᲇᲀᛶᛲ) arrayList3.get(i2);
                r7 = (ᛵᛶᛷᲀ) r15.ᛴᛱᛲᛵ;
                r6 = (ᛶᛶᛶᲁ) r15.ᛲᛲᛸᲈ;
                r6.ᛶᛴᛵᲁ = j;
                synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                    r6.ᲈᛵᲇᛶ = r7.ᛶᛴᛵᲁ();
                    r7.ᲇᛲᛲᛳ(r6);
                }
            }
        }
        if (arrayList2 != null) {
            size = arrayList2.size();
            while (i < size) {
                r30.ᛷᲈᛸᲀ((ᛵᛶᛷᲀ) arrayList2.get(i));
            }
            arrayList4 = this.ᛸᛳᛱᛷ;
            if (arrayList4 != null) {
                arrayList2 = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(arrayList4, arrayList2);
            }
            this.ᛸᛳᛱᛷ = arrayList2;
        }
        return ᲇᛳᛲᛳ.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public ᛷᛳᲇᛲ ᛵᲇᛴᲇ(ᲀᛸᲁᛱ r12) {
        ᲁᛱᲀᛱ r3;
        if (this.ᲇᛲᛲᛳ) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("Cannot use a disposed snapshot");
        }
        if (this.ᛶᛲᲁᲀ && this.ᛸᛲᛵᲁ < 0) {
            ᛲᲇᛵᲇ.ᲈᛵᲇᛶ("Unsupported operation on a disposed or applied snapshot");
        }
        long j = ᛲᛲᛸᲈ();
        ᛲᲀᛳᛶ(ᛲᛲᛸᲈ());
        Object obj = ᛲᲁᲈᲇ.ᲇᛲᛲᛳ;
        synchronized (obj) {
            long j2 = ᛲᲁᲈᲇ.ᲇᛸᛵᛶ;
            ᛲᲁᲈᲇ.ᲇᛸᛵᛶ = j2 + 1;
            ᛲᲁᲈᲇ.ᛸᛲᛵᲁ = ᛲᲁᲈᲇ.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(j2);
            r3 = new ᲁᛱᲀᛱ(j2, ᛲᲁᲈᲇ.ᛶᛴᛵᲁ(ᛸᛲᛵᲁ(), j + 1, j2), ᛲᲁᲈᲇ.ᛸᛳᛱᛷ(r12, ᲇᛸᛵᛶ(), true), this);
        }
        if (this.ᛶᛲᲁᲀ || this.ᲇᛲᛲᛳ) {
            return r3;
        }
        long j3 = ᛲᛲᛸᲈ();
        synchronized (obj) {
            long j4 = ᛲᲁᲈᲇ.ᲇᛸᛵᛶ;
            ᛲᲁᲈᲇ.ᲇᛸᛵᛶ = j4 + 1;
            ᲁᛵᲀᛵ(j4);
            ᛲᲁᲈᲇ.ᛸᛲᛵᲁ = ᛲᲁᲈᲇ.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(ᛲᛲᛸᲈ());
        }
        ᛸᛳᛶᲁ(ᛲᲁᲈᲇ.ᛶᛴᛵᲁ(ᛸᛲᛵᲁ(), j3 + 1, ᛲᛲᛸᲈ()));
        return r3;
    }

    public ᛷᛲᛱᲇ ᛶᛱᛳᛸ() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public void ᛶᛲᲁᲀ() {
        if (this.ᛶᛲᲁᲀ || this.ᲇᛲᛲᛳ) {
            return;
        }
        ᛸᛴᲈᛳ();
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public void ᛷᲈᛸᲀ() {
        this.ᲁᲈᛳᛸ++;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public ᲀᛸᲁᛱ ᛸᛳᛱᛷ() {
        return this.ᛴᛱᛲᛵ;
    }

    public final void ᛸᛴᲈᛳ() {
        ᛲᲀᛳᛶ(ᛲᛲᛸᲈ());
        if (this.ᛶᛲᲁᲀ || this.ᲇᛲᛲᛳ) {
            return;
        }
        long j = ᛲᛲᛸᲈ();
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            long j2 = ᛲᲁᲈᲇ.ᲇᛸᛵᛶ;
            ᛲᲁᲈᲇ.ᲇᛸᛵᛶ = j2 + 1;
            ᲁᛵᲀᛵ(j2);
            ᛲᲁᲈᲇ.ᛸᛲᛵᲁ = ᛲᲁᲈᲇ.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(ᛲᛲᛸᲈ());
        }
        ᛸᛳᛶᲁ(ᛲᲁᲈᲇ.ᛶᛴᛵᲁ(ᛸᛲᛵᲁ(), j + 1, ᛲᛲᛸᲈ()));
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public void ᲁᛱᲇᛳ(ᛵᛶᛷᲀ r2) {
        ᛷᛲᛱᲇ r0 = ᛶᛱᛳᛸ();
        if (r0 == null) {
            int i = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
            r0 = new ᛷᛲᛱᲇ();
            ᲁᛵᛵᛶ(r0);
        }
        r0.ᛶᛴᛵᲁ(r2);
    }

    public void ᲁᛵᛵᛶ(ᛷᛲᛱᲇ r1) {
        this.ᲁᲈᲁᛶ = r1;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x008d A[LOOP:0: B:17:0x0038->B:34:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x0090 A[EDGE_INSN: B:38:0x0090->B:35:0x0090 BREAK  A[LOOP:0: B:17:0x0038->B:34:0x008d], SYNTHETIC] */
    @Override // yyds.ᛷᛳᲇᛲ
    public void ᲁᲈᛳᛸ() {
        if (this.ᲁᲈᛳᛸ <= 0) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("no pending nested snapshots");
        }
        int i = this.ᲁᲈᛳᛸ - 1;
        this.ᲁᲈᛳᛸ = i;
        if (i != 0 || this.ᛶᛲᲁᲀ) {
            return;
        }
        ᛷᛲᛱᲇ r1 = ᛶᛱᛳᛸ();
        if (r1 != null) {
            if (this.ᛶᛲᲁᲀ) {
                ᛲᲇᛵᲇ.ᲈᛵᲇᛶ("Unsupported operation on a snapshot that has been applied");
            }
            ᲁᛵᛵᛶ(null);
            long j = ᛲᛲᛸᲈ();
            Object[] objArr = r1.ᲈᛵᲇᛶ;
            long[] jArr = r1.ᛶᛴᛵᲁ;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j2) < 128) {
                                for (ᛶᛶᛶᲁ r13 = ((ᛵᛶᛷᲀ) objArr[(i2 << 3) + i4]).ᛶᛴᛵᲁ(); r13 != null; r13 = r13.ᲈᛵᲇᛶ) {
                                    long j3 = r13.ᛶᛴᛵᲁ;
                                    if (j3 == j || ᲈᛴᛱᛵ.ᲀᛱᛶ(this.ᲀᛵᛵᲁ, Long.valueOf(j3))) {
                                        ᛳᛵᲀᛸ r6 = ᛲᲁᲈᲇ.ᛶᛴᛵᲁ;
                                        r13.ᛶᛴᛵᲁ = 0L;
                                    }
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public int ᲁᲈᲁᛶ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public void ᲇᛲᛲᛳ() {
        if (this.ᲇᛲᛲᛳ) {
            return;
        }
        this.ᲇᛲᛲᛳ = true;
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            ᛲᛴᲁᛷ();
        }
        ᲁᲈᛳᛸ();
    }

    public ᛷᲁᛷᛳ ᲇᲀᛴᛸ(ᲀᛸᲁᛱ r12, ᲀᛸᲁᛱ r13) {
        ᲁᲈᲁᛵ r2;
        if (this.ᲇᛲᛲᛳ) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("Cannot use a disposed snapshot");
        }
        if (this.ᛶᛲᲁᲀ && this.ᛸᛲᛵᲁ < 0) {
            ᛲᲇᛵᲇ.ᲈᛵᲇᛶ("Unsupported operation on a disposed or applied snapshot");
        }
        ᛲᲀᛳᛶ(ᛲᛲᛸᲈ());
        Object obj = ᛲᲁᲈᲇ.ᲇᛲᛲᛳ;
        synchronized (obj) {
            long j = ᛲᲁᲈᲇ.ᲇᛸᛵᛶ;
            ᛲᲁᲈᲇ.ᲇᛸᛵᛶ = j + 1;
            ᛲᲁᲈᲇ.ᛸᛲᛵᲁ = ᛲᲁᲈᲇ.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(j);
            ᛶᛳᛶᛳ r0 = ᛸᛲᛵᲁ();
            ᛸᛳᛶᲁ(r0.ᲇᛸᛵᛶ(j));
            r2 = new ᲁᲈᲁᛵ(j, ᛲᲁᲈᲇ.ᛶᛴᛵᲁ(r0, ᛲᛲᛸᲈ() + 1, j), ᛲᲁᲈᲇ.ᛸᛳᛱᛷ(r12, ᲇᛸᛵᛶ(), true), ᛲᲁᲈᲇ.ᲀᛵᛵᲁ(r13, ᛸᛳᛱᛷ()), this);
        }
        if (this.ᛶᛲᲁᲀ || this.ᲇᛲᛲᛳ) {
            return r2;
        }
        long j2 = ᛲᛲᛸᲈ();
        synchronized (obj) {
            long j3 = ᛲᲁᲈᲇ.ᲇᛸᛵᛶ;
            ᛲᲁᲈᲇ.ᲇᛸᛵᛶ = j3 + 1;
            ᲁᛵᲀᛵ(j3);
            ᛲᲁᲈᲇ.ᛸᛲᛵᲁ = ᛲᲁᲈᲇ.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(ᛲᛲᛸᲈ());
        }
        ᛸᛳᛶᲁ(ᛲᲁᲈᲇ.ᛶᛴᛵᲁ(ᛸᛲᛵᲁ(), j2 + 1, ᛲᛲᛸᲈ()));
        return r2;
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᲇᲈᛱᛵ() {
        int length = this.ᛷᲈᛸᲀ.length;
        for (int i = 0; i < length; i++) {
            ᛲᲁᲈᲇ.ᲈᛶᛱᛳ(this.ᛷᲈᛸᲀ[i]);
        }
        ᛲᛴᲁᛷ();
    }

    @Override // yyds.ᛷᛳᲇᛲ
    /* JADX INFO: renamed from: ᲇᲈᛷᲈ, reason: merged with bridge method [inline-methods] */
    public ᲀᛸᲁᛱ ᲇᛸᛵᛶ() {
        return this.ᲇᛸᛵᛶ;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0101 A[Catch: all -> 0x0160, LOOP:2: B:45:0x00d2->B:55:0x0101, LOOP_END, TryCatch #0 {, blocks: (B:40:0x00b6, B:42:0x00c6, B:45:0x00d2, B:47:0x00de, B:49:0x00e8, B:51:0x00ee, B:52:0x00f9, B:58:0x010a, B:61:0x0114, B:63:0x011e, B:65:0x0128, B:67:0x012e, B:68:0x0138, B:71:0x0140, B:72:0x0143, B:74:0x0147, B:76:0x014e, B:77:0x015a, B:55:0x0101), top: B:87:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0140 A[Catch: all -> 0x0160, LOOP:4: B:61:0x0114->B:71:0x0140, LOOP_END, TryCatch #0 {, blocks: (B:40:0x00b6, B:42:0x00c6, B:45:0x00d2, B:47:0x00de, B:49:0x00e8, B:51:0x00ee, B:52:0x00f9, B:58:0x010a, B:61:0x0114, B:63:0x011e, B:65:0x0128, B:67:0x012e, B:68:0x0138, B:71:0x0140, B:72:0x0143, B:74:0x0147, B:76:0x014e, B:77:0x015a, B:55:0x0101), top: B:87:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0108 A[EDGE_INSN: B:93:0x0108->B:57:0x0108 BREAK  A[LOOP:2: B:45:0x00d2->B:55:0x0101], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0143 A[EDGE_INSN: B:98:0x0143->B:72:0x0143 BREAK  A[LOOP:4: B:61:0x0114->B:71:0x0140], SYNTHETIC] */
    public ᛷᛴᛱᲀ ᲈᛴᛱᲇ() {
        HashMap map;
        List list;
        ᛷᛲᛱᲇ r1;
        long j;
        long j2;
        ᛷᛲᛱᲇ r3 = ᛶᛱᛳᛸ();
        if (r3 != null) {
            long j3 = ᛲᲁᲈᲇ.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ;
            map = ᛲᲁᲈᲇ.ᛶᛲᲁᲀ(j3, this, ᛲᲁᲈᲇ.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(j3));
        } else {
            map = null;
        }
        ᛶᛳᛲᲇ r2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            ᛲᲁᲈᲇ.ᛸᛴᲈᛳ(this);
            if (r3 == null || r3.ᛸᛲᛵᲁ == 0) {
                ᲈᛵᲇᛶ();
                ᛴᛵᛴᛱ r4 = ᛲᲁᲈᲇ.ᲀᛵᛵᲁ;
                ᛷᛲᛱᲇ r5 = r4.ᲁᲈᲁᛶ;
                ᛲᲁᲈᲇ.ᛵᲇᛴᲇ(r4, ᛲᲁᲈᲇ.ᛶᛴᛵᲁ);
                if (r5 == null || !r5.ᲁᲈᲁᛶ()) {
                    list = r2;
                    r1 = null;
                } else {
                    list = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ;
                    r1 = r5;
                }
            } else {
                ᛴᛵᛴᛱ r8 = ᛲᲁᲈᲇ.ᲀᛵᛵᲁ;
                ᛷᛴᛱᲀ r6 = ᛳᲈᲁᛲ(ᛲᲁᲈᲇ.ᲇᛸᛵᛶ, r3, map, ᛲᲁᲈᲇ.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(r8.ᲈᛵᲇᛶ));
                if (!r6.equals(ᲇᛳᛲᛳ.ᛲᛲᛸᲈ)) {
                    return r6;
                }
                ᲈᛵᲇᛶ();
                r1 = r8.ᲁᲈᲁᛶ;
                ᛲᲁᲈᲇ.ᛵᲇᛴᲇ(r8, ᛲᲁᲈᲇ.ᛶᛴᛵᲁ);
                ᲁᛵᛵᛶ(null);
                r8.ᲁᲈᲁᛶ = null;
                list = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ;
            }
            this.ᛶᛲᲁᲀ = true;
            if (r1 != null) {
                ᲀᛱᛵᛳ r7 = new ᲀᛱᛵᛳ(r1);
                if (!r1.ᛲᛲᛸᲈ()) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ((ᛶᲀᲇᲁ) list.get(i)).ᛴᛱᛲᛵ(r7, this);
                    }
                }
            }
            if (r3 != null && r3.ᲁᲈᲁᛶ()) {
                ᲀᛱᛵᛳ r9 = new ᲀᛱᛵᛳ(r3);
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((ᛶᲀᲇᲁ) list.get(i2)).ᛴᛱᛲᛵ(r9, this);
                }
            }
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                ᲇᲈᛱᛵ();
                ᛲᲁᲈᲇ.ᛸᛲᛵᲁ();
                if (r1 != null) {
                    Object[] objArr = r1.ᲈᛵᲇᛶ;
                    long[] jArr = r1.ᛶᛴᛵᲁ;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i3 = 0;
                        j = 128;
                        while (true) {
                            long j4 = jArr[i3];
                            j2 = 255;
                            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i3 != length) {
                                    break;
                                    break;
                                }
                                i3++;
                            } else {
                                int i4 = 8 - ((~(i3 - length)) >>> 31);
                                for (int i5 = 0; i5 < i4; i5++) {
                                    if ((j4 & 255) < 128) {
                                        ᛲᲁᲈᲇ.ᲇᲈᛱᛵ((ᛵᛶᛷᲀ) objArr[(i3 << 3) + i5]);
                                    }
                                    j4 >>= 8;
                                }
                                if (i4 != 8) {
                                    break;
                                }
                                if (i3 != length) {
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else {
                        j = 128;
                        j2 = 255;
                    }
                } else {
                    j = 128;
                    j2 = 255;
                }
                if (r3 != null) {
                    Object[] objArr2 = r3.ᲈᛵᲇᛶ;
                    long[] jArr2 = r3.ᛶᛴᛵᲁ;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j5 = jArr2[i6];
                            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i6 != length2) {
                                    break;
                                    break;
                                }
                                i6++;
                            } else {
                                int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                for (int i8 = 0; i8 < i7; i8++) {
                                    if ((j5 & j2) < j) {
                                        ᛲᲁᲈᲇ.ᲇᲈᛱᛵ((ᛵᛶᛷᲀ) objArr2[(i6 << 3) + i8]);
                                    }
                                    j5 >>= 8;
                                }
                                if (i7 != 8) {
                                    break;
                                }
                                if (i6 != length2) {
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                ArrayList arrayList = this.ᛸᛳᛱᛷ;
                if (arrayList != null) {
                    int size3 = arrayList.size();
                    for (int i9 = 0; i9 < size3; i9++) {
                        ᛲᲁᲈᲇ.ᲇᲈᛱᛵ((ᛵᛶᛷᲀ) arrayList.get(i9));
                    }
                }
                this.ᛸᛳᛱᛷ = null;
            }
            return ᲇᛳᛲᛳ.ᛲᛲᛸᲈ;
        }
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public final void ᲈᛵᲇᛶ() {
        ᛲᲁᲈᲇ.ᛸᛲᛵᲁ = ᛲᲁᲈᲇ.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(ᛲᛲᛸᲈ()).ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ);
    }

    @Override // yyds.ᛷᛳᲇᛲ
    public void ᲈᛶᛱᛳ(int i) {
        this.ᛲᛲᛸᲈ = i;
    }
}
