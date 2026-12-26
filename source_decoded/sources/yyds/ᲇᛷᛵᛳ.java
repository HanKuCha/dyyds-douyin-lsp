package yyds;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛷᛵᛳ extends ᛵᲇᛷᲀ {
    public final ArrayList ᛷᲈᛸᲀ;
    public int ᲁᲈᛳᛸ;

    public ᲇᛷᛵᛳ(ᛷᛶᲈᛲ r5, int i) {
        ᛷᛶᲈᛲ r3;
        super(r5);
        ArrayList<ᛵᲇᛷᲀ> arrayList = new ArrayList();
        this.ᛷᲈᛸᲀ = arrayList;
        this.ᛴᛱᛲᛵ = i;
        ᛷᛶᲈᛲ r0 = this.ᲈᛵᲇᛶ;
        ᛷᛶᲈᛲ r6 = r0.ᛷᲈᛸᲀ(i);
        while (true) {
            r3 = r0;
            r0 = r6;
            if (r0 == null) {
                break;
            } else {
                r6 = r0.ᛷᲈᛸᲀ(this.ᛴᛱᛲᛵ);
            }
        }
        this.ᲈᛵᲇᛶ = r3;
        int i2 = this.ᛴᛱᛲᛵ;
        arrayList.add(i2 == 0 ? r3.ᛸᛲᛵᲁ : i2 == 1 ? r3.ᲇᛸᛵᛶ : null);
        ᛷᛶᲈᛲ r7 = r3.ᲀᛵᛵᲁ(this.ᛴᛱᛲᛵ);
        while (r7 != null) {
            int i3 = this.ᛴᛱᛲᛵ;
            arrayList.add(i3 == 0 ? r7.ᛸᛲᛵᲁ : i3 == 1 ? r7.ᲇᛸᛵᛶ : null);
            r7 = r7.ᲀᛵᛵᲁ(this.ᛴᛱᛲᛵ);
        }
        for (ᛵᲇᛷᲀ r1 : arrayList) {
            int i4 = this.ᛴᛱᛲᛵ;
            if (i4 == 0) {
                r1.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ = this;
            } else if (i4 == 1) {
                r1.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ = this;
            }
        }
        if (this.ᛴᛱᛲᛵ == 0 && this.ᲈᛵᲇᛶ.ᛸᛲᲁᲀ.ᲈᲇᛱᲀ && arrayList.size() > 1) {
            this.ᲈᛵᲇᛶ = ((ᛵᲇᛷᲀ) arrayList.get(arrayList.size() - 1)).ᲈᛵᲇᛶ;
        }
        int i5 = this.ᛴᛱᛲᛵ;
        ᛷᛶᲈᛲ r8 = this.ᲈᛵᲇᛶ;
        this.ᲁᲈᛳᛸ = i5 == 0 ? r8.ᛶᛵᛵᛷ : r8.ᛳᛵᲀᛶ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.ᛴᛱᛲᛵ == 0 ? "horizontal : " : "vertical : ");
        for (ᛵᲇᛷᲀ r1 : this.ᛷᲈᛸᲀ) {
            sb.append("<");
            sb.append(r1);
            sb.append("> ");
        }
        return sb.toString();
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final void ᛴᛱᛲᛵ() {
        this.ᲇᛲᛲᛳ = null;
        Iterator it = this.ᛷᲈᛸᲀ.iterator();
        while (it.hasNext()) {
            ((ᛵᲇᛷᲀ) it.next()).ᛴᛱᛲᛵ();
        }
    }

    public final ᛷᛶᲈᛲ ᛶᛲᲁᲀ() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.ᛷᲈᛸᲀ;
            if (i >= arrayList.size()) {
                return null;
            }
            ᛷᛶᲈᛲ r1 = ((ᛵᲇᛷᲀ) arrayList.get(i)).ᲈᛵᲇᛶ;
            if (r1.ᲇᛴᲈᲈ != 8) {
                return r1;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:278:0x00de A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d6 A[ADDED_TO_REGION] */
    @Override // yyds.ᛸᲈᛵᛷ
    public final void ᛶᛴᛵᲁ(ᛸᲈᛵᛷ r28) {
        int i;
        int i2;
        boolean z;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f3;
        ᲈᲇᛱᛵ r1 = this.ᲁᲈᲁᛶ;
        if (r1.ᲀᛵᛵᲁ) {
            ᲈᲇᛱᛵ r2 = this.ᛸᛳᛱᛷ;
            if (r2.ᲀᛵᛵᲁ) {
                ᛱᛳᲁᲇ r3 = this.ᲈᛵᲇᛶ.ᛸᛲᲁᲀ;
                boolean z2 = r3 != null ? r3.ᲈᲇᛱᲀ : false;
                int i13 = r2.ᛲᛲᛸᲈ - r1.ᛲᛲᛸᲈ;
                ArrayList arrayList = this.ᛷᲈᛸᲀ;
                int size = arrayList.size();
                int i14 = 0;
                while (true) {
                    i = -1;
                    i2 = 8;
                    if (i14 >= size) {
                        i14 = -1;
                        break;
                    } else if (((ᛵᲇᛷᲀ) arrayList.get(i14)).ᲈᛵᲇᛶ.ᲇᛴᲈᲈ != 8) {
                        break;
                    } else {
                        i14++;
                    }
                }
                int i15 = size - 1;
                for (int i16 = i15; i16 >= 0; i16--) {
                    if (((ᛵᲇᛷᲀ) arrayList.get(i16)).ᲈᛵᲇᛶ.ᲇᛴᲈᲈ != 8) {
                        i = i16;
                        break;
                    }
                }
                int i17 = 0;
                while (true) {
                    if (i17 >= 2) {
                        z = z2;
                        f = 0.0f;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        break;
                    }
                    f = 0.0f;
                    int i18 = 0;
                    i5 = 0;
                    int i19 = 0;
                    int i20 = 0;
                    while (i18 < size) {
                        ᛵᲇᛷᲀ r13 = (ᛵᲇᛷᲀ) arrayList.get(i18);
                        ᛷᛶᲈᛲ r14 = r13.ᲈᛵᲇᛶ;
                        boolean z3 = z2;
                        if (r14.ᲇᛴᲈᲈ == i2) {
                            i11 = i17;
                        } else {
                            i20++;
                            if (i18 > 0 && i18 >= i14) {
                                i5 += r13.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ;
                            }
                            ᛵᛶᛱᛵ r4 = r13.ᲇᛸᛵᛶ;
                            int i21 = r4.ᛲᛲᛸᲈ;
                            i11 = i17;
                            boolean z4 = r13.ᛸᛲᛵᲁ != 3;
                            if (z4) {
                                int i22 = this.ᛴᛱᛲᛵ;
                                if (i22 == 0 && !r14.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ) {
                                    return;
                                }
                                if (i22 == 1 && !r14.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ) {
                                    return;
                                }
                            } else {
                                if (r13.ᛶᛴᛵᲁ == 1 && i11 == 0) {
                                    i12 = r4.ᛶᛲᲁᲀ;
                                    i19++;
                                } else {
                                    if (r4.ᲀᛵᛵᲁ) {
                                        i12 = i21;
                                    }
                                    if (z4) {
                                        i5 += i12;
                                    } else {
                                        i19++;
                                        f3 = r14.ᛱᲀᛲᲀ[this.ᛴᛱᛲᛵ];
                                        if (f3 >= 0.0f) {
                                            f += f3;
                                        }
                                    }
                                    if (i18 >= i15 && i18 < i) {
                                        i5 += -r13.ᛸᛳᛱᛷ.ᛴᛱᛲᛵ;
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                    i19++;
                                    f3 = r14.ᛱᲀᛲᲀ[this.ᛴᛱᛲᛵ];
                                    if (f3 >= 0.0f) {
                                        f += f3;
                                    }
                                } else {
                                    i5 += i12;
                                }
                                if (i18 >= i15) {
                                }
                            }
                            i12 = i21;
                            if (z4) {
                                i19++;
                                f3 = r14.ᛱᲀᛲᲀ[this.ᛴᛱᛲᛵ];
                                if (f3 >= 0.0f) {
                                    f += f3;
                                }
                            } else {
                                i5 += i12;
                            }
                            if (i18 >= i15) {
                            }
                        }
                        i18++;
                        z2 = z3;
                        i17 = i11;
                        i2 = 8;
                    }
                    z = z2;
                    int i23 = i17;
                    if (i5 < i13 || i19 == 0) {
                        i3 = i19;
                        i4 = i20;
                        break;
                    } else {
                        i17 = i23 + 1;
                        z2 = z;
                        i2 = 8;
                    }
                }
                int i24 = r1.ᛲᛲᛸᲈ;
                if (z) {
                    i24 = r2.ᛲᛲᛸᲈ;
                }
                float f4 = 0.5f;
                if (i5 > i13) {
                    int i25 = (int) (((i5 - i13) / 2.0f) + 0.5f);
                    i24 = z ? i24 + i25 : i24 - i25;
                }
                if (i3 > 0) {
                    float f5 = i13 - i5;
                    int i26 = (int) ((f5 / i3) + 0.5f);
                    int i27 = 0;
                    int i28 = 0;
                    while (i27 < size) {
                        float f6 = f4;
                        ᛵᲇᛷᲀ r5 = (ᛵᲇᛷᲀ) arrayList.get(i27);
                        int i29 = i24;
                        ᛷᛶᲈᛲ r6 = r5.ᲈᛵᲇᛶ;
                        int i30 = i3;
                        ᛵᛶᛱᛵ r7 = r5.ᲇᛸᛵᛶ;
                        float f7 = f5;
                        int i31 = i26;
                        if (r6.ᲇᛴᲈᲈ != 8 && r5.ᛸᛲᛵᲁ == 3 && !r7.ᲀᛵᛵᲁ) {
                            int i32 = f > 0.0f ? (int) (((r6.ᛱᲀᛲᲀ[this.ᛴᛱᛲᛵ] * f7) / f) + f6) : i31;
                            if (this.ᛴᛱᛲᛵ == 0) {
                                i9 = r6.ᛸᛴᲈᛳ;
                                i10 = r6.ᛵᲇᛴᲇ;
                            } else {
                                i9 = r6.ᲇᲈᛷᲈ;
                                i10 = r6.ᛶᛱᛳᛸ;
                            }
                            int iMax = Math.max(i10, r5.ᛶᛴᛵᲁ == 1 ? Math.min(i32, r7.ᛶᛲᲁᲀ) : i32);
                            if (i9 > 0) {
                                iMax = Math.min(i9, iMax);
                            }
                            if (iMax != i32) {
                                i28++;
                                i32 = iMax;
                            }
                            r7.ᛸᛲᛵᲁ(i32);
                        }
                        i27++;
                        i24 = i29;
                        f4 = f6;
                        i3 = i30;
                        f5 = f7;
                        i26 = i31;
                    }
                    i6 = i24;
                    f2 = f4;
                    int i33 = i3;
                    if (i28 > 0) {
                        i3 = i33 - i28;
                        i5 = 0;
                        for (int i34 = 0; i34 < size; i34++) {
                            ᛵᲇᛷᲀ r8 = (ᛵᲇᛷᲀ) arrayList.get(i34);
                            if (r8.ᲈᛵᲇᛶ.ᲇᛴᲈᲈ != 8) {
                                if (i34 > 0 && i34 >= i14) {
                                    i5 += r8.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ;
                                }
                                i5 += r8.ᲇᛸᛵᛶ.ᛲᛲᛸᲈ;
                                if (i34 < i15 && i34 < i) {
                                    i5 += -r8.ᛸᛳᛱᛷ.ᛴᛱᛲᛵ;
                                }
                            }
                        }
                    } else {
                        i3 = i33;
                    }
                    i8 = 2;
                    if (this.ᲁᲈᛳᛸ == 2 && i28 == 0) {
                        i7 = 0;
                        this.ᲁᲈᛳᛸ = 0;
                    } else {
                        i7 = 0;
                    }
                } else {
                    i6 = i24;
                    f2 = 0.5f;
                    i7 = 0;
                    i8 = 2;
                }
                if (i5 > i13) {
                    this.ᲁᲈᛳᛸ = i8;
                }
                if (i4 > 0 && i3 == 0 && i14 == i) {
                    this.ᲁᲈᛳᛸ = i8;
                }
                int i35 = this.ᲁᲈᛳᛸ;
                if (i35 == 1) {
                    int i36 = i4 > 1 ? (i13 - i5) / (i4 - 1) : i4 == 1 ? (i13 - i5) / 2 : i7;
                    if (i3 > 0) {
                        i36 = i7;
                    }
                    int i37 = i6;
                    for (int i38 = i7; i38 < size; i38++) {
                        ᛵᲇᛷᲀ r0 = (ᛵᲇᛷᲀ) arrayList.get(z ? size - (i38 + 1) : i38);
                        ᛷᛶᲈᛲ r9 = r0.ᲈᛵᲇᛶ;
                        ᲈᲇᛱᛵ r10 = r0.ᛸᛳᛱᛷ;
                        ᲈᲇᛱᛵ r11 = r0.ᲁᲈᲁᛶ;
                        if (r9.ᲇᛴᲈᲈ == 8) {
                            r11.ᛸᛲᛵᲁ(i37);
                            r10.ᛸᛲᛵᲁ(i37);
                        } else {
                            if (i38 > 0) {
                                i37 = z ? i37 - i36 : i37 + i36;
                            }
                            if (i38 > 0 && i38 >= i14) {
                                i37 = z ? i37 - r11.ᛴᛱᛲᛵ : i37 + r11.ᛴᛱᛲᛵ;
                            }
                            if (z) {
                                r10.ᛸᛲᛵᲁ(i37);
                            } else {
                                r11.ᛸᛲᛵᲁ(i37);
                            }
                            ᛵᛶᛱᛵ r12 = r0.ᲇᛸᛵᛶ;
                            int i39 = r12.ᛲᛲᛸᲈ;
                            if (r0.ᛸᛲᛵᲁ == 3 && r0.ᛶᛴᛵᲁ == 1) {
                                i39 = r12.ᛶᛲᲁᲀ;
                            }
                            if (z) {
                                i37 -= i39;
                                r11.ᛸᛲᛵᲁ(i37);
                            } else {
                                i37 += i39;
                                r10.ᛸᛲᛵᲁ(i37);
                            }
                            r0.ᛲᛲᛸᲈ = true;
                            if (i38 < i15 && i38 < i) {
                                i37 = z ? i37 - (-r10.ᛴᛱᛲᛵ) : i37 + (-r10.ᛴᛱᛲᛵ);
                            }
                        }
                    }
                    return;
                }
                if (i35 == 0) {
                    int i40 = (i13 - i5) / (i4 + 1);
                    if (i3 > 0) {
                        i40 = i7;
                    }
                    int i41 = i6;
                    for (int i42 = i7; i42 < size; i42++) {
                        ᛵᲇᛷᲀ r15 = (ᛵᲇᛷᲀ) arrayList.get(z ? size - (i42 + 1) : i42);
                        ᛷᛶᲈᛲ r16 = r15.ᲈᛵᲇᛶ;
                        ᲈᲇᛱᛵ r17 = r15.ᛸᛳᛱᛷ;
                        ᲈᲇᛱᛵ r18 = r15.ᲁᲈᲁᛶ;
                        if (r16.ᲇᛴᲈᲈ == 8) {
                            r18.ᛸᛲᛵᲁ(i41);
                            r17.ᛸᛲᛵᲁ(i41);
                        } else {
                            int i43 = z ? i41 - i40 : i41 + i40;
                            if (i42 > 0 && i42 >= i14) {
                                i43 = z ? i43 - r18.ᛴᛱᛲᛵ : i43 + r18.ᛴᛱᛲᛵ;
                            }
                            if (z) {
                                r17.ᛸᛲᛵᲁ(i43);
                            } else {
                                r18.ᛸᛲᛵᲁ(i43);
                            }
                            ᛵᛶᛱᛵ r19 = r15.ᲇᛸᛵᛶ;
                            int iMin = r19.ᛲᛲᛸᲈ;
                            if (r15.ᛸᛲᛵᲁ == 3 && r15.ᛶᛴᛵᲁ == 1) {
                                iMin = Math.min(iMin, r19.ᛶᛲᲁᲀ);
                            }
                            if (z) {
                                i41 = i43 - iMin;
                                r18.ᛸᛲᛵᲁ(i41);
                            } else {
                                i41 = i43 + iMin;
                                r17.ᛸᛲᛵᲁ(i41);
                            }
                            if (i42 < i15 && i42 < i) {
                                i41 = z ? i41 - (-r17.ᛴᛱᛲᛵ) : i41 + (-r17.ᛴᛱᛲᛵ);
                            }
                        }
                    }
                    return;
                }
                if (i35 == 2) {
                    int i44 = this.ᛴᛱᛲᛵ;
                    ᛷᛶᲈᛲ r20 = this.ᲈᛵᲇᛶ;
                    float f8 = i44 == 0 ? r20.ᲈᛴᛸᲀ : r20.ᛸᛲᛱᲀ;
                    if (z) {
                        f8 = 1.0f - f8;
                    }
                    int i45 = (int) (((i13 - i5) * f8) + f2);
                    if (i45 < 0 || i3 > 0) {
                        i45 = i7;
                    }
                    int i46 = z ? i6 - i45 : i6 + i45;
                    for (int i47 = i7; i47 < size; i47++) {
                        ᛵᲇᛷᲀ r21 = (ᛵᲇᛷᲀ) arrayList.get(z ? size - (i47 + 1) : i47);
                        ᛷᛶᲈᛲ r22 = r21.ᲈᛵᲇᛶ;
                        ᲈᲇᛱᛵ r23 = r21.ᛸᛳᛱᛷ;
                        ᲈᲇᛱᛵ r24 = r21.ᲁᲈᲁᛶ;
                        if (r22.ᲇᛴᲈᲈ == 8) {
                            r24.ᛸᛲᛵᲁ(i46);
                            r23.ᛸᛲᛵᲁ(i46);
                        } else {
                            if (i47 > 0 && i47 >= i14) {
                                i46 = z ? i46 - r24.ᛴᛱᛲᛵ : i46 + r24.ᛴᛱᛲᛵ;
                            }
                            if (z) {
                                r23.ᛸᛲᛵᲁ(i46);
                            } else {
                                r24.ᛸᛲᛵᲁ(i46);
                            }
                            ᛵᛶᛱᛵ r25 = r21.ᲇᛸᛵᛶ;
                            int i48 = r25.ᛲᛲᛸᲈ;
                            if (r21.ᛸᛲᛵᲁ == 3 && r21.ᛶᛴᛵᲁ == 1) {
                                i48 = r25.ᛶᛲᲁᲀ;
                            }
                            if (z) {
                                i46 -= i48;
                                r24.ᛸᛲᛵᲁ(i46);
                            } else {
                                i46 += i48;
                                r23.ᛸᛲᛵᲁ(i46);
                            }
                            if (i47 < i15 && i47 < i) {
                                i46 = z ? i46 - (-r23.ᛴᛱᛲᛵ) : i46 + (-r23.ᛴᛱᛲᛵ);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final boolean ᛷᲈᛸᲀ() {
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((ᛵᲇᛷᲀ) arrayList.get(i)).ᛷᲈᛸᲀ()) {
                return false;
            }
        }
        return true;
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final void ᛸᛲᛵᲁ() {
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ᛵᲇᛷᲀ) it.next()).ᛸᛲᛵᲁ();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        ᛷᛶᲈᛲ r4 = ((ᛵᲇᛷᲀ) arrayList.get(0)).ᲈᛵᲇᛶ;
        ᛷᛶᲈᛲ r0 = ((ᛵᲇᛷᲀ) arrayList.get(size - 1)).ᲈᛵᲇᛶ;
        int i = this.ᛴᛱᛲᛵ;
        ᲈᲇᛱᛵ r5 = this.ᛸᛳᛱᛷ;
        ᲈᲇᛱᛵ r6 = this.ᲁᲈᲁᛶ;
        if (i == 0) {
            ᲀᲁᛷᲁ r1 = r4.ᛵᛸᛵᛴ;
            ᲀᲁᛷᲁ r2 = r0.ᛷᲀᛴᛱ;
            ᲈᲇᛱᛵ r3 = ᛵᲇᛷᲀ.ᛸᛳᛱᛷ(r1, 0);
            int i2 = r1.ᛸᛲᛵᲁ();
            ᛷᛶᲈᛲ r7 = ᛶᛲᲁᲀ();
            if (r7 != null) {
                i2 = r7.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ();
            }
            if (r3 != null) {
                ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r6, r3, i2);
            }
            ᲈᲇᛱᛵ r8 = ᛵᲇᛷᲀ.ᛸᛳᛱᛷ(r2, 0);
            int i3 = r2.ᛸᛲᛵᲁ();
            ᛷᛶᲈᛲ r9 = ᲁᛱᲇᛳ();
            if (r9 != null) {
                i3 = r9.ᛷᲀᛴᛱ.ᛸᛲᛵᲁ();
            }
            if (r8 != null) {
                ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r5, r8, -i3);
            }
        } else {
            ᲀᲁᛷᲁ r10 = r4.ᲁᛱᲀᲈ;
            ᲀᲁᛷᲁ r11 = r0.ᛵᛱᛲᛴ;
            ᲈᲇᛱᛵ r12 = ᛵᲇᛷᲀ.ᛸᛳᛱᛷ(r10, 1);
            int i4 = r10.ᛸᛲᛵᲁ();
            ᛷᛶᲈᛲ r13 = ᛶᛲᲁᲀ();
            if (r13 != null) {
                i4 = r13.ᲁᛱᲀᲈ.ᛸᛲᛵᲁ();
            }
            if (r12 != null) {
                ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r6, r12, i4);
            }
            ᲈᲇᛱᛵ r14 = ᛵᲇᛷᲀ.ᛸᛳᛱᛷ(r11, 1);
            int i5 = r11.ᛸᛲᛵᲁ();
            ᛷᛶᲈᛲ r15 = ᲁᛱᲇᛳ();
            if (r15 != null) {
                i5 = r15.ᛵᛱᛲᛴ.ᛸᛲᛵᲁ();
            }
            if (r14 != null) {
                ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r5, r14, -i5);
            }
        }
        r6.ᛶᛴᛵᲁ = this;
        r5.ᛶᛴᛵᲁ = this;
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final long ᲀᛵᛵᲁ() {
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            ᛵᲇᛷᲀ r4 = (ᛵᲇᛷᲀ) arrayList.get(i);
            j = ((long) r4.ᛸᛳᛱᛷ.ᛴᛱᛲᛵ) + r4.ᲀᛵᛵᲁ() + j + ((long) r4.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ);
        }
        return j;
    }

    public final ᛷᛶᲈᛲ ᲁᛱᲇᛳ() {
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ᛷᛶᲈᛲ r1 = ((ᛵᲇᛷᲀ) arrayList.get(size)).ᲈᛵᲇᛶ;
            if (r1.ᲇᛴᲈᲈ != 8) {
                return r1;
            }
        }
        return null;
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final void ᲇᛸᛵᛶ() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.ᛷᲈᛸᲀ;
            if (i >= arrayList.size()) {
                return;
            }
            ((ᛵᲇᛷᲀ) arrayList.get(i)).ᲇᛸᛵᛶ();
            i++;
        }
    }
}
