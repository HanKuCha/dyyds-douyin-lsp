package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᲇᛷᲀ implements ᛸᲈᛵᛷ {
    public int ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public ᲇᛳᲀᛷ ᲇᛲᛲᛳ;
    public ᛷᛶᲈᛲ ᲈᛵᲇᛶ;
    public final ᛵᛶᛱᛵ ᲇᛸᛵᛶ = new ᛵᛶᛱᛵ(this);
    public int ᛴᛱᛲᛵ = 0;
    public boolean ᛲᛲᛸᲈ = false;
    public final ᲈᲇᛱᛵ ᲁᲈᲁᛶ = new ᲈᲇᛱᛵ(this);
    public final ᲈᲇᛱᛵ ᛸᛳᛱᛷ = new ᲈᲇᛱᛵ(this);
    public int ᲀᛵᛵᲁ = 1;

    public ᛵᲇᛷᲀ(ᛷᛶᲈᛲ r2) {
        this.ᲈᛵᲇᛶ = r2;
    }

    public static ᲈᲇᛱᛵ ᛸᛳᛱᛷ(ᲀᲁᛷᲁ r1, int i) {
        ᲀᲁᛷᲁ r2 = r1.ᛴᛱᛲᛵ;
        if (r2 == null) {
            return null;
        }
        ᛷᛶᲈᛲ r0 = r2.ᛸᛲᛵᲁ;
        ᛵᲇᛷᲀ r3 = i == 0 ? r0.ᛸᛲᛵᲁ : r0.ᲇᛸᛵᛶ;
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r2.ᲇᛸᛵᛶ);
        if (i2 == 1 || i2 == 2) {
            return r3.ᲁᲈᲁᛶ;
        }
        if (i2 == 3 || i2 == 4) {
            return r3.ᛸᛳᛱᛷ;
        }
        return null;
    }

    public static ᲈᲇᛱᛵ ᲁᲈᲁᛶ(ᲀᲁᛷᲁ r2) {
        ᲀᲁᛷᲁ r3 = r2.ᛴᛱᛲᛵ;
        if (r3 == null) {
            return null;
        }
        ᛷᛶᲈᛲ r0 = r3.ᛸᛲᛵᲁ;
        int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r3.ᲇᛸᛵᛶ);
        if (i == 1) {
            return r0.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ;
        }
        if (i == 2) {
            return r0.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ;
        }
        if (i == 3) {
            return r0.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ;
        }
        if (i == 4) {
            return r0.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ;
        }
        if (i != 5) {
            return null;
        }
        return r0.ᲇᛸᛵᛶ.ᛷᲈᛸᲀ;
    }

    public static void ᲈᛵᲇᛶ(ᲈᲇᛱᛵ r1, ᲈᲇᛱᛵ r2, int i) {
        r1.ᲁᲈᛳᛸ.add(r2);
        r1.ᛴᛱᛲᛵ = i;
        r2.ᛷᲈᛸᲀ.add(r1);
    }

    public final int ᛲᛲᛸᲈ(int i, int i2) {
        ᛷᛶᲈᛲ r0 = this.ᲈᛵᲇᛶ;
        if (i2 == 0) {
            int i3 = r0.ᛸᛴᲈᛳ;
            int iMax = Math.max(r0.ᛵᲇᛴᲇ, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax != i) {
                return iMax;
            }
        } else {
            int i4 = r0.ᲇᲈᛷᲈ;
            int iMax2 = Math.max(r0.ᛶᛱᛳᛸ, i);
            if (i4 > 0) {
                iMax2 = Math.min(i4, i);
            }
            if (iMax2 != i) {
                return iMax2;
            }
        }
        return i;
    }

    public void ᛴᛱᛲᛵ() {
        this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ();
    }

    public boolean ᛷᲈᛸᲀ() {
        return false;
    }

    public void ᛸᛲᛵᲁ() {
        ᛷᛶᲈᛲ r0;
        ᛱᛳᲁᲇ r10;
        int i;
        ᛱᛳᲁᲇ r1;
        ᛱᛳᲁᲇ r11;
        int i2;
        ᛷᛶᲈᛲ r2 = this.ᲈᛵᲇᛶ;
        boolean z = r2.ᛶᛴᛵᲁ;
        ᛵᛶᛱᛵ r3 = this.ᲇᛸᛵᛶ;
        if (z) {
            r3.ᛸᛲᛵᲁ(r2.ᛲᛴᲁᛷ());
        }
        boolean z2 = r3.ᲀᛵᛵᲁ;
        ArrayList arrayList = r3.ᛷᲈᛸᲀ;
        ArrayList arrayList2 = r3.ᲁᲈᛳᛸ;
        ᲈᲇᛱᛵ r8 = this.ᛸᛳᛱᛷ;
        ᲈᲇᛱᛵ r9 = this.ᲁᲈᲁᛶ;
        if (!z2) {
            ᛷᛶᲈᛲ r4 = this.ᲈᛵᲇᛶ;
            int i3 = r4.ᛳᛶᲇᛵ[0];
            this.ᛸᛲᛵᲁ = i3;
            if (i3 != 3) {
                if (i3 == 4 && (r11 = r4.ᛸᛲᲁᲀ) != null && ((i2 = r11.ᛳᛶᲇᛵ[0]) == 1 || i2 == 4)) {
                    int i4 = (r11.ᛲᛴᲁᛷ() - this.ᲈᛵᲇᛶ.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ()) - this.ᲈᛵᲇᛶ.ᛷᲀᛴᛱ.ᛸᛲᛵᲁ();
                    ᲈᛵᲇᛶ(r9, r11.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ, this.ᲈᛵᲇᛶ.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ());
                    ᲈᛵᲇᛶ(r8, r11.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ, -this.ᲈᛵᲇᛶ.ᛷᲀᛴᛱ.ᛸᛲᛵᲁ());
                    r3.ᛸᛲᛵᲁ(i4);
                    return;
                }
                if (i3 == 1) {
                    r3.ᛸᛲᛵᲁ(r4.ᛲᛴᲁᛷ());
                }
            }
        } else if (this.ᛸᛲᛵᲁ == 4 && (r10 = (r0 = this.ᲈᛵᲇᛶ).ᛸᛲᲁᲀ) != null && ((i = r10.ᛳᛶᲇᛵ[0]) == 1 || i == 4)) {
            ᲈᛵᲇᛶ(r9, r10.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ, r0.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ());
            ᲈᛵᲇᛶ(r8, r10.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ, -this.ᲈᛵᲇᛶ.ᛷᲀᛴᛱ.ᛸᛲᛵᲁ());
            return;
        }
        if (r3.ᲀᛵᛵᲁ) {
            ᛷᛶᲈᛲ r5 = this.ᲈᛵᲇᛶ;
            if (r5.ᛶᛴᛵᲁ) {
                ᲀᲁᛷᲁ[] r6 = r5.ᛴᛸᲁᛷ;
                ᲀᲁᛷᲁ r7 = r6[0];
                if (r7.ᛴᛱᛲᛵ == null) {
                    ᲀᲁᛷᲁ r12 = r6[1];
                    if (r12.ᛴᛱᛲᛵ != null) {
                        ᲈᲇᛱᛵ r13 = ᲁᲈᲁᛶ(r12);
                        if (r13 != null) {
                            ᲈᛵᲇᛶ(r8, r13, -this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[1].ᛸᛲᛵᲁ());
                            ᲈᛵᲇᛶ(r9, r8, -r3.ᛲᛲᛸᲈ);
                            return;
                        }
                        return;
                    }
                    if ((r5 instanceof ᲈᛴᛷᛵ) || r5.ᛸᛲᲁᲀ == null || r5.ᛲᛲᛸᲈ(7).ᛴᛱᛲᛵ != null) {
                        return;
                    }
                    ᛷᛶᲈᛲ r14 = this.ᲈᛵᲇᛶ;
                    ᲈᛵᲇᛶ(r9, r14.ᛸᛲᲁᲀ.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ, r14.ᲇᲈᛱᛵ());
                    ᲈᛵᲇᛶ(r8, r9, r3.ᛲᛲᛸᲈ);
                    return;
                }
                if (r6[1].ᛴᛱᛲᛵ == null) {
                    ᲈᲇᛱᛵ r15 = ᲁᲈᲁᛶ(r7);
                    if (r15 != null) {
                        ᲈᛵᲇᛶ(r9, r15, this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[0].ᛸᛲᛵᲁ());
                        ᲈᛵᲇᛶ(r8, r9, r3.ᛲᛲᛸᲈ);
                        return;
                    }
                    return;
                }
                boolean z3 = r5.ᛸᛴᲈᛳ();
                ᛷᛶᲈᛲ r16 = this.ᲈᛵᲇᛶ;
                if (z3) {
                    r9.ᛴᛱᛲᛵ = r16.ᛴᛸᲁᛷ[0].ᛸᛲᛵᲁ();
                    r8.ᛴᛱᛲᛵ = -this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[1].ᛸᛲᛵᲁ();
                    return;
                }
                ᲈᲇᛱᛵ r17 = ᲁᲈᲁᛶ(r16.ᛴᛸᲁᛷ[0]);
                if (r17 != null) {
                    ᲈᛵᲇᛶ(r9, r17, this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[0].ᛸᛲᛵᲁ());
                }
                ᲈᲇᛱᛵ r18 = ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[1]);
                if (r18 != null) {
                    ᲈᛵᲇᛶ(r8, r18, -this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[1].ᛸᛲᛵᲁ());
                }
                r9.ᲈᛵᲇᛶ = true;
                r8.ᲈᛵᲇᛶ = true;
                return;
            }
        }
        if (this.ᛸᛲᛵᲁ == 3) {
            ᛷᛶᲈᛲ r19 = this.ᲈᛵᲇᛶ;
            int i5 = r19.ᛸᛳᛶᲁ;
            if (i5 == 2) {
                ᛱᛳᲁᲇ r20 = r19.ᛸᛲᲁᲀ;
                if (r20 != null) {
                    ᛵᛶᛱᛵ r21 = r20.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ;
                    arrayList2.add(r21);
                    r21.ᛷᲈᛸᲀ.add(r3);
                    r3.ᲈᛵᲇᛶ = true;
                    arrayList.add(r9);
                    arrayList.add(r8);
                }
            } else if (i5 == 3) {
                if (r19.ᲁᛵᲀᛵ == 3) {
                    r9.ᛶᛴᛵᲁ = this;
                    r8.ᛶᛴᛵᲁ = this;
                    ᛷᛵᛸᛴ r22 = r19.ᲇᛸᛵᛶ;
                    r22.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ = this;
                    r22.ᛸᛳᛱᛷ.ᛶᛴᛵᲁ = this;
                    r3.ᛶᛴᛵᲁ = this;
                    if (r19.ᲈᛴᛱᲇ()) {
                        arrayList2.add(this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ);
                        this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛷᲈᛸᲀ.add(r3);
                        ᛷᛵᛸᛴ r23 = this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                        r23.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ = this;
                        arrayList2.add(r23.ᲁᲈᲁᛶ);
                        arrayList2.add(this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ);
                        this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ.ᛷᲈᛸᲀ.add(r3);
                        this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ.ᛷᲈᛸᲀ.add(r3);
                    } else {
                        boolean z4 = this.ᲈᛵᲇᛶ.ᛸᛴᲈᛳ();
                        ᛷᛶᲈᛲ r24 = this.ᲈᛵᲇᛶ;
                        if (z4) {
                            r24.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᲁᲈᛳᛸ.add(r3);
                            arrayList.add(this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ);
                        } else {
                            r24.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᲁᲈᛳᛸ.add(r3);
                        }
                    }
                } else {
                    ᛵᛶᛱᛵ r25 = r19.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ;
                    arrayList2.add(r25);
                    r25.ᛷᲈᛸᲀ.add(r3);
                    this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ.ᛷᲈᛸᲀ.add(r3);
                    this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ.ᛷᲈᛸᲀ.add(r3);
                    r3.ᲈᛵᲇᛶ = true;
                    arrayList.add(r9);
                    arrayList.add(r8);
                    r9.ᲁᲈᛳᛸ.add(r3);
                    r8.ᲁᲈᛳᛸ.add(r3);
                }
            }
        }
        ᛷᛶᲈᛲ r26 = this.ᲈᛵᲇᛶ;
        ᲀᲁᛷᲁ[] r27 = r26.ᛴᛸᲁᛷ;
        ᲀᲁᛷᲁ r28 = r27[0];
        if (r28.ᛴᛱᛲᛵ == null) {
            ᲀᲁᛷᲁ r29 = r27[1];
            if (r29.ᛴᛱᛲᛵ != null) {
                ᲈᲇᛱᛵ r30 = ᲁᲈᲁᛶ(r29);
                if (r30 != null) {
                    ᲈᛵᲇᛶ(r8, r30, -this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[1].ᛸᛲᛵᲁ());
                    ᲇᛲᛲᛳ(r9, r8, -1, r3);
                    return;
                }
                return;
            }
            if ((r26 instanceof ᲈᛴᛷᛵ) || (r1 = r26.ᛸᛲᲁᲀ) == null) {
                return;
            }
            ᲈᛵᲇᛶ(r9, r1.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ, r26.ᲇᲈᛱᛵ());
            ᲇᛲᛲᛳ(r8, r9, 1, r3);
            return;
        }
        if (r27[1].ᛴᛱᛲᛵ == null) {
            ᲈᲇᛱᛵ r31 = ᲁᲈᲁᛶ(r28);
            if (r31 != null) {
                ᲈᛵᲇᛶ(r9, r31, this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[0].ᛸᛲᛵᲁ());
                ᲇᛲᛲᛳ(r8, r9, 1, r3);
                return;
            }
            return;
        }
        boolean z5 = r26.ᛸᛴᲈᛳ();
        ᛷᛶᲈᛲ r32 = this.ᲈᛵᲇᛶ;
        if (z5) {
            r9.ᛴᛱᛲᛵ = r32.ᛴᛸᲁᛷ[0].ᛸᛲᛵᲁ();
            r8.ᛴᛱᛲᛵ = -this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[1].ᛸᛲᛵᲁ();
            return;
        }
        ᲈᲇᛱᛵ r33 = ᲁᲈᲁᛶ(r32.ᛴᛸᲁᛷ[0]);
        ᲈᲇᛱᛵ r34 = ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[1]);
        if (r33 != null) {
            r33.ᲈᛵᲇᛶ(this);
        }
        if (r34 != null) {
            r34.ᲈᛵᲇᛶ(this);
        }
        this.ᲀᛵᛵᲁ = 4;
    }

    public long ᲀᛵᛵᲁ() {
        ᛵᛶᛱᛵ r2 = this.ᲇᛸᛵᛶ;
        if (r2.ᲀᛵᛵᲁ) {
            return r2.ᛲᛲᛸᲈ;
        }
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    public final void ᲁᲈᛳᛸ(ᲀᲁᛷᲁ r12, ᲀᲁᛷᲁ r13, int i) {
        ᛵᛶᛱᛵ r6;
        float f;
        float f2;
        int i2;
        ᲈᲇᛱᛵ r0 = ᲁᲈᲁᛶ(r12);
        ᲈᲇᛱᛵ r1 = ᲁᲈᲁᛶ(r13);
        if (r0.ᲀᛵᛵᲁ && r1.ᲀᛵᛵᲁ) {
            int i3 = r12.ᛸᛲᛵᲁ() + r0.ᛲᛲᛸᲈ;
            int i4 = r1.ᛲᛲᛸᲈ - r13.ᛸᛲᛵᲁ();
            int i5 = i4 - i3;
            ᛵᛶᛱᛵ r3 = this.ᲇᛸᛵᛶ;
            if (!r3.ᲀᛵᛵᲁ && this.ᛸᛲᛵᲁ == 3) {
                int i6 = this.ᛶᛴᛵᲁ;
                if (i6 == 0) {
                    r3.ᛸᛲᛵᲁ(ᛲᛲᛸᲈ(i5, i));
                } else if (i6 == 1) {
                    r3.ᛸᛲᛵᲁ(Math.min(ᛲᛲᛸᲈ(r3.ᛶᛲᲁᲀ, i), i5));
                } else if (i6 == 2) {
                    ᛷᛶᲈᛲ r4 = this.ᲈᛵᲇᛶ;
                    ᛱᛳᲁᲇ r7 = r4.ᛸᛲᲁᲀ;
                    if (r7 != null) {
                        ᛵᛶᛱᛵ r8 = (i == 0 ? r7.ᛸᛲᛵᲁ : r7.ᲇᛸᛵᛶ).ᲇᛸᛵᛶ;
                        if (r8.ᲀᛵᛵᲁ) {
                            r3.ᛸᛲᛵᲁ(ᛲᛲᛸᲈ((int) ((r8.ᛲᛲᛸᲈ * (i == 0 ? r4.ᲈᛴᛱᲇ : r4.ᛳᲈᲁᛲ)) + 0.5f), i));
                        }
                    }
                } else if (i6 == 3) {
                    ᛷᛶᲈᛲ r5 = this.ᲈᛵᲇᛶ;
                    ᛵᲇᛷᲀ r9 = r5.ᛸᛲᛵᲁ;
                    if (r9.ᛸᛲᛵᲁ == 3 && r9.ᛶᛴᛵᲁ == 3) {
                        ᛷᛵᛸᛴ r10 = r5.ᲇᛸᛵᛶ;
                        if (r10.ᛸᛲᛵᲁ != 3 || r10.ᛶᛴᛵᲁ != 3) {
                            if (i == 0) {
                                r9 = r5.ᲇᛸᛵᛶ;
                            }
                            r6 = r9.ᲇᛸᛵᛶ;
                            if (r6.ᲀᛵᛵᲁ) {
                                f = r5.ᛳᛱᲈᛳ;
                                f2 = r6.ᛲᛲᛸᲈ;
                                if (i == 1) {
                                    i2 = (int) ((f2 / f) + 0.5f);
                                } else {
                                    i2 = (int) ((f * f2) + 0.5f);
                                }
                                r3.ᛸᛲᛵᲁ(i2);
                            }
                        }
                    } else {
                        if (i == 0) {
                            r9 = r5.ᲇᛸᛵᛶ;
                        }
                        r6 = r9.ᲇᛸᛵᛶ;
                        if (r6.ᲀᛵᛵᲁ) {
                            f = r5.ᛳᛱᲈᛳ;
                            f2 = r6.ᛲᛲᛸᲈ;
                            if (i == 1) {
                                i2 = (int) ((f2 / f) + 0.5f);
                            } else {
                                i2 = (int) ((f * f2) + 0.5f);
                            }
                            r3.ᛸᛲᛵᲁ(i2);
                        }
                    }
                }
            }
            if (r3.ᲀᛵᛵᲁ) {
                int i7 = r3.ᛲᛲᛸᲈ;
                ᲈᲇᛱᛵ r11 = this.ᛸᛳᛱᛷ;
                ᲈᲇᛱᛵ r14 = this.ᲁᲈᲁᛶ;
                if (i7 == i5) {
                    r14.ᛸᛲᛵᲁ(i3);
                    r11.ᛸᛲᛵᲁ(i4);
                    return;
                }
                ᛷᛶᲈᛲ r15 = this.ᲈᛵᲇᛶ;
                float f3 = i == 0 ? r15.ᲈᛴᛸᲀ : r15.ᛸᛲᛱᲀ;
                if (r0 == r1) {
                    i3 = r0.ᛲᛲᛸᲈ;
                    i4 = r1.ᛲᛲᛸᲈ;
                    f3 = 0.5f;
                }
                r14.ᛸᛲᛵᲁ((int) ((((i4 - i3) - i7) * f3) + i3 + 0.5f));
                r11.ᛸᛲᛵᲁ(r14.ᛲᛲᛸᲈ + r3.ᛲᛲᛸᲈ);
            }
        }
    }

    public final void ᲇᛲᛲᛳ(ᲈᲇᛱᛵ r2, ᲈᲇᛱᛵ r3, int i, ᛵᛶᛱᛵ r5) {
        r2.ᲁᲈᛳᛸ.add(r3);
        r2.ᲁᲈᛳᛸ.add(this.ᲇᛸᛵᛶ);
        r2.ᲁᲈᲁᛶ = i;
        r2.ᛸᛳᛱᛷ = r5;
        r3.ᛷᲈᛸᲀ.add(r2);
        r5.ᛷᲈᛸᲀ.add(r2);
    }

    public void ᲇᛸᛵᛶ() {
        ᛷᛶᲈᛲ r0 = this.ᲈᛵᲇᛶ;
        int i = ((ᛷᛲᛷᛸ) r0).ᛷᛵᲈᛱ;
        ᲈᲇᛱᛵ r3 = this.ᲁᲈᲁᛶ;
        if (i == 1) {
            r0.ᲇᛳᛸᛱ = r3.ᛲᛲᛸᲈ;
        } else {
            r0.ᛷᲇᛲᛷ = r3.ᛲᛲᛸᲈ;
        }
    }
}
