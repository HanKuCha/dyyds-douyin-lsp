package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛵᛸᛴ extends ᛵᲇᛷᲀ {
    public ᲈᲇᛱᛵ ᛷᲈᛸᲀ;
    public ᲇᛳᲀᛸ ᲁᲈᛳᛸ;

    public final String toString() {
        return "VerticalRun " + this.ᲈᛵᲇᛶ.ᛲᛲᛱᲀ;
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final void ᛴᛱᛲᛵ() {
        this.ᲇᛲᛲᛳ = null;
        this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ();
        this.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ();
        this.ᛷᲈᛸᲀ.ᲇᛲᛲᛳ();
        this.ᲇᛸᛵᛶ.ᲇᛲᛲᛳ();
        this.ᛲᛲᛸᲈ = false;
    }

    public final void ᛶᛲᲁᲀ() {
        this.ᛲᛲᛸᲈ = false;
        ᲈᲇᛱᛵ r1 = this.ᲁᲈᲁᛶ;
        r1.ᲇᛲᛲᛳ();
        r1.ᲀᛵᛵᲁ = false;
        ᲈᲇᛱᛵ r2 = this.ᛸᛳᛱᛷ;
        r2.ᲇᛲᛲᛳ();
        r2.ᲀᛵᛵᲁ = false;
        ᲈᲇᛱᛵ r3 = this.ᛷᲈᛸᲀ;
        r3.ᲇᛲᛲᛳ();
        r3.ᲀᛵᛵᲁ = false;
        this.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ = false;
    }

    @Override // yyds.ᛸᲈᛵᛷ
    public final void ᛶᛴᛵᲁ(ᛸᲈᛵᛷ r11) {
        float f;
        float f2;
        float f3;
        int i;
        if (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(this.ᲀᛵᛵᲁ) == 3) {
            ᛷᛶᲈᛲ r12 = this.ᲈᛵᲇᛶ;
            ᲁᲈᛳᛸ(r12.ᲁᛱᲀᲈ, r12.ᛵᛱᛲᛴ, 1);
            return;
        }
        ᛵᛶᛱᛵ r13 = this.ᲇᛸᛵᛶ;
        if (r13.ᲇᛲᛲᛳ && !r13.ᲀᛵᛵᲁ && this.ᛸᛲᛵᲁ == 3) {
            ᛷᛶᲈᛲ r2 = this.ᲈᛵᲇᛶ;
            int i2 = r2.ᲁᛵᲀᛵ;
            if (i2 == 2) {
                ᛱᛳᲁᲇ r5 = r2.ᛸᛲᲁᲀ;
                if (r5 != null) {
                    ᛵᛶᛱᛵ r6 = r5.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ;
                    if (r6.ᲀᛵᛵᲁ) {
                        r13.ᛸᛲᛵᲁ((int) ((r6.ᛲᛲᛸᲈ * r2.ᛳᲈᲁᛲ) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                ᛵᛶᛱᛵ r7 = r2.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ;
                if (r7.ᲀᛵᛵᲁ) {
                    int i3 = r2.ᛷᲀᛸᛶ;
                    if (i3 != -1) {
                        if (i3 == 0) {
                            f3 = r7.ᛲᛲᛸᲈ * r2.ᛳᛱᲈᛳ;
                            i = (int) (f3 + 0.5f);
                        } else if (i3 != 1) {
                            i = 0;
                        } else {
                            f = r7.ᛲᛲᛸᲈ;
                            f2 = r2.ᛳᛱᲈᛳ;
                        }
                        r13.ᛸᛲᛵᲁ(i);
                    } else {
                        f = r7.ᛲᛲᛸᲈ;
                        f2 = r2.ᛳᛱᲈᛳ;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    r13.ᛸᛲᛵᲁ(i);
                }
            }
        }
        ᲈᲇᛱᛵ r3 = this.ᲁᲈᲁᛶ;
        boolean z = r3.ᲇᛲᛲᛳ;
        ArrayList arrayList = r3.ᲁᲈᛳᛸ;
        if (z) {
            ᲈᲇᛱᛵ r8 = this.ᛸᛳᛱᛷ;
            boolean z2 = r8.ᲇᛲᛲᛳ;
            ArrayList arrayList2 = r8.ᲁᲈᛳᛸ;
            if (z2) {
                if (r3.ᲀᛵᛵᲁ && r8.ᲀᛵᛵᲁ && r13.ᲀᛵᛵᲁ) {
                    return;
                }
                if (!r13.ᲀᛵᛵᲁ && this.ᛸᛲᛵᲁ == 3) {
                    ᛷᛶᲈᛲ r9 = this.ᲈᛵᲇᛶ;
                    if (r9.ᛸᛳᛶᲁ == 0 && !r9.ᲈᛴᛱᲇ()) {
                        ᲈᲇᛱᛵ r10 = (ᲈᲇᛱᛵ) arrayList.get(0);
                        ᲈᲇᛱᛵ r0 = (ᲈᲇᛱᛵ) arrayList2.get(0);
                        int i4 = r10.ᛲᛲᛸᲈ + r3.ᛴᛱᛲᛵ;
                        int i5 = r0.ᛲᛲᛸᲈ + r8.ᛴᛱᛲᛵ;
                        r3.ᛸᛲᛵᲁ(i4);
                        r8.ᛸᛲᛵᲁ(i5);
                        r13.ᛸᛲᛵᲁ(i5 - i4);
                        return;
                    }
                }
                if (!r13.ᲀᛵᛵᲁ && this.ᛸᛲᛵᲁ == 3 && this.ᛶᛴᛵᲁ == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    ᲈᲇᛱᛵ r1 = (ᲈᲇᛱᛵ) arrayList.get(0);
                    int i6 = (((ᲈᲇᛱᛵ) arrayList2.get(0)).ᛲᛲᛸᲈ + r8.ᛴᛱᛲᛵ) - (r1.ᛲᛲᛸᲈ + r3.ᛴᛱᛲᛵ);
                    int i7 = r13.ᛶᛲᲁᲀ;
                    if (i6 < i7) {
                        r13.ᛸᛲᛵᲁ(i6);
                    } else {
                        r13.ᛸᛲᛵᲁ(i7);
                    }
                }
                if (!r13.ᲀᛵᛵᲁ || arrayList.size() <= 0 || arrayList2.size() <= 0) {
                    return;
                }
                ᲈᲇᛱᛵ r4 = (ᲈᲇᛱᛵ) arrayList.get(0);
                ᲈᲇᛱᛵ r14 = (ᲈᲇᛱᛵ) arrayList2.get(0);
                int i8 = r4.ᛲᛲᛸᲈ;
                int i9 = r3.ᛴᛱᛲᛵ + i8;
                int i10 = r14.ᛲᛲᛸᲈ;
                int i11 = r8.ᛴᛱᛲᛵ + i10;
                float f4 = this.ᲈᛵᲇᛶ.ᛸᛲᛱᲀ;
                if (r4 == r14) {
                    f4 = 0.5f;
                } else {
                    i8 = i9;
                    i10 = i11;
                }
                r3.ᛸᛲᛵᲁ((int) ((((i10 - i8) - r13.ᛲᛲᛸᲈ) * f4) + i8 + 0.5f));
                r8.ᛸᛲᛵᲁ(r3.ᛲᛲᛸᲈ + r13.ᛲᛲᛸᲈ);
            }
        }
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final boolean ᛷᲈᛸᲀ() {
        return this.ᛸᛲᛵᲁ != 3 || this.ᲈᛵᲇᛶ.ᲁᛵᲀᛵ == 0;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0233  */
    /* JADX WARN: Code duplicated, block: B:103:0x024b  */
    /* JADX WARN: Code duplicated, block: B:105:0x025f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0264  */
    /* JADX WARN: Code duplicated, block: B:111:0x026f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0276  */
    /* JADX WARN: Code duplicated, block: B:114:0x027c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0292  */
    /* JADX WARN: Code duplicated, block: B:119:0x029b  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:123:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:128:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:142:0x031b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0324  */
    /* JADX WARN: Code duplicated, block: B:147:0x032c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0332  */
    /* JADX WARN: Code duplicated, block: B:152:0x034a  */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0225  */
    @Override // yyds.ᛵᲇᛷᲀ
    public final void ᛸᛲᛵᲁ() {
        ᛷᛶᲈᛲ r1;
        ᛱᛳᲁᲇ r10;
        ᛷᛶᲈᛲ r2;
        ᲀᲁᛷᲁ[] r3;
        ᲀᲁᛷᲁ r12;
        ᲀᲁᛷᲁ r11;
        ᲀᲁᛷᲁ r4;
        ᛱᛳᲁᲇ r5;
        ᛷᛶᲈᛲ r0;
        ᛴᛵᲀᛵ r6;
        ᲈᲇᛱᛵ r7;
        ᲈᲇᛱᛵ r8;
        ᲈᲇᛱᛵ r9;
        ᛷᛶᲈᛲ r13;
        ᛴᛵᲀᛵ r14;
        boolean z;
        ᛷᛶᲈᛲ r15;
        ᲈᲇᛱᛵ r16;
        ᲈᲇᛱᛵ r17;
        ᛱᛳᲁᲇ r18;
        ᲈᲇᛱᛵ r19 = this.ᛷᲈᛸᲀ;
        ᛷᛶᲈᛲ r20 = this.ᲈᛵᲇᛶ;
        boolean z2 = r20.ᛶᛴᛵᲁ;
        ᛵᛶᛱᛵ r21 = this.ᲇᛸᛵᛶ;
        if (z2) {
            r21.ᛸᛲᛵᲁ(r20.ᛸᛳᛱᛷ());
        }
        boolean z3 = r21.ᲀᛵᛵᲁ;
        ArrayList arrayList = r21.ᛷᲈᛸᲀ;
        ArrayList arrayList2 = r21.ᲁᲈᛳᛸ;
        ᲈᲇᛱᛵ r22 = this.ᛸᛳᛱᛷ;
        ᲈᲇᛱᛵ r23 = this.ᲁᲈᲁᛶ;
        if (!z3) {
            ᛷᛶᲈᛲ r24 = this.ᲈᛵᲇᛶ;
            this.ᛸᛲᛵᲁ = r24.ᛳᛶᲇᛵ[1];
            if (r24.ᲇᛵᲀᛷ) {
                this.ᲁᲈᛳᛸ = new ᲇᛳᲀᛸ(this);
            }
            int i = this.ᛸᛲᛵᲁ;
            if (i != 3) {
                if (i == 4 && (r18 = this.ᲈᛵᲇᛶ.ᛸᛲᲁᲀ) != null && r18.ᛳᛶᲇᛵ[1] == 1) {
                    int i2 = (r18.ᛸᛳᛱᛷ() - this.ᲈᛵᲇᛶ.ᲁᛱᲀᲈ.ᛸᛲᛵᲁ()) - this.ᲈᛵᲇᛶ.ᛵᛱᛲᛴ.ᛸᛲᛵᲁ();
                    ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r23, r18.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ, this.ᲈᛵᲇᛶ.ᲁᛱᲀᲈ.ᛸᛲᛵᲁ());
                    ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r22, r18.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ, -this.ᲈᛵᲇᛶ.ᛵᛱᛲᛴ.ᛸᛲᛵᲁ());
                    r21.ᛸᛲᛵᲁ(i2);
                    return;
                }
                if (i == 1) {
                    r21.ᛸᛲᛵᲁ(this.ᲈᛵᲇᛶ.ᛸᛳᛱᛷ());
                }
            }
        } else if (this.ᛸᛲᛵᲁ == 4 && (r10 = (r1 = this.ᲈᛵᲇᛶ).ᛸᛲᲁᲀ) != null && r10.ᛳᛶᲇᛵ[1] == 1) {
            ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r23, r10.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ, r1.ᲁᛱᲀᲈ.ᛸᛲᛵᲁ());
            ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r22, r10.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ, -this.ᲈᛵᲇᛶ.ᛵᛱᛲᛴ.ᛸᛲᛵᲁ());
            return;
        }
        if (!r21.ᲀᛵᛵᲁ) {
            if (this.ᛸᛲᛵᲁ == 3) {
                ᛷᛶᲈᛲ r25 = this.ᲈᛵᲇᛶ;
                int i3 = r25.ᲁᛵᲀᛵ;
                if (i3 == 2) {
                    ᛱᛳᲁᲇ r26 = r25.ᛸᛲᲁᲀ;
                    if (r26 != null) {
                        ᛵᛶᛱᛵ r27 = r26.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ;
                        arrayList2.add(r27);
                        r27.ᛷᲈᛸᲀ.add(r21);
                        r21.ᲈᛵᲇᛶ = true;
                        arrayList.add(r23);
                        arrayList.add(r22);
                    }
                } else if (i3 == 3 && !r25.ᲈᛴᛱᲇ()) {
                    ᛷᛶᲈᛲ r28 = this.ᲈᛵᲇᛶ;
                    if (r28.ᛸᛳᛶᲁ != 3) {
                        ᛵᛶᛱᛵ r29 = r28.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ;
                        arrayList2.add(r29);
                        r29.ᛷᲈᛸᲀ.add(r21);
                        r21.ᲈᛵᲇᛶ = true;
                        arrayList.add(r23);
                        arrayList.add(r22);
                    }
                }
            }
            r2 = this.ᲈᛵᲇᛶ;
            r3 = r2.ᛴᛸᲁᛷ;
            r12 = r3[2];
            if (r12.ᛴᛱᛲᛵ != null) {
                r11 = r3[3];
                if (r11.ᛴᛱᛲᛵ != null) {
                    r8 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(r11);
                    if (r8 != null) {
                        ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r22, r8, -this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[3].ᛸᛲᛵᲁ());
                        ᲇᛲᛲᛳ(r23, r22, -1, r21);
                        if (this.ᲈᛵᲇᛶ.ᲇᛵᲀᛷ) {
                            ᲇᛲᛲᛳ(r19, r23, 1, this.ᲁᲈᛳᛸ);
                        }
                    }
                } else {
                    r4 = r3[4];
                    if (r4.ᛴᛱᛲᛵ != null) {
                        r7 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(r4);
                        if (r7 != null) {
                            ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r19, r7, 0);
                            ᲇᛲᛲᛳ(r23, r19, -1, this.ᲁᲈᛳᛸ);
                            ᲇᛲᛲᛳ(r22, r23, 1, r21);
                        }
                    } else if (!(r2 instanceof ᲈᛴᛷᛵ) && (r5 = r2.ᛸᛲᲁᲀ) != null) {
                        ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r23, r5.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ, r2.ᛵᛷᛶ());
                        ᲇᛲᛲᛳ(r22, r23, 1, r21);
                        if (this.ᲈᛵᲇᛶ.ᲇᛵᲀᛷ) {
                            ᲇᛲᛲᛳ(r19, r23, 1, this.ᲁᲈᛳᛸ);
                        }
                        if (this.ᛸᛲᛵᲁ == 3) {
                            r0 = this.ᲈᛵᲇᛶ;
                            if (r0.ᛳᛱᲈᛳ > 0.0f) {
                                r6 = r0.ᛸᛲᛵᲁ;
                                if (r6.ᛸᛲᛵᲁ == 3) {
                                    r6.ᲇᛸᛵᛶ.ᛷᲈᛸᲀ.add(r21);
                                    arrayList2.add(this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ);
                                    r21.ᛶᛴᛵᲁ = this;
                                }
                            }
                        }
                    }
                }
            } else if (r3[3].ᛴᛱᛲᛵ != null) {
                z = r2.ᲈᛴᛱᲇ();
                r15 = this.ᲈᛵᲇᛶ;
                if (z) {
                    r23.ᛴᛱᛲᛵ = r15.ᛴᛸᲁᛷ[2].ᛸᛲᛵᲁ();
                    r22.ᛴᛱᛲᛵ = -this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[3].ᛸᛲᛵᲁ();
                } else {
                    r16 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(r15.ᛴᛸᲁᛷ[2]);
                    r17 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[3]);
                    if (r16 != null) {
                        r16.ᲈᛵᲇᛶ(this);
                    }
                    if (r17 != null) {
                        r17.ᲈᛵᲇᛶ(this);
                    }
                    this.ᲀᛵᛵᲁ = 4;
                }
                if (this.ᲈᛵᲇᛶ.ᲇᛵᲀᛷ) {
                    ᲇᛲᛲᛳ(r19, r23, 1, this.ᲁᲈᛳᛸ);
                }
            } else {
                r9 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(r12);
                if (r9 != null) {
                    ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r23, r9, this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[2].ᛸᛲᛵᲁ());
                    ᲇᛲᛲᛳ(r22, r23, 1, r21);
                    if (this.ᲈᛵᲇᛶ.ᲇᛵᲀᛷ) {
                        ᲇᛲᛲᛳ(r19, r23, 1, this.ᲁᲈᛳᛸ);
                    }
                    if (this.ᛸᛲᛵᲁ == 3) {
                        r13 = this.ᲈᛵᲇᛶ;
                        if (r13.ᛳᛱᲈᛳ > 0.0f) {
                            r14 = r13.ᛸᛲᛵᲁ;
                            if (r14.ᛸᛲᛵᲁ == 3) {
                                r14.ᲇᛸᛵᛶ.ᛷᲈᛸᲀ.add(r21);
                                arrayList2.add(this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ);
                                r21.ᛶᛴᛵᲁ = this;
                            }
                        }
                    }
                }
            }
            if (arrayList2.size() == 0) {
                r21.ᲇᛲᛲᛳ = true;
            }
        }
        ᛷᛶᲈᛲ r30 = this.ᲈᛵᲇᛶ;
        if (r30.ᛶᛴᛵᲁ) {
            ᲀᲁᛷᲁ[] r31 = r30.ᛴᛸᲁᛷ;
            ᲀᲁᛷᲁ r32 = r31[2];
            if (r32.ᛴᛱᛲᛵ != null) {
                if (r31[3].ᛴᛱᛲᛵ == null) {
                    ᲈᲇᛱᛵ r33 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(r32);
                    if (r33 != null) {
                        ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r23, r33, this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[2].ᛸᛲᛵᲁ());
                        ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r22, r23, r21.ᛲᛲᛸᲈ);
                        ᛷᛶᲈᛲ r110 = this.ᲈᛵᲇᛶ;
                        if (r110.ᲇᛵᲀᛷ) {
                            ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r19, r23, r110.ᛲᲁᛷᛶ);
                            return;
                        }
                        return;
                    }
                    return;
                }
                boolean z4 = r30.ᲈᛴᛱᲇ();
                ᛷᛶᲈᛲ r34 = this.ᲈᛵᲇᛶ;
                if (z4) {
                    r23.ᛴᛱᛲᛵ = r34.ᛴᛸᲁᛷ[2].ᛸᛲᛵᲁ();
                    r22.ᛴᛱᛲᛵ = -this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[3].ᛸᛲᛵᲁ();
                } else {
                    ᲈᲇᛱᛵ r35 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(r34.ᛴᛸᲁᛷ[2]);
                    if (r35 != null) {
                        ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r23, r35, this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[2].ᛸᛲᛵᲁ());
                    }
                    ᲈᲇᛱᛵ r36 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[3]);
                    if (r36 != null) {
                        ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r22, r36, -this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[3].ᛸᛲᛵᲁ());
                    }
                    r23.ᲈᛵᲇᛶ = true;
                    r22.ᲈᛵᲇᛶ = true;
                }
                ᛷᛶᲈᛲ r111 = this.ᲈᛵᲇᛶ;
                if (r111.ᲇᛵᲀᛷ) {
                    ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r19, r23, r111.ᛲᲁᛷᛶ);
                    return;
                }
                return;
            }
            ᲀᲁᛷᲁ r37 = r31[3];
            if (r37.ᛴᛱᛲᛵ != null) {
                ᲈᲇᛱᛵ r38 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(r37);
                if (r38 != null) {
                    ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r22, r38, -this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[3].ᛸᛲᛵᲁ());
                    ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r23, r22, -r21.ᛲᛲᛸᲈ);
                }
                ᛷᛶᲈᛲ r112 = this.ᲈᛵᲇᛶ;
                if (r112.ᲇᛵᲀᛷ) {
                    ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r19, r23, r112.ᛲᲁᛷᛶ);
                    return;
                }
                return;
            }
            ᲀᲁᛷᲁ r39 = r31[4];
            if (r39.ᛴᛱᛲᛵ != null) {
                ᲈᲇᛱᛵ r40 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(r39);
                if (r40 != null) {
                    ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r19, r40, 0);
                    ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r23, r19, -this.ᲈᛵᲇᛶ.ᛲᲁᛷᛶ);
                    ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r22, r23, r21.ᛲᛲᛸᲈ);
                    return;
                }
                return;
            }
            if ((r30 instanceof ᲈᛴᛷᛵ) || r30.ᛸᛲᲁᲀ == null || r30.ᛲᛲᛸᲈ(7).ᛴᛱᛲᛵ != null) {
                return;
            }
            ᛷᛶᲈᛲ r41 = this.ᲈᛵᲇᛶ;
            ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r23, r41.ᛸᛲᲁᲀ.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ, r41.ᛵᛷᛶ());
            ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r22, r23, r21.ᛲᛲᛸᲈ);
            ᛷᛶᲈᛲ r113 = this.ᲈᛵᲇᛶ;
            if (r113.ᲇᛵᲀᛷ) {
                ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r19, r23, r113.ᛲᲁᛷᛶ);
                return;
            }
            return;
        }
        r21.ᲈᛵᲇᛶ(this);
        r2 = this.ᲈᛵᲇᛶ;
        r3 = r2.ᛴᛸᲁᛷ;
        r12 = r3[2];
        if (r12.ᛴᛱᛲᛵ != null) {
            r11 = r3[3];
            if (r11.ᛴᛱᛲᛵ != null) {
                r8 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(r11);
                if (r8 != null) {
                    ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r22, r8, -this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[3].ᛸᛲᛵᲁ());
                    ᲇᛲᛲᛳ(r23, r22, -1, r21);
                    if (this.ᲈᛵᲇᛶ.ᲇᛵᲀᛷ) {
                        ᲇᛲᛲᛳ(r19, r23, 1, this.ᲁᲈᛳᛸ);
                    }
                }
            } else {
                r4 = r3[4];
                if (r4.ᛴᛱᛲᛵ != null) {
                    r7 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(r4);
                    if (r7 != null) {
                        ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r19, r7, 0);
                        ᲇᛲᛲᛳ(r23, r19, -1, this.ᲁᲈᛳᛸ);
                        ᲇᛲᛲᛳ(r22, r23, 1, r21);
                    }
                } else if (!(r2 instanceof ᲈᛴᛷᛵ)) {
                    ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r23, r5.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ, r2.ᛵᛷᛶ());
                    ᲇᛲᛲᛳ(r22, r23, 1, r21);
                    if (this.ᲈᛵᲇᛶ.ᲇᛵᲀᛷ) {
                        ᲇᛲᛲᛳ(r19, r23, 1, this.ᲁᲈᛳᛸ);
                    }
                    if (this.ᛸᛲᛵᲁ == 3) {
                        r0 = this.ᲈᛵᲇᛶ;
                        if (r0.ᛳᛱᲈᛳ > 0.0f) {
                            r6 = r0.ᛸᛲᛵᲁ;
                            if (r6.ᛸᛲᛵᲁ == 3) {
                                r6.ᲇᛸᛵᛶ.ᛷᲈᛸᲀ.add(r21);
                                arrayList2.add(this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ);
                                r21.ᛶᛴᛵᲁ = this;
                            }
                        }
                    }
                }
            }
        } else if (r3[3].ᛴᛱᛲᛵ != null) {
            z = r2.ᲈᛴᛱᲇ();
            r15 = this.ᲈᛵᲇᛶ;
            if (z) {
                r23.ᛴᛱᛲᛵ = r15.ᛴᛸᲁᛷ[2].ᛸᛲᛵᲁ();
                r22.ᛴᛱᛲᛵ = -this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[3].ᛸᛲᛵᲁ();
            } else {
                r16 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(r15.ᛴᛸᲁᛷ[2]);
                r17 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[3]);
                if (r16 != null) {
                    r16.ᲈᛵᲇᛶ(this);
                }
                if (r17 != null) {
                    r17.ᲈᛵᲇᛶ(this);
                }
                this.ᲀᛵᛵᲁ = 4;
            }
            if (this.ᲈᛵᲇᛶ.ᲇᛵᲀᛷ) {
                ᲇᛲᛲᛳ(r19, r23, 1, this.ᲁᲈᛳᛸ);
            }
        } else {
            r9 = ᛵᲇᛷᲀ.ᲁᲈᲁᛶ(r12);
            if (r9 != null) {
                ᛵᲇᛷᲀ.ᲈᛵᲇᛶ(r23, r9, this.ᲈᛵᲇᛶ.ᛴᛸᲁᛷ[2].ᛸᛲᛵᲁ());
                ᲇᛲᛲᛳ(r22, r23, 1, r21);
                if (this.ᲈᛵᲇᛶ.ᲇᛵᲀᛷ) {
                    ᲇᛲᛲᛳ(r19, r23, 1, this.ᲁᲈᛳᛸ);
                }
                if (this.ᛸᛲᛵᲁ == 3) {
                    r13 = this.ᲈᛵᲇᛶ;
                    if (r13.ᛳᛱᲈᛳ > 0.0f) {
                        r14 = r13.ᛸᛲᛵᲁ;
                        if (r14.ᛸᛲᛵᲁ == 3) {
                            r14.ᲇᛸᛵᛶ.ᛷᲈᛸᲀ.add(r21);
                            arrayList2.add(this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ);
                            r21.ᛶᛴᛵᲁ = this;
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            r21.ᲇᛲᛲᛳ = true;
        }
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final void ᲇᛸᛵᛶ() {
        ᲈᲇᛱᛵ r0 = this.ᲁᲈᲁᛶ;
        if (r0.ᲀᛵᛵᲁ) {
            this.ᲈᛵᲇᛶ.ᛷᲇᛲᛷ = r0.ᛲᛲᛸᲈ;
        }
    }
}
