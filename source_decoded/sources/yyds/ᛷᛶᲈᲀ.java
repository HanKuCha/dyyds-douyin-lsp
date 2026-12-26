package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛶᲈᲀ extends ᛸᲀᲁᲇ {
    public ᛵᛷᲁᛴ ᛲᛲᛸᲈ;
    public ᛴᛶᛴᲀ ᛴᛱᛲᛵ;
    public final ᛳᲇᲈᛲ ᛸᛲᛵᲁ;
    public boolean ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public boolean ᲁᲈᲁᛶ;
    public final ᲁᛱᛵᲁ ᲇᛲᛲᛳ;
    public final ᛴᛳᛵᛵ ᲇᛸᛵᛶ;

    public ᛷᛶᲈᲀ(ᲁᛱᛵᲁ r3) {
        this.ᲇᛲᛲᛳ = r3;
        ᛳᲇᲈᛲ r4 = new ᛳᲇᲈᛲ((byte) 8);
        r4.ᲇᛲᛲᛳ = new long[2];
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = new ᛴᛳᛵᛵ(2);
        this.ᛸᛳᛱᛷ = true;
        this.ᲀᛵᛵᲁ = true;
    }

    public final String toString() {
        return "Node(modifierNode=" + this.ᲇᛲᛲᛳ + ", children=" + this.ᛶᛴᛵᲁ + ", pointerIds=" + this.ᛸᛲᛵᲁ + ')';
    }

    public final void ᛴᛱᛲᛵ(long j, ᛸᛱᛴᛸ r6) {
        ᛳᲇᲈᛲ r0 = this.ᛸᛲᛵᲁ;
        if (r0.ᛸᛲᛵᲁ(j) && r6.ᛲᛲᛸᲈ(this) < 0) {
            r0.ᛷᲈᛸᲀ(j);
            this.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ(j);
        }
        ᛵᲈᛴᛳ r3 = this.ᛶᛴᛵᲁ;
        Object[] objArr = r3.ᛴᛱᛲᛵ;
        int i = r3.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ((ᛷᛶᲈᲀ) objArr[i2]).ᛴᛱᛲᛵ(j, r6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:163:0x030f A[EDGE_INSN: B:196:0x030f->B:163:0x030f BREAK  A[LOOP:9: B:158:0x02f2->B:161:0x030a]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r5v1, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    @Override // yyds.ᛸᲀᲁᲇ
    public final boolean ᛶᛴᛵᲁ(ᛴᛳᛵᛵ r57, ᲇᲁᛴᛷ r58, ᛸᛴᲇ r59, boolean z) {
        ᛳᲇᲈᛲ r10;
        ᛴᛳᛵᛵ r11;
        Object obj;
        boolean z2;
        boolean z3;
        ᛵᛷᲁᛴ r1;
        boolean z4;
        byte b;
        int i;
        boolean z5;
        boolean z6 = super.ᛶᛴᛵᲁ(r57, r58, r59, z);
        ?? r5 = this.ᲇᛲᛲᛳ;
        boolean z7 = true;
        if (r5.ᲁᛵᲀᛵ) {
            ?? r8 = 0;
            while (r5 != 0) {
                if (r5 instanceof ᲈᲇᛷᛳ) {
                    this.ᛴᛱᛲᛵ = ᛴᛵᲈᛷ.ᛶᛲᲁᲀ((ᲈᲇᛷᛳ) r5, 16);
                } else if ((r5.ᲁᲈᲁᛶ & 16) != 0 && (r5 instanceof ᛵᛶᛴ)) {
                    ᲁᛱᛵᲁ r12 = ((ᛵᛶᛴ) r5).ᛵᲇᛴᲇ;
                    int i2 = 0;
                    r5 = r5;
                    r8 = r8;
                    while (r12 != null) {
                        if ((r12.ᲁᲈᲁᛶ & 16) != 0) {
                            i2++;
                            r8 = r8;
                            if (i2 == 1) {
                                r5 = r12;
                            } else {
                                if (r8 == 0) {
                                    r8 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                }
                                if (r5 != 0) {
                                    r8.ᲈᛵᲇᛶ(r5);
                                    r5 = 0;
                                }
                                r8.ᲈᛵᲇᛶ(r12);
                            }
                        }
                        r12 = r12.ᛷᲈᛸᲀ;
                        r5 = r5;
                        r8 = r8;
                    }
                    if (i2 != 1) {
                    }
                }
                r5 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r8);
            }
            if (this.ᛴᛱᛲᛵ != null) {
                int i3 = r57.ᛴᛱᛲᛵ();
                int i4 = 0;
                while (true) {
                    r10 = this.ᛸᛲᛵᲁ;
                    r11 = this.ᲇᛸᛵᛶ;
                    if (i4 >= i3) {
                        break;
                    }
                    long j = r57.ᲇᛲᛲᛳ(i4);
                    ᲈᛱᛴᲀ r14 = (ᲈᛱᛴᲀ) r57.ᛲᛲᛸᲈ(i4);
                    if (r10.ᛸᛲᛵᲁ(j)) {
                        boolean z8 = z7;
                        long j2 = r14.ᛲᛲᛸᲈ;
                        ArrayList arrayList = r14.ᛶᛲᲁᲀ;
                        long j3 = r14.ᲇᛲᛲᛳ;
                        if ((((j2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j3 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z5 = z8;
                            ᛶᛳᛲᲇ r21 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                            ArrayList arrayList2 = new ArrayList((arrayList == null ? r21 : arrayList).size());
                            List list = arrayList == null ? r21 : arrayList;
                            int size = list.size();
                            int i5 = 0;
                            while (i5 < size) {
                                List list2 = list;
                                ᛷᲈᛳᛱ r4 = (ᛷᲈᛳᛱ) list.get(i5);
                                ᛴᛳᛵᛵ r52 = r11;
                                long j4 = j;
                                long j5 = r4.ᲈᛵᲇᛶ;
                                if ((((j5 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    arrayList2.add(new ᛷᲈᛳᛱ(r4.ᛶᛴᛵᲁ, this.ᛴᛱᛲᛵ.ᲈᛴᛱᲇ(r58, j5), r4.ᲇᛲᛲᛳ, r4.ᛸᛲᛵᲁ, r4.ᲇᛸᛵᛶ));
                                }
                                i5++;
                                size = size;
                                list = list2;
                                r11 = r52;
                                j = j4;
                                r14 = r14;
                            }
                            ᛴᛳᛵᛵ r53 = r11;
                            long j6 = j;
                            ᲈᛱᛴᲀ r28 = new ᲈᛱᛴᲀ(r14.ᛶᛴᛵᲁ, r14.ᲈᛵᲇᛶ, this.ᛴᛱᛲᛵ.ᲈᛴᛱᲇ(r58, j3), r14.ᛸᛲᛵᲁ, r14.ᲇᛸᛵᛶ, r14.ᛴᛱᛲᛵ, this.ᛴᛱᛲᛵ.ᲈᛴᛱᲇ(r58, j2), r14.ᲁᲈᲁᛶ, r14.ᛸᛳᛱᛷ, arrayList2, r14.ᲀᛵᛵᲁ, r14.ᛷᲈᛸᲀ, r14.ᲁᲈᛳᛸ, r14.ᲁᛱᲇᛳ);
                            ᲈᛱᛴᲀ r6 = r14.ᛵᛷᛶ;
                            if (r6 == null) {
                                r6 = r14;
                            }
                            r28.ᛵᛷᛶ = r6;
                            ᲈᛱᛴᲀ r7 = r14.ᛵᛷᛶ;
                            if (r7 != null) {
                                r14 = r7;
                            }
                            r28.ᛵᛷᛶ = r14;
                            r53.ᛸᛲᛵᲁ(j6, r28);
                        } else {
                            z5 = z8;
                        }
                    } else {
                        z5 = z7;
                    }
                    i4++;
                    i3 = i3;
                    z7 = z5;
                    z6 = z6;
                }
                boolean z9 = z6;
                boolean z10 = z7;
                if (r11.ᛴᛱᛲᛵ() == 0) {
                    r10.ᲈᛵᲇᛶ = 0;
                    this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ();
                    return z10;
                }
                int i6 = r10.ᲈᛵᲇᛶ;
                while (true) {
                    i6--;
                    if (-1 >= i6) {
                        break;
                    }
                    long j7 = ((long[]) r10.ᲇᛲᛲᛳ)[i6];
                    if (r57.ᛴᛱᛲᛵ) {
                        int i7 = r57.ᛸᛳᛱᛷ;
                        long[] jArr = r57.ᛲᛲᛸᲈ;
                        Object[] objArr = r57.ᲁᲈᲁᛶ;
                        int i8 = 0;
                        for (int i9 = 0; i9 < i7; i9++) {
                            Object obj2 = objArr[i9];
                            if (obj2 != ᛸᲁᛴᛵ.ᲀᛵᛵᲁ) {
                                if (i9 != i8) {
                                    jArr[i8] = jArr[i9];
                                    objArr[i8] = obj2;
                                    objArr[i9] = null;
                                }
                                i8++;
                            }
                        }
                        r57.ᛴᛱᛲᛵ = false;
                        r57.ᛸᛳᛱᛷ = i8;
                    }
                    if (ᛵᛳᲁᲈ.ᲈᛵᲇᛶ(r57.ᛲᛲᛸᲈ, r57.ᛸᛳᛱᛷ, j7) < 0 && i6 < (i = r10.ᲈᛵᲇᛶ)) {
                        int i10 = i - 1;
                        int i11 = i6;
                        while (i11 < i10) {
                            long[] jArr2 = (long[]) r10.ᲇᛲᛲᛳ;
                            int i12 = i11 + 1;
                            jArr2[i11] = jArr2[i12];
                            i11 = i12;
                        }
                        r10.ᲈᛵᲇᛶ--;
                    }
                }
                ArrayList arrayList3 = new ArrayList(r11.ᛴᛱᛲᛵ());
                int i13 = r11.ᛴᛱᛲᛵ();
                for (int i14 = 0; i14 < i13; i14++) {
                    arrayList3.add(r11.ᛲᛲᛸᲈ(i14));
                }
                ᛵᛷᲁᛴ r2 = new ᛵᛷᲁᛴ(arrayList3, r59);
                int size2 = arrayList3.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList3.get(i15);
                    if (r59.ᲁᲈᲁᛶ(((ᲈᛱᛴᲀ) obj).ᛶᛴᛵᲁ)) {
                        break;
                    }
                    i15++;
                }
                ᲈᛱᛴᲀ r9 = (ᲈᛱᛴᲀ) obj;
                if (r9 != null) {
                    boolean z11 = r9.ᛸᛲᛵᲁ;
                    z2 = false;
                    if (z) {
                        z4 = this.ᛸᛳᛱᛷ;
                        if (!z4 && (z11 || r9.ᲁᲈᲁᛶ)) {
                            long j8 = this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
                            long j9 = r9.ᲇᛲᛲᛳ;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L));
                            z4 = !((fIntBitsToFloat < 0.0f ? z10 : false) | (fIntBitsToFloat > ((float) ((int) (j8 >> 32))) ? z10 : false) | (fIntBitsToFloat2 < 0.0f ? z10 : false) | (fIntBitsToFloat2 > ((float) ((int) (j8 & 4294967295L))) ? z10 : false));
                            this.ᛸᛳᛱᛷ = z4;
                        }
                    } else {
                        this.ᛸᛳᛱᛷ = false;
                        z4 = false;
                    }
                    boolean z12 = this.ᲁᲈᲁᛶ;
                    if (z4 == z12 || !((b = r2.ᛸᛲᛵᲁ) == 3 || b == 4 || b == 5)) {
                        byte b2 = r2.ᛸᛲᛵᲁ;
                        if (b2 == 4 && z12 && !this.ᲀᛵᛵᲁ) {
                            r2.ᛸᛲᛵᲁ = (byte) 3;
                        } else if (b2 == 5 && z4 && z11) {
                            r2.ᛸᛲᛵᲁ = (byte) 3;
                        }
                    } else {
                        r2.ᛸᛲᛵᲁ = z4 ? (byte) 4 : (byte) 5;
                    }
                } else {
                    z2 = false;
                }
                if (z9 || r2.ᛸᛲᛵᲁ != 3 || (r1 = this.ᛲᛲᛸᲈ) == null) {
                    z3 = z10;
                } else {
                    ?? r3 = r1.ᛶᛴᛵᲁ;
                    int size3 = r3.size();
                    ?? r13 = r2.ᛶᛴᛵᲁ;
                    if (size3 == r13.size()) {
                        int size4 = r13.size();
                        ?? r15 = z2;
                        while (true) {
                            if (r15 >= size4) {
                                z3 = z2;
                            } else {
                                if (!ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(((ᲈᛱᛴᲀ) r3.get(r15)).ᲇᛲᛲᛳ, ((ᲈᛱᛴᲀ) r13.get(r15)).ᲇᛲᛲᛳ)) {
                                    break;
                                }
                                r15++;
                            }
                        }
                        z3 = z10;
                    } else {
                        z3 = z10;
                    }
                }
                this.ᛲᛲᛸᲈ = r2;
                return z3;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean ᛸᛲᛵᲁ(ᛸᛴᲇ r15) {
        ᲀᛷᲈᲁ r4;
        ᛴᛳᛵᛵ r0 = this.ᲇᛸᛵᛶ;
        boolean z = false;
        z = false;
        z = false;
        if (r0.ᛴᛱᛲᛵ() != 0) {
            ᲁᛱᛵᲁ r1 = this.ᲇᛲᛲᛳ;
            if (r1.ᲁᛵᲀᛵ) {
                ᛴᛶᛴᲀ r5 = r1.ᛶᛲᲁᲀ;
                if ((r5 == null || (r4 = r5.ᲁᛵᲀᛵ) == null) ? false : r4.ᲀᲈᛳᲁ()) {
                    ᛵᛷᲁᛴ r6 = this.ᛲᛲᛸᲈ;
                    long j = this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
                    ?? r7 = r1;
                    ?? r8 = 0;
                    while (r7 != 0) {
                        if (r7 instanceof ᲈᲇᛷᛳ) {
                            ((ᲈᲇᛷᛳ) r7).ᛱᛸᛷᛸ(r6, ᛴᛳᲁᛸ.ᲁᲈᲁᛶ, j);
                        } else if ((r7.ᲁᲈᲁᛶ & 16) != 0 && (r7 instanceof ᛵᛶᛴ)) {
                            ᲁᛱᛵᲁ r10 = ((ᛵᛶᛴ) r7).ᛵᲇᛴᲇ;
                            int i = 0;
                            r7 = r7;
                            r8 = r8;
                            while (r10 != null) {
                                if ((r10.ᲁᲈᲁᛶ & 16) != 0) {
                                    i++;
                                    r8 = r8;
                                    if (i == 1) {
                                        r7 = r10;
                                    } else {
                                        if (r8 == 0) {
                                            r8 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                        }
                                        if (r7 != 0) {
                                            r8.ᲈᛵᲇᛶ(r7);
                                            r7 = 0;
                                        }
                                        r8.ᲈᛵᲇᛶ(r10);
                                    }
                                }
                                r10 = r10.ᛷᲈᛸᲀ;
                                r7 = r7;
                                r8 = r8;
                            }
                            if (i != 1) {
                            }
                        }
                        r7 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r8);
                    }
                    if (r1.ᲁᛵᲀᛵ) {
                        ᛵᲈᛴᛳ r2 = this.ᛶᛴᛵᲁ;
                        Object[] objArr = r2.ᛴᛱᛲᛵ;
                        int i2 = r2.ᲁᲈᲁᛶ;
                        for (int i3 = 0; i3 < i2; i3++) {
                            ((ᛷᛶᲈᲀ) objArr[i3]).ᛸᛲᛵᲁ(r15);
                        }
                    }
                    z = true;
                }
            }
        }
        ᲈᛵᲇᛶ(r15);
        r0.ᛶᛴᛵᲁ();
        this.ᛴᛱᛲᛵ = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void ᲇᛲᛲᛳ() {
        ᛵᲈᛴᛳ r0 = this.ᛶᛴᛵᲁ;
        Object[] objArr = r0.ᛴᛱᛲᛵ;
        int i = r0.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ((ᛷᛶᲈᲀ) objArr[i2]).ᲇᛲᛲᛳ();
        }
        ?? r8 = this.ᲇᛲᛲᛳ;
        ?? r1 = 0;
        while (r8 != 0) {
            if (r8 instanceof ᲈᲇᛷᛳ) {
                ((ᲈᲇᛷᛳ) r8).ᛵᛱᛲᛴ();
            } else if ((r8.ᲁᲈᲁᛶ & 16) != 0 && (r8 instanceof ᛵᛶᛴ)) {
                ᲁᛱᛵᲁ r3 = ((ᛵᛶᛴ) r8).ᛵᲇᛴᲇ;
                int i3 = 0;
                r1 = r1;
                r8 = r8;
                while (r3 != null) {
                    if ((r3.ᲁᲈᲁᛶ & 16) != 0) {
                        i3++;
                        r1 = r1;
                        if (i3 == 1) {
                            r8 = r3;
                        } else {
                            if (r1 == 0) {
                                r1 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                            }
                            if (r8 != 0) {
                                r1.ᲈᛵᲇᛶ(r8);
                                r8 = 0;
                            }
                            r1.ᲈᛵᲇᛶ(r3);
                        }
                    }
                    r3 = r3.ᛷᲈᛸᲀ;
                    r1 = r1;
                    r8 = r8;
                }
                if (i3 != 1) {
                }
            }
            r8 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r0v3, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [yyds.ᛵᲈᛴᛳ] */
    public final boolean ᲇᛸᛵᛶ(ᛸᛴᲇ r14, boolean z) {
        ᲀᛷᲈᲁ r2;
        if (this.ᲇᛸᛵᛶ.ᛴᛱᛲᛵ() == 0) {
            return false;
        }
        ?? r0 = this.ᲇᛲᛲᛳ;
        if (r0.ᲁᛵᲀᛵ) {
            ᛴᛶᛴᲀ r3 = r0.ᛶᛲᲁᲀ;
            if ((r3 == null || (r2 = r3.ᲁᛵᲀᛵ) == null) ? false : r2.ᲀᲈᛳᲁ()) {
                ᛵᛷᲁᛴ r4 = this.ᛲᛲᛸᲈ;
                long j = this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
                ?? r6 = r0;
                ?? r7 = 0;
                while (r6 != 0) {
                    if (r6 instanceof ᲈᲇᛷᛳ) {
                        ((ᲈᲇᛷᛳ) r6).ᛱᛸᛷᛸ(r4, ᛴᛳᲁᛸ.ᛴᛱᛲᛵ, j);
                    } else if ((r6.ᲁᲈᲁᛶ & 16) != 0 && (r6 instanceof ᛵᛶᛴ)) {
                        ᲁᛱᛵᲁ r10 = ((ᛵᛶᛴ) r6).ᛵᲇᛴᲇ;
                        int i = 0;
                        r6 = r6;
                        r7 = r7;
                        while (r10 != null) {
                            if ((r10.ᲁᲈᲁᛶ & 16) != 0) {
                                i++;
                                r7 = r7;
                                if (i == 1) {
                                    r6 = r10;
                                } else {
                                    if (r7 == 0) {
                                        r7 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                    }
                                    if (r6 != 0) {
                                        r7.ᲈᛵᲇᛶ(r6);
                                        r6 = 0;
                                    }
                                    r7.ᲈᛵᲇᛶ(r10);
                                }
                            }
                            r10 = r10.ᛷᲈᛸᲀ;
                            r6 = r6;
                            r7 = r7;
                        }
                        if (i != 1) {
                        }
                    }
                    r6 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r7);
                }
                if (r0.ᲁᛵᲀᛵ) {
                    ᛵᲈᛴᛳ r13 = this.ᛶᛴᛵᲁ;
                    Object[] objArr = r13.ᛴᛱᛲᛵ;
                    int i2 = r13.ᲁᲈᲁᛶ;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ((ᛷᛶᲈᲀ) objArr[i3]).ᲇᛸᛵᛶ(r14, z);
                    }
                }
                if (r0.ᲁᛵᲀᛵ) {
                    ?? r15 = 0;
                    while (r0 != 0) {
                        if (r0 instanceof ᲈᲇᛷᛳ) {
                            ((ᲈᲇᛷᛳ) r0).ᛱᛸᛷᛸ(r4, ᛴᛳᲁᛸ.ᛲᛲᛸᲈ, j);
                        } else if ((r0.ᲁᲈᲁᛶ & 16) != 0 && (r0 instanceof ᛵᛶᛴ)) {
                            ᲁᛱᛵᲁ r16 = ((ᛵᛶᛴ) r0).ᛵᲇᛴᲇ;
                            int i4 = 0;
                            r0 = r0;
                            r15 = r15;
                            while (r16 != null) {
                                if ((r16.ᲁᲈᲁᛶ & 16) != 0) {
                                    i4++;
                                    r15 = r15;
                                    if (i4 == 1) {
                                        r0 = r16;
                                    } else {
                                        if (r15 == 0) {
                                            r15 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                        }
                                        if (r0 != 0) {
                                            r15.ᲈᛵᲇᛶ(r0);
                                            r0 = 0;
                                        }
                                        r15.ᲈᛵᲇᛶ(r16);
                                    }
                                }
                                r16 = r16.ᛷᲈᛸᲀ;
                                r0 = r0;
                                r15 = r15;
                            }
                            if (i4 != 1) {
                            }
                        }
                        r0 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r15);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // yyds.ᛸᲀᲁᲇ
    public final void ᲈᛵᲇᛶ(ᛸᛴᲇ r11) {
        super.ᲈᛵᲇᛶ(r11);
        ᛵᛷᲁᛴ r0 = this.ᛲᛲᛸᲈ;
        if (r0 == null) {
            return;
        }
        this.ᲁᲈᲁᛶ = this.ᛸᛳᛱᛷ;
        List list = r0.ᛶᛴᛵᲁ;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ᲈᛱᛴᲀ r5 = (ᲈᛱᛴᲀ) list.get(i);
            boolean z = r5.ᛸᛲᛵᲁ;
            long j = r5.ᛶᛴᛵᲁ;
            boolean z2 = r11.ᲁᲈᲁᛶ(j);
            boolean z3 = this.ᛸᛳᛱᛷ;
            if (!z && (!z2 || !z3)) {
                this.ᛸᛲᛵᲁ.ᛷᲈᛸᲀ(j);
            }
        }
        this.ᛸᛳᛱᛷ = false;
        this.ᲀᛵᛵᲁ = r0.ᛸᛲᛵᲁ == 5;
    }
}
