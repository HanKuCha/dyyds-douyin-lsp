package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᲀᛵ extends ᛵᲇᛷᲀ {
    public static final int[] ᛷᲈᛸᲀ = new int[2];

    public static void ᛶᛲᲁᲀ(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 == 1) {
                    iArr[0] = i6;
                    iArr[1] = (int) ((i6 * f) + 0.5f);
                    return;
                }
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    public final String toString() {
        return "HorizontalRun " + this.ᲈᛵᲇᛶ.ᛲᛲᛱᲀ;
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final void ᛴᛱᛲᛵ() {
        this.ᲇᛲᛲᛳ = null;
        this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ();
        this.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ();
        this.ᲇᛸᛵᛶ.ᲇᛲᛲᛳ();
        this.ᛲᛲᛸᲈ = false;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x025a  */
    /* JADX WARN: Code duplicated, block: B:111:0x026a  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    @Override // yyds.ᛸᲈᛵᛷ
    public final void ᛶᛴᛵᲁ(ᛸᲈᛵᛷ r24) {
        float f;
        int i;
        int i2;
        int i3;
        float f2;
        float f3;
        float f4;
        int i4;
        if (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(this.ᲀᛵᛵᲁ) == 3) {
            ᛷᛶᲈᛲ r1 = this.ᲈᛵᲇᛶ;
            ᲁᲈᛳᛸ(r1.ᛵᛸᛵᛴ, r1.ᛷᲀᛴᛱ, 0);
            return;
        }
        ᛵᛶᛱᛵ r2 = this.ᲇᛸᛵᛶ;
        boolean z = r2.ᲀᛵᛵᲁ;
        ᲈᲇᛱᛵ r7 = this.ᲁᲈᲁᛶ;
        ᲈᲇᛱᛵ r8 = this.ᛸᛳᛱᛷ;
        if (z || this.ᛸᛲᛵᲁ != 3) {
            f = 0.5f;
        } else {
            ᛷᛶᲈᛲ r4 = this.ᲈᛵᲇᛶ;
            int i5 = r4.ᛸᛳᛶᲁ;
            if (i5 == 2) {
                f = 0.5f;
                ᛱᛳᲁᲇ r5 = r4.ᛸᛲᲁᲀ;
                if (r5 != null) {
                    ᛵᛶᛱᛵ r6 = r5.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ;
                    if (r6.ᲀᛵᛵᲁ) {
                        r2.ᛸᛲᛵᲁ((int) ((r6.ᛲᛲᛸᲈ * r4.ᲈᛴᛱᲇ) + 0.5f));
                    }
                }
            } else if (i5 != 3) {
                f = 0.5f;
            } else {
                int i6 = r4.ᲁᛵᲀᛵ;
                if (i6 == 0 || i6 == 3) {
                    ᛷᛵᛸᛴ r9 = r4.ᲇᛸᛵᛶ;
                    ᲈᲇᛱᛵ r11 = r9.ᲁᲈᲁᛶ;
                    ᲈᲇᛱᛵ r10 = r9.ᛸᛳᛱᛷ;
                    boolean z2 = r4.ᛵᛸᛵᛴ.ᛴᛱᛲᛵ != null;
                    boolean z3 = r4.ᲁᛱᲀᲈ.ᛴᛱᛲᛵ != null;
                    boolean z4 = r4.ᛷᲀᛴᛱ.ᛴᛱᛲᛵ != null;
                    boolean z5 = r4.ᛵᛱᛲᛴ.ᛴᛱᛲᛵ != null;
                    f = 0.5f;
                    int i7 = r4.ᛷᲀᛸᛶ;
                    if (z2 && z3 && z4 && z5) {
                        float f5 = r4.ᛳᛱᲈᛳ;
                        boolean z6 = r11.ᲀᛵᛵᲁ;
                        ArrayList arrayList = r11.ᲁᲈᛳᛸ;
                        int[] iArr = ᛷᲈᛸᲀ;
                        if (z6 && r10.ᲀᛵᛵᲁ) {
                            if (r7.ᲇᛲᛲᛳ && r8.ᲇᛲᛲᛳ) {
                                ᛶᛲᲁᲀ(iArr, ((ᲈᲇᛱᛵ) r7.ᲁᲈᛳᛸ.get(0)).ᛲᛲᛸᲈ + r7.ᛴᛱᛲᛵ, ((ᲈᲇᛱᛵ) r8.ᲁᲈᛳᛸ.get(0)).ᛲᛲᛸᲈ - r8.ᛴᛱᛲᛵ, r11.ᛲᛲᛸᲈ + r11.ᛴᛱᛲᛵ, r10.ᛲᛲᛸᲈ - r10.ᛴᛱᛲᛵ, f5, i7);
                                r2.ᛸᛲᛵᲁ(iArr[0]);
                                this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(iArr[1]);
                                return;
                            }
                            return;
                        }
                        if (r7.ᲀᛵᛵᲁ && r8.ᲀᛵᛵᲁ) {
                            if (!r11.ᲇᛲᛲᛳ || !r10.ᲇᛲᛲᛳ) {
                                return;
                            }
                            ᛶᛲᲁᲀ(iArr, r7.ᛲᛲᛸᲈ + r7.ᛴᛱᛲᛵ, r8.ᛲᛲᛸᲈ - r8.ᛴᛱᛲᛵ, ((ᲈᲇᛱᛵ) arrayList.get(0)).ᛲᛲᛸᲈ + r11.ᛴᛱᛲᛵ, ((ᲈᲇᛱᛵ) r10.ᲁᲈᛳᛸ.get(0)).ᛲᛲᛸᲈ - r10.ᛴᛱᛲᛵ, f5, i7);
                            r2.ᛸᛲᛵᲁ(iArr[0]);
                            this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(iArr[1]);
                        }
                        if (!r7.ᲇᛲᛲᛳ || !r8.ᲇᛲᛲᛳ || !r11.ᲇᛲᛲᛳ || !r10.ᲇᛲᛲᛳ) {
                            return;
                        }
                        ᛶᛲᲁᲀ(iArr, ((ᲈᲇᛱᛵ) r7.ᲁᲈᛳᛸ.get(0)).ᛲᛲᛸᲈ + r7.ᛴᛱᛲᛵ, ((ᲈᲇᛱᛵ) r8.ᲁᲈᛳᛸ.get(0)).ᛲᛲᛸᲈ - r8.ᛴᛱᛲᛵ, ((ᲈᲇᛱᛵ) arrayList.get(0)).ᛲᛲᛸᲈ + r11.ᛴᛱᛲᛵ, ((ᲈᲇᛱᛵ) r10.ᲁᲈᛳᛸ.get(0)).ᛲᛲᛸᲈ - r10.ᛴᛱᛲᛵ, f5, i7);
                        r2.ᛸᛲᛵᲁ(iArr[0]);
                        this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(iArr[1]);
                    } else if (z2 && z4) {
                        if (!r7.ᲇᛲᛲᛳ || !r8.ᲇᛲᛲᛳ) {
                            return;
                        }
                        float f6 = r4.ᛳᛱᲈᛳ;
                        int i8 = ((ᲈᲇᛱᛵ) r7.ᲁᲈᛳᛸ.get(0)).ᛲᛲᛸᲈ + r7.ᛴᛱᛲᛵ;
                        int i9 = ((ᲈᲇᛱᛵ) r8.ᲁᲈᛳᛸ.get(0)).ᛲᛲᛸᲈ - r8.ᛴᛱᛲᛵ;
                        if (i7 == -1 || i7 == 0) {
                            int i10 = ᛲᛲᛸᲈ(i9 - i8, 0);
                            int i11 = (int) ((i10 * f6) + 0.5f);
                            int i12 = ᛲᛲᛸᲈ(i11, 1);
                            if (i11 != i12) {
                                i10 = (int) ((i12 / f6) + 0.5f);
                            }
                            r2.ᛸᛲᛵᲁ(i10);
                            this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i12);
                        } else if (i7 == 1) {
                            int i13 = ᛲᛲᛸᲈ(i9 - i8, 0);
                            int i14 = (int) ((i13 / f6) + 0.5f);
                            int i15 = ᛲᛲᛸᲈ(i14, 1);
                            if (i14 != i15) {
                                i13 = (int) ((i15 * f6) + 0.5f);
                            }
                            r2.ᛸᛲᛵᲁ(i13);
                            this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i15);
                        }
                    } else if (z3 && z5) {
                        if (!r11.ᲇᛲᛲᛳ || !r10.ᲇᛲᛲᛳ) {
                            return;
                        }
                        float f7 = r4.ᛳᛱᲈᛳ;
                        int i16 = ((ᲈᲇᛱᛵ) r11.ᲁᲈᛳᛸ.get(0)).ᛲᛲᛸᲈ + r11.ᛴᛱᛲᛵ;
                        int i17 = ((ᲈᲇᛱᛵ) r10.ᲁᲈᛳᛸ.get(0)).ᛲᛲᛸᲈ - r10.ᛴᛱᛲᛵ;
                        if (i7 == -1) {
                            i = ᛲᛲᛸᲈ(i17 - i16, 1);
                            i2 = (int) ((i / f7) + 0.5f);
                            i3 = ᛲᛲᛸᲈ(i2, 0);
                            if (i2 != i3) {
                                i = (int) ((i3 * f7) + 0.5f);
                            }
                            r2.ᛸᛲᛵᲁ(i3);
                            this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i);
                        } else if (i7 == 0) {
                            int i18 = ᛲᛲᛸᲈ(i17 - i16, 1);
                            int i19 = (int) ((i18 * f7) + 0.5f);
                            int i20 = ᛲᛲᛸᲈ(i19, 0);
                            if (i19 != i20) {
                                i18 = (int) ((i20 / f7) + 0.5f);
                            }
                            r2.ᛸᛲᛵᲁ(i20);
                            this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i18);
                        } else if (i7 == 1) {
                            i = ᛲᛲᛸᲈ(i17 - i16, 1);
                            i2 = (int) ((i / f7) + 0.5f);
                            i3 = ᛲᛲᛸᲈ(i2, 0);
                            if (i2 != i3) {
                                i = (int) ((i3 * f7) + 0.5f);
                            }
                            r2.ᛸᛲᛵᲁ(i3);
                            this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i);
                        }
                    }
                } else {
                    int i21 = r4.ᛷᲀᛸᛶ;
                    if (i21 != -1) {
                        if (i21 == 0) {
                            f4 = r4.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛲᛲᛸᲈ / r4.ᛳᛱᲈᛳ;
                            i4 = (int) (f4 + 0.5f);
                        } else if (i21 != 1) {
                            i4 = 0;
                        } else {
                            f2 = r4.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛲᛲᛸᲈ;
                            f3 = r4.ᛳᛱᲈᛳ;
                        }
                        r2.ᛸᛲᛵᲁ(i4);
                        f = 0.5f;
                    } else {
                        f2 = r4.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛲᛲᛸᲈ;
                        f3 = r4.ᛳᛱᲈᛳ;
                    }
                    f4 = f2 * f3;
                    i4 = (int) (f4 + 0.5f);
                    r2.ᛸᛲᛵᲁ(i4);
                    f = 0.5f;
                }
            }
        }
        boolean z7 = r7.ᲇᛲᛲᛳ;
        ArrayList arrayList2 = r7.ᲁᲈᛳᛸ;
        if (z7) {
            boolean z8 = r8.ᲇᛲᛲᛳ;
            ArrayList arrayList3 = r8.ᲁᲈᛳᛸ;
            if (z8) {
                if (r7.ᲀᛵᛵᲁ && r8.ᲀᛵᛵᲁ && r2.ᲀᛵᛵᲁ) {
                    return;
                }
                if (!r2.ᲀᛵᛵᲁ && this.ᛸᛲᛵᲁ == 3) {
                    ᛷᛶᲈᛲ r12 = this.ᲈᛵᲇᛶ;
                    if (r12.ᛸᛳᛶᲁ == 0 && !r12.ᛸᛴᲈᛳ()) {
                        ᲈᲇᛱᛵ r0 = (ᲈᲇᛱᛵ) arrayList2.get(0);
                        ᲈᲇᛱᛵ r3 = (ᲈᲇᛱᛵ) arrayList3.get(0);
                        int i22 = r0.ᛲᛲᛸᲈ + r7.ᛴᛱᛲᛵ;
                        int i23 = r3.ᛲᛲᛸᲈ + r8.ᛴᛱᛲᛵ;
                        r7.ᛸᛲᛵᲁ(i22);
                        r8.ᛸᛲᛵᲁ(i23);
                        r2.ᛸᛲᛵᲁ(i23 - i22);
                        return;
                    }
                }
                if (!r2.ᲀᛵᛵᲁ && this.ᛸᛲᛵᲁ == 3 && this.ᛶᛴᛵᲁ == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    int iMin = Math.min((((ᲈᲇᛱᛵ) arrayList3.get(0)).ᛲᛲᛸᲈ + r8.ᛴᛱᛲᛵ) - (((ᲈᲇᛱᛵ) arrayList2.get(0)).ᛲᛲᛸᲈ + r7.ᛴᛱᛲᛵ), r2.ᛶᛲᲁᲀ);
                    ᛷᛶᲈᛲ r13 = this.ᲈᛵᲇᛶ;
                    int i24 = r13.ᛸᛴᲈᛳ;
                    int iMax = Math.max(r13.ᛵᲇᛴᲇ, iMin);
                    if (i24 > 0) {
                        iMax = Math.min(i24, iMax);
                    }
                    r2.ᛸᛲᛵᲁ(iMax);
                }
                if (r2.ᲀᛵᛵᲁ) {
                    ᲈᲇᛱᛵ r14 = (ᲈᲇᛱᛵ) arrayList2.get(0);
                    ᲈᲇᛱᛵ r15 = (ᲈᲇᛱᛵ) arrayList3.get(0);
                    int i25 = r14.ᛲᛲᛸᲈ;
                    int i26 = r7.ᛴᛱᛲᛵ + i25;
                    int i27 = r15.ᛲᛲᛸᲈ;
                    int i28 = r8.ᛴᛱᛲᛵ + i27;
                    float f8 = this.ᲈᛵᲇᛶ.ᲈᛴᛸᲀ;
                    if (r14 == r15) {
                        f8 = f;
                    } else {
                        i25 = i26;
                        i27 = i28;
                    }
                    r7.ᛸᛲᛵᲁ((int) ((((i27 - i25) - r2.ᛲᛲᛸᲈ) * f8) + i25 + f));
                    r8.ᛸᛲᛵᲁ(r7.ᛲᛲᛸᲈ + r2.ᛲᛲᛸᲈ);
                }
            }
        }
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final boolean ᛷᲈᛸᲀ() {
        return this.ᛸᛲᛵᲁ != 3 || this.ᲈᛵᲇᛶ.ᛸᛳᛶᲁ == 0;
    }

    public final void ᲁᛱᲇᛳ() {
        this.ᛲᛲᛸᲈ = false;
        ᲈᲇᛱᛵ r1 = this.ᲁᲈᲁᛶ;
        r1.ᲇᛲᛲᛳ();
        r1.ᲀᛵᛵᲁ = false;
        ᲈᲇᛱᛵ r2 = this.ᛸᛳᛱᛷ;
        r2.ᲇᛲᛲᛳ();
        r2.ᲀᛵᛵᲁ = false;
        this.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ = false;
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final void ᲇᛸᛵᛶ() {
        ᲈᲇᛱᛵ r0 = this.ᲁᲈᲁᛶ;
        if (r0.ᲀᛵᛵᲁ) {
            this.ᲈᛵᲇᛶ.ᲇᛳᛸᛱ = r0.ᛲᛲᛸᲈ;
        }
    }
}
