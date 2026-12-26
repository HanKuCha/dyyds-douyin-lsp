package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛴᛷᛵ extends ᛷᛶᲈᛲ {
    public int ᛲᛶᲀᲀ;
    public int ᛲᛸᛱᛷ;
    public int ᛷᛵᲈᛱ;
    public ᛷᛶᲈᛲ[] ᛸᛸᛶᲈ;
    public boolean ᲇᲀᛵᛴ;
    public boolean ᲈᲇᛱᲀ;

    @Override // yyds.ᛷᛶᲈᛲ
    public final String toString() {
        String strConcat = ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder("[Barrier] "), this.ᛲᛲᛱᲀ, " {");
        for (int i = 0; i < this.ᛲᛸᛱᛷ; i++) {
            ᛷᛶᲈᛲ r2 = this.ᛸᛸᛶᲈ[i];
            if (i > 0) {
                strConcat = strConcat.concat(", ");
            }
            strConcat = strConcat + r2.ᛲᛲᛱᲀ;
        }
        return strConcat.concat("}");
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final boolean ᛳᲈᲁᛲ() {
        return this.ᲈᲇᛱᲀ;
    }

    public final int ᛴᛸᲁᛷ() {
        int i = this.ᛲᛶᲀᲀ;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    public final boolean ᛶᛵ() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.ᛲᛸᛱᛷ;
            if (i4 >= i) {
                break;
            }
            ᛷᛶᲈᛲ r4 = this.ᛸᛸᛶᲈ[i4];
            if ((this.ᲇᲀᛵᛴ || r4.ᲇᛲᛲᛳ()) && ((((i2 = this.ᛲᛶᲀᲀ) == 0 || i2 == 1) && !r4.ᲇᲈᛷᲈ()) || (((i3 = this.ᛲᛶᲀᲀ) == 2 || i3 == 3) && !r4.ᛳᲈᲁᛲ()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.ᛲᛸᛱᛷ; i5++) {
            ᛷᛶᲈᛲ r5 = this.ᛸᛸᛶᲈ[i5];
            if (this.ᲇᲀᛵᛴ || r5.ᲇᛲᛲᛳ()) {
                if (!z2) {
                    int i6 = this.ᛲᛶᲀᲀ;
                    if (i6 == 0) {
                        iMax = r5.ᛲᛲᛸᲈ(2).ᲇᛲᛲᛳ();
                    } else if (i6 == 1) {
                        iMax = r5.ᛲᛲᛸᲈ(4).ᲇᛲᛲᛳ();
                    } else if (i6 == 2) {
                        iMax = r5.ᛲᛲᛸᲈ(3).ᲇᛲᛲᛳ();
                    } else if (i6 == 3) {
                        iMax = r5.ᛲᛲᛸᲈ(5).ᲇᛲᛲᛳ();
                    }
                    z2 = true;
                }
                int i7 = this.ᛲᛶᲀᲀ;
                if (i7 == 0) {
                    iMax = Math.min(iMax, r5.ᛲᛲᛸᲈ(2).ᲇᛲᛲᛳ());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, r5.ᛲᛲᛸᲈ(4).ᲇᛲᛲᛳ());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, r5.ᛲᛲᛸᲈ(3).ᲇᛲᛲᛳ());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, r5.ᛲᛲᛸᲈ(5).ᲇᛲᛲᛳ());
                }
            }
        }
        int i8 = iMax + this.ᛷᛵᲈᛱ;
        int i9 = this.ᛲᛶᲀᲀ;
        if (i9 == 0 || i9 == 1) {
            ᲀᲈᛳᲁ(i8, i8);
        } else {
            ᛶᲈᛸ(i8, i8);
        }
        this.ᲈᲇᛱᲀ = true;
        return true;
    }

    public final void ᲁᛳᛵᲀ(int i, ArrayList arrayList, ᛶᛵᛵᛱ r8) {
        for (int i2 = 0; i2 < this.ᛲᛸᛱᛷ; i2++) {
            ᛷᛶᲈᛲ r2 = this.ᛸᛸᛶᲈ[i2];
            ArrayList arrayList2 = r8.ᛶᛴᛵᲁ;
            if (!arrayList2.contains(r2)) {
                arrayList2.add(r2);
            }
        }
        for (int i3 = 0; i3 < this.ᛲᛸᛱᛷ; i3++) {
            ᛱᲈᛳᛲ.ᲁᲈᛳᛸ(this.ᛸᛸᛶᲈ[i3], i, arrayList, r8);
        }
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final boolean ᲇᛲᛲᛳ() {
        return true;
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final boolean ᲇᲈᛷᲈ() {
        return this.ᲈᲇᛱᲀ;
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final void ᲈᛵᲇᛶ(ᛷᛱᛸᲁ r17, boolean z) {
        boolean z2;
        int i;
        int i2;
        ᲀᲁᛷᲁ[] r2 = this.ᛴᛸᲁᛷ;
        ᲀᲁᛷᲁ r4 = this.ᛵᛸᛵᛴ;
        r2[0] = r4;
        int i3 = 2;
        ᲀᲁᛷᲁ r6 = this.ᲁᛱᲀᲈ;
        r2[2] = r6;
        ᲀᲁᛷᲁ r8 = this.ᛷᲀᛴᛱ;
        r2[1] = r8;
        ᲀᲁᛷᲁ r10 = this.ᛵᛱᛲᛴ;
        r2[3] = r10;
        for (ᲀᲁᛷᲁ r12 : r2) {
            r12.ᛸᛳᛱᛷ = r17.ᛷᲈᛸᲀ(r12);
        }
        int i4 = this.ᛲᛶᲀᲀ;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        ᲀᲁᛷᲁ r3 = r2[i4];
        if (!this.ᲈᲇᛱᲀ) {
            ᛶᛵ();
        }
        if (this.ᲈᲇᛱᲀ) {
            this.ᲈᲇᛱᲀ = false;
            int i5 = this.ᛲᛶᲀᲀ;
            if (i5 == 0 || i5 == 1) {
                r17.ᛸᛲᛵᲁ(r4.ᛸᛳᛱᛷ, this.ᲇᛳᛸᛱ);
                r17.ᛸᛲᛵᲁ(r8.ᛸᛳᛱᛷ, this.ᲇᛳᛸᛱ);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    r17.ᛸᛲᛵᲁ(r6.ᛸᛳᛱᛷ, this.ᛷᲇᛲᛷ);
                    r17.ᛸᛲᛵᲁ(r10.ᛸᛳᛱᛷ, this.ᛷᲇᛲᛷ);
                    return;
                }
                return;
            }
        }
        int i6 = 0;
        while (true) {
            if (i6 >= this.ᛲᛸᛱᛷ) {
                z2 = false;
                break;
            }
            ᛷᛶᲈᛲ r13 = this.ᛸᛸᛶᲈ[i6];
            if ((this.ᲇᲀᛵᛴ || r13.ᲇᛲᛲᛳ()) && ((((i2 = this.ᛲᛶᲀᲀ) == 0 || i2 == 1) && r13.ᛳᛶᲇᛵ[0] == 3 && r13.ᛵᛸᛵᛴ.ᛴᛱᛲᛵ != null && r13.ᛷᲀᛴᛱ.ᛴᛱᛲᛵ != null) || ((i2 == 2 || i2 == 3) && r13.ᛳᛶᲇᛵ[1] == 3 && r13.ᲁᛱᲀᲈ.ᛴᛱᛲᛵ != null && r13.ᛵᛱᛲᛴ.ᛴᛱᛲᛵ != null))) {
                z2 = true;
                break;
            }
            i6++;
        }
        boolean z3 = r4.ᲇᛸᛵᛶ() || r8.ᲇᛸᛵᛶ();
        boolean z4 = r6.ᲇᛸᛵᛶ() || r10.ᲇᛸᛵᛶ();
        int i7 = !(!z2 && (((i = this.ᛲᛶᲀᲀ) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.ᛲᛸᛱᛷ) {
            ᛷᛶᲈᛲ r14 = this.ᛸᛸᛶᲈ[i8];
            if (this.ᲇᲀᛵᛴ || r14.ᲇᛲᛲᛳ()) {
                ᛸᲈᛴᲁ r9 = r17.ᛷᲈᛸᲀ(r14.ᛴᛸᲁᛷ[this.ᛲᛶᲀᲀ]);
                ᲀᲁᛷᲁ[] r15 = r14.ᛴᛸᲁᛷ;
                int i9 = this.ᛲᛶᲀᲀ;
                ᲀᲁᛷᲁ r16 = r15[i9];
                r16.ᛸᛳᛱᛷ = r9;
                ᲀᲁᛷᲁ r7 = r16.ᛴᛱᛲᛵ;
                int i10 = (r7 == null || r7.ᛸᛲᛵᲁ != this) ? 0 : r16.ᛲᛲᛸᲈ;
                if (i9 == 0 || i9 == i3) {
                    ᛸᲈᛴᲁ r5 = r3.ᛸᛳᛱᛷ;
                    int i11 = this.ᛷᛵᲈᛱ - i10;
                    ᛷᲇᛷᲇ r18 = r17.ᲁᲈᛳᛸ();
                    ᛸᲈᛴᲁ r19 = r17.ᛶᛲᲁᲀ();
                    r19.ᛸᛳᛱᛷ = 0;
                    r18.ᲇᛲᛲᛳ(r5, r9, r19, i11);
                    r17.ᲇᛲᛲᛳ(r18);
                } else {
                    ᛸᲈᛴᲁ r110 = r3.ᛸᛳᛱᛷ;
                    int i12 = this.ᛷᛵᲈᛱ + i10;
                    ᛷᲇᛷᲇ r11 = r17.ᲁᲈᛳᛸ();
                    ᛸᲈᛴᲁ r111 = r17.ᛶᛲᲁᲀ();
                    r111.ᛸᛳᛱᛷ = 0;
                    r11.ᲈᛵᲇᛶ(r110, r9, r111, i12);
                    r17.ᲇᛲᛲᛳ(r11);
                }
                r17.ᲇᛸᛵᛶ(r3.ᛸᛳᛱᛷ, r9, this.ᛷᛵᲈᛱ + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.ᛲᛶᲀᲀ;
        if (i13 == 0) {
            r17.ᲇᛸᛵᛶ(r8.ᛸᛳᛱᛷ, r4.ᛸᛳᛱᛷ, 0, 8);
            r17.ᲇᛸᛵᛶ(r4.ᛸᛳᛱᛷ, this.ᛸᛲᲁᲀ.ᛷᲀᛴᛱ.ᛸᛳᛱᛷ, 0, 4);
            r17.ᲇᛸᛵᛶ(r4.ᛸᛳᛱᛷ, this.ᛸᛲᲁᲀ.ᛵᛸᛵᛴ.ᛸᛳᛱᛷ, 0, 0);
            return;
        }
        if (i13 == 1) {
            r17.ᲇᛸᛵᛶ(r4.ᛸᛳᛱᛷ, r8.ᛸᛳᛱᛷ, 0, 8);
            r17.ᲇᛸᛵᛶ(r4.ᛸᛳᛱᛷ, this.ᛸᛲᲁᲀ.ᛵᛸᛵᛴ.ᛸᛳᛱᛷ, 0, 4);
            r17.ᲇᛸᛵᛶ(r4.ᛸᛳᛱᛷ, this.ᛸᛲᲁᲀ.ᛷᲀᛴᛱ.ᛸᛳᛱᛷ, 0, 0);
        } else if (i13 == 2) {
            r17.ᲇᛸᛵᛶ(r10.ᛸᛳᛱᛷ, r6.ᛸᛳᛱᛷ, 0, 8);
            r17.ᲇᛸᛵᛶ(r6.ᛸᛳᛱᛷ, this.ᛸᛲᲁᲀ.ᛵᛱᛲᛴ.ᛸᛳᛱᛷ, 0, 4);
            r17.ᲇᛸᛵᛶ(r6.ᛸᛳᛱᛷ, this.ᛸᛲᲁᲀ.ᲁᛱᲀᲈ.ᛸᛳᛱᛷ, 0, 0);
        } else if (i13 == 3) {
            r17.ᲇᛸᛵᛶ(r6.ᛸᛳᛱᛷ, r10.ᛸᛳᛱᛷ, 0, 8);
            r17.ᲇᛸᛵᛶ(r6.ᛸᛳᛱᛷ, this.ᛸᛲᲁᲀ.ᲁᛱᲀᲈ.ᛸᛳᛱᛷ, 0, 4);
            r17.ᲇᛸᛵᛶ(r6.ᛸᛳᛱᛷ, this.ᛸᛲᲁᲀ.ᛵᛱᛲᛴ.ᛸᛳᛱᛷ, 0, 0);
        }
    }
}
