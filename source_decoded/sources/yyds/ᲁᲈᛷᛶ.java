package yyds;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲈᛷᛶ implements Runnable {
    public final /* synthetic */ List ᛲᛲᛸᲈ;
    public final /* synthetic */ List ᛴᛱᛲᛵ;
    public final /* synthetic */ ᲀᛲᛳᲁ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛱᛵᛴᛶ ᲀᛵᛵᲁ;
    public final /* synthetic */ int ᲁᲈᲁᛶ;

    public ᲁᲈᛷᛶ(ᛱᛵᛴᛶ r1, List list, List list2, int i, ᲀᛲᛳᲁ r5) {
        this.ᲀᛵᛵᲁ = r1;
        this.ᛴᛱᛲᛵ = list;
        this.ᛲᛲᛸᲈ = list2;
        this.ᲁᲈᲁᛶ = i;
        this.ᛸᛳᛱᛷ = r5;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:31:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x0101  */
    /* JADX WARN: Code duplicated, block: B:44:0x0109  */
    /* JADX WARN: Code duplicated, block: B:50:0x0126  */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ᛷᲀᛴ r12;
        ᛲᲈᛸᛷ r3;
        int i2;
        int i3;
        ᛷᲀᛴ r14;
        ᛷᲀᛴ r8;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        ᛷᛲᛴᛵ r1 = new ᛷᛲᛴᛵ(this, (byte) 4);
        int size = this.ᛴᛱᛲᛵ.size();
        int size2 = this.ᛲᛲᛸᲈ.size();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ᛴᲇᲈᛸ r6 = new ᛴᲇᲈᛸ();
        int i18 = 0;
        r6.ᛶᛴᛵᲁ = 0;
        r6.ᲈᛵᲇᛶ = size;
        r6.ᲇᛲᛲᛳ = 0;
        r6.ᛸᛲᛵᲁ = size2;
        arrayList2.add(r6);
        int i19 = size + size2;
        int i20 = 1;
        int i21 = (((i19 + 1) / 2) << 1) + 1;
        int[] iArr = new int[i21];
        int i22 = i21 / 2;
        int[] iArr2 = new int[i21];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            ᛴᲇᲈᛸ r10 = (ᛴᲇᲈᛸ) arrayList2.remove(arrayList2.size() - i20);
            if (r10.ᲈᛵᲇᛶ() >= i20 && r10.ᛶᛴᛵᲁ() >= i20) {
                int i23 = ((r10.ᛶᛴᛵᲁ() + r10.ᲈᛵᲇᛶ()) + i20) / 2;
                int i24 = i20 + i22;
                iArr[i24] = r10.ᛶᛴᛵᲁ;
                iArr2[i24] = r10.ᲈᛵᲇᛶ;
                int i25 = i18;
                while (true) {
                    if (i25 >= i23) {
                        i = i22;
                        r12 = null;
                        break;
                    }
                    int i26 = Math.abs(r10.ᲈᛵᲇᛶ() - r10.ᛶᛴᛵᲁ()) % 2 == i20 ? i20 : i18;
                    int i27 = r10.ᲈᛵᲇᛶ() - r10.ᛶᛴᛵᲁ();
                    int i28 = -i25;
                    int i29 = i28;
                    while (true) {
                        if (i29 > i25) {
                            i2 = i18;
                            i = i22;
                            i3 = i23;
                            r14 = null;
                            break;
                        }
                        if (i29 != i28) {
                            if (i29 != i25) {
                                i8 = i29;
                                if (iArr[i29 + 1 + i22] > iArr[(i29 - 1) + i22]) {
                                }
                                i = i22;
                                i11 = ((i10 - r10.ᛶᛴᛵᲁ) + r10.ᲇᛲᛲᛳ) - i8;
                                if (i25 == 0 && i10 == i9) {
                                    i12 = i11 - 1;
                                } else {
                                    i12 = i11;
                                }
                                int i30 = i23;
                                i13 = i11;
                                i14 = i10;
                                i3 = i30;
                                i15 = i26;
                                while (i14 < r10.ᲈᛵᲇᛶ && i13 < r10.ᛸᛲᛵᲁ && r1.ᛵᛷᛶ(i14, i13)) {
                                    i14++;
                                    i13++;
                                }
                                iArr[i8 + i] = i14;
                                if (i15 != 0) {
                                    i17 = i27 - i8;
                                    i16 = i27;
                                    if (i17 >= i28 + 1 && i17 <= i25 - 1 && iArr2[i17 + i] <= i14) {
                                        r14 = new ᛷᲀᛴ();
                                        r14.ᛶᛴᛵᲁ = i9;
                                        r14.ᲈᛵᲇᛶ = i12;
                                        r14.ᲇᛲᛲᛳ = i14;
                                        r14.ᛸᛲᛵᲁ = i13;
                                        i2 = 0;
                                        r14.ᲇᛸᛵᛶ = false;
                                        break;
                                    }
                                } else {
                                    i16 = i27;
                                }
                                i18 = 0;
                                i29 = i8 + 2;
                                i22 = i;
                                i23 = i3;
                                i26 = i15;
                                i27 = i16;
                            } else {
                                i8 = i29;
                            }
                            i9 = iArr[(i8 - 1) + i22];
                            i10 = i9 + 1;
                            i = i22;
                            i11 = ((i10 - r10.ᛶᛴᛵᲁ) + r10.ᲇᛲᛲᛳ) - i8;
                            if (i25 == 0) {
                                i12 = i11;
                            } else {
                                i12 = i11;
                            }
                            int i31 = i23;
                            i13 = i11;
                            i14 = i10;
                            i3 = i31;
                            i15 = i26;
                            while (i14 < r10.ᲈᛵᲇᛶ) {
                                i14++;
                                i13++;
                            }
                            iArr[i8 + i] = i14;
                            if (i15 != 0) {
                                i17 = i27 - i8;
                                i16 = i27;
                                if (i17 >= i28 + 1) {
                                    r14 = new ᛷᲀᛴ();
                                    r14.ᛶᛴᛵᲁ = i9;
                                    r14.ᲈᛵᲇᛶ = i12;
                                    r14.ᲇᛲᛲᛳ = i14;
                                    r14.ᛸᛲᛵᲁ = i13;
                                    i2 = 0;
                                    r14.ᲇᛸᛵᛶ = false;
                                    break;
                                }
                            } else {
                                i16 = i27;
                            }
                            i18 = 0;
                            i29 = i8 + 2;
                            i22 = i;
                            i23 = i3;
                            i26 = i15;
                            i27 = i16;
                        } else {
                            i8 = i29;
                        }
                        i9 = iArr[i8 + 1 + i22];
                        i10 = i9;
                        i = i22;
                        i11 = ((i10 - r10.ᛶᛴᛵᲁ) + r10.ᲇᛲᛲᛳ) - i8;
                        if (i25 == 0) {
                            i12 = i11;
                        } else {
                            i12 = i11;
                        }
                        int i32 = i23;
                        i13 = i11;
                        i14 = i10;
                        i3 = i32;
                        i15 = i26;
                        while (i14 < r10.ᲈᛵᲇᛶ) {
                            i14++;
                            i13++;
                        }
                        iArr[i8 + i] = i14;
                        if (i15 != 0) {
                            i17 = i27 - i8;
                            i16 = i27;
                            if (i17 >= i28 + 1) {
                                r14 = new ᛷᲀᛴ();
                                r14.ᛶᛴᛵᲁ = i9;
                                r14.ᲈᛵᲇᛶ = i12;
                                r14.ᲇᛲᛲᛳ = i14;
                                r14.ᛸᛲᛵᲁ = i13;
                                i2 = 0;
                                r14.ᲇᛸᛵᛶ = false;
                                break;
                            }
                        } else {
                            i16 = i27;
                        }
                        i18 = 0;
                        i29 = i8 + 2;
                        i22 = i;
                        i23 = i3;
                        i26 = i15;
                        i27 = i16;
                    }
                    if (r14 != null) {
                        r12 = r14;
                        break;
                    }
                    int i33 = (r10.ᲈᛵᲇᛶ() - r10.ᛶᛴᛵᲁ()) % 2 == 0 ? 1 : i2;
                    int i34 = r10.ᲈᛵᲇᛶ() - r10.ᛶᛴᛵᲁ();
                    int i35 = i28;
                    while (true) {
                        if (i35 > i25) {
                            r8 = null;
                            break;
                        }
                        if (i35 == i28 || (i35 != i25 && iArr2[i35 + 1 + i] < iArr2[(i35 - 1) + i])) {
                            i4 = iArr2[i35 + 1 + i];
                            i5 = i4;
                        } else {
                            i4 = iArr2[(i35 - 1) + i];
                            i5 = i4 - 1;
                        }
                        int i36 = r10.ᛸᛲᛵᲁ - ((r10.ᲈᛵᲇᛶ - i5) - i35);
                        if (i25 != 0 && i5 == i4) {
                            i36++;
                        }
                        int i37 = i33;
                        int i38 = i5;
                        int i39 = i36;
                        int i40 = i34;
                        while (true) {
                            if (i38 > r10.ᛶᛴᛵᲁ && i39 > r10.ᲇᛲᛲᛳ) {
                                i6 = i35;
                                if (!r1.ᛵᛷᛶ(i38 - 1, i39 - 1)) {
                                    break;
                                }
                                i38--;
                                i39--;
                                i35 = i6;
                            } else {
                                i6 = i35;
                                break;
                            }
                        }
                        iArr2[i6 + i] = i38;
                        if (i37 != 0 && (i7 = i40 - i6) >= i28 && i7 <= i25 && iArr[i7 + i] >= i38) {
                            r8 = new ᛷᲀᛴ();
                            r8.ᛶᛴᛵᲁ = i38;
                            r8.ᲈᛵᲇᛶ = i39;
                            r8.ᲇᛲᛲᛳ = i4;
                            r8.ᛸᛲᛵᲁ = i36;
                            r8.ᲇᛸᛵᛶ = true;
                            break;
                        }
                        i35 = i6 + 2;
                        i33 = i37;
                        i34 = i40;
                    }
                    if (r8 != null) {
                        r12 = r8;
                        break;
                    }
                    i25++;
                    i22 = i;
                    i23 = i3;
                    i20 = 1;
                    i18 = 0;
                }
            } else {
                i = i22;
                r12 = null;
                break;
            }
            if (r12 != null) {
                if (r12.ᛶᛴᛵᲁ() > 0) {
                    int i41 = r12.ᛸᛲᛵᲁ;
                    int i42 = r12.ᲈᛵᲇᛶ;
                    int i43 = i41 - i42;
                    int i44 = r12.ᲇᛲᛲᛳ;
                    int i45 = r12.ᛶᛴᛵᲁ;
                    int i46 = i44 - i45;
                    if (i43 == i46) {
                        r3 = new ᛲᲈᛸᛷ(i45, i42, i46);
                    } else if (r12.ᲇᛸᛵᛶ) {
                        r3 = new ᛲᲈᛸᛷ(i45, i42, r12.ᛶᛴᛵᲁ());
                    } else {
                        r3 = i43 > i46 ? new ᛲᲈᛸᛷ(i45, i42 + 1, r12.ᛶᛴᛵᲁ()) : new ᛲᲈᛸᛷ(i45 + 1, i42, r12.ᛶᛴᛵᲁ());
                    }
                    arrayList.add(r3);
                }
                ᛴᲇᲈᛸ r4 = arrayList3.isEmpty() ? new ᛴᲇᲈᛸ() : (ᛴᲇᲈᛸ) arrayList3.remove(arrayList3.size() - 1);
                r4.ᛶᛴᛵᲁ = r10.ᛶᛴᛵᲁ;
                r4.ᲇᛲᛲᛳ = r10.ᲇᛲᛲᛳ;
                r4.ᲈᛵᲇᛶ = r12.ᛶᛴᛵᲁ;
                r4.ᛸᛲᛵᲁ = r12.ᲈᛵᲇᛶ;
                arrayList2.add(r4);
                r10.ᲈᛵᲇᛶ = r10.ᲈᛵᲇᛶ;
                r10.ᛸᛲᛵᲁ = r10.ᛸᛲᛵᲁ;
                r10.ᛶᛴᛵᲁ = r12.ᲇᛲᛲᛳ;
                r10.ᲇᛲᛲᛳ = r12.ᛸᛲᛵᲁ;
                arrayList2.add(r10);
            } else {
                arrayList3.add(r10);
            }
            i22 = i;
            i20 = 1;
            i18 = 0;
        }
        Collections.sort(arrayList, ᛸᲁᛴᛵ.ᛸᛳᛱᛷ);
        this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ.execute(new ᛲᲀᛱᲁ(this, new ᛷᲀᛶᛳ(r1, arrayList, iArr, iArr2), (byte) 1));
    }
}
