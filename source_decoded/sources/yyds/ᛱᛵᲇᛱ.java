package yyds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᲇᛱ {
    public int ᛲᛲᛸᲈ;
    public int ᛲᛴᲁᛷ;
    public ᛱᛲᛱᲀ ᛴᛱᛲᛵ;
    public final ᛸᛶᲇᲁ ᛵᛷᛶ;
    public int ᛵᲇᛴᲇ;
    public ᛱᛲᛲᛱ ᛶᛱᛳᛸ;
    public int ᛶᛲᲁᲀ;
    public final ᛲᛶᲀ ᛶᛴᛵᲁ;
    public int ᛷᲈᛸᲀ;
    public ArrayList ᛸᛲᛵᲁ;
    public int ᛸᛳᛱᛷ;
    public final ᛸᛶᲇᲁ ᛸᛳᛶᲁ;
    public int ᛸᛴᲈᛳ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public ᛱᛲᛱᲀ ᲁᛵᲀᛵ;
    public int ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public Object[] ᲇᛲᛲᛳ;
    public HashMap ᲇᛸᛵᛶ;
    public final ᛸᛶᲇᲁ ᲇᲈᛱᛵ;
    public boolean ᲈᛴᛱᲇ;
    public int[] ᲈᛵᲇᛶ;
    public int ᲈᛶᛱᛳ;

    public ᛱᛵᲇᛱ(ᛲᛶᲀ r4) {
        this.ᛶᛴᛵᲁ = r4;
        int[] iArr = r4.ᛴᛱᛲᛵ;
        this.ᲈᛵᲇᛶ = iArr;
        Object[] objArr = r4.ᲁᲈᲁᛶ;
        this.ᲇᛲᛲᛳ = objArr;
        this.ᛸᛲᛵᲁ = r4.ᲁᛱᲇᛳ;
        this.ᲇᛸᛵᛶ = r4.ᛲᛴᲁᛷ;
        this.ᛴᛱᛲᛵ = r4.ᲇᲈᛱᛵ;
        int i = r4.ᛲᛲᛸᲈ;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = (iArr.length / 5) - i;
        int i2 = r4.ᛸᛳᛱᛷ;
        this.ᛷᲈᛸᲀ = i2;
        this.ᲁᲈᛳᛸ = objArr.length - i2;
        this.ᛶᛲᲁᲀ = i;
        this.ᲇᲈᛱᛵ = new ᛸᛶᲇᲁ();
        this.ᛵᛷᛶ = new ᛸᛶᲇᲁ();
        this.ᛸᛳᛶᲁ = new ᛸᛶᲇᲁ();
        this.ᛵᲇᛴᲇ = i;
        this.ᛸᛴᲈᛳ = -1;
    }

    public static int ᲁᲈᲁᛶ(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    public static void ᲇᲈᛷᲈ(ᛱᛵᲇᛱ r6) {
        int i = r6.ᛸᛴᲈᛳ;
        int i2 = r6.ᛵᛷᛶ(i);
        int[] iArr = r6.ᲈᛵᲇᛶ;
        int i3 = (i2 * 5) + 1;
        int i4 = iArr[i3];
        if ((i4 & 134217728) == 0) {
            int i5 = (i4 & (-134217729)) | 134217728;
            iArr[i3] = i5;
            if ((i5 & 67108864) != 0) {
                return;
            }
            r6.ᛸᛲᲁᲀ(r6.ᛱᛸᛷᛸ(iArr, i));
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.ᲈᛶᛱᛳ + " end=" + this.ᛵᲇᛴᲇ + " size = " + ᛲᛴᲁᛷ() + " gap=" + this.ᛲᛲᛸᲈ + '-' + (this.ᛲᛲᛸᲈ + this.ᲁᲈᲁᛶ) + ')';
    }

    public final int ᛱᛸᛷᛸ(int[] iArr, int i) {
        int i2 = iArr[(ᛵᛷᛶ(i) * 5) + 2];
        return i2 > -2 ? i2 : (ᛲᛴᲁᛷ() + i2) - (-2);
    }

    public final int ᛲᛲᛸᲈ(int i) {
        return (this.ᲁᲈᛳᛸ * (i < this.ᛷᲈᛸᲀ ? 0 : 1)) + i;
    }

    public final int ᛲᛴᲁᛷ() {
        return ᲁᛱᲇᛳ() - this.ᲁᲈᲁᛶ;
    }

    public final void ᛲᲀᛳᛶ(int i) {
        ᛷᛳᲁᛵ r4;
        int i2;
        ᛷᛳᲁᛵ r5;
        int i3;
        int i4;
        int i5 = this.ᲁᲈᲁᛶ;
        int i6 = this.ᛲᛲᛸᲈ;
        if (i6 != i) {
            if (!this.ᛸᛲᛵᲁ.isEmpty()) {
                int i7 = ᲁᛱᲇᛳ() - this.ᲁᲈᲁᛶ;
                ArrayList arrayList = this.ᛸᛲᛵᲁ;
                if (i6 < i) {
                    for (int i8 = ᛵᲈᛲᲈ.ᲈᛵᲇᛶ(arrayList, i6, i7); i8 < this.ᛸᛲᛵᲁ.size() && (i3 = (r5 = (ᛷᛳᲁᛵ) this.ᛸᛲᛵᲁ.get(i8)).ᛶᛴᛵᲁ) < 0 && (i4 = i3 + i7) < i; i8++) {
                        r5.ᛶᛴᛵᲁ = i4;
                    }
                } else {
                    for (int i9 = ᛵᲈᛲᲈ.ᲈᛵᲇᛶ(arrayList, i, i7); i9 < this.ᛸᛲᛵᲁ.size() && (i2 = (r4 = (ᛷᛳᲁᛵ) this.ᛸᛲᛵᲁ.get(i9)).ᛶᛴᛵᲁ) >= 0; i9++) {
                        r4.ᛶᛴᛵᲁ = -(i7 - i2);
                    }
                }
            }
            if (i5 > 0) {
                int[] iArr = this.ᲈᛵᲇᛶ;
                int i10 = i * 5;
                int i11 = i5 * 5;
                int i12 = i6 * 5;
                if (i < i6) {
                    ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i11 + i10, i10, i12, iArr, iArr);
                } else {
                    ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i12, i12 + i11, i10 + i11, iArr, iArr);
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int i13 = ᲁᛱᲇᛳ();
            if (i6 >= i13) {
                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Check failed");
            }
            while (i6 < i13) {
                int i14 = (i6 * 5) + 2;
                int i15 = this.ᲈᛵᲇᛶ[i14];
                int i16 = i15 > -2 ? i15 : (ᛲᛴᲁᛷ() + i15) - (-2);
                if (i16 >= i) {
                    i16 = -((ᛲᛴᲁᛷ() - i16) - (-2));
                }
                if (i16 != i15) {
                    this.ᲈᛵᲇᛶ[i14] = i16;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        this.ᛲᛲᛸᲈ = i;
    }

    public final ᛷᛳᲁᛵ ᛳᲁᲇ(int i) {
        ArrayList arrayList;
        int i2;
        if (i < 0 || i >= ᛲᛴᲁᛷ() || (i2 = ᛵᲈᛲᲈ.ᲇᛲᛲᛳ((arrayList = this.ᛸᛲᛵᲁ), i, ᛲᛴᲁᛷ())) < 0) {
            return null;
        }
        return (ᛷᛳᲁᛵ) arrayList.get(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᛳᲈᲁᛲ(ᛲᛶᲀ r16, int i) {
        if (this.ᲁᛱᲇᛳ <= 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Check failed");
        }
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i == 0 && this.ᲈᛶᛱᛳ == 0 && this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ == 0) {
            int[] iArr = r16.ᛴᛱᛲᛵ;
            int i2 = iArr[(i * 5) + 3];
            int i3 = r16.ᛲᛲᛸᲈ;
            if (i2 == i3) {
                int[] iArr2 = this.ᲈᛵᲇᛶ;
                Object[] objArr3 = this.ᲇᛲᛲᛳ;
                ArrayList arrayList = this.ᛸᛲᛵᲁ;
                HashMap map = this.ᲇᛸᛵᛶ;
                ᛱᛲᛱᲀ r9 = this.ᛴᛱᛲᛵ;
                Object[] objArr4 = r16.ᲁᲈᲁᛶ;
                int i4 = r16.ᛸᛳᛱᛷ;
                HashMap map2 = r16.ᛲᛴᲁᛷ;
                ᛱᛲᛱᲀ r13 = r16.ᲇᲈᛱᛵ;
                this.ᲈᛵᲇᛶ = iArr;
                this.ᲇᛲᛲᛳ = objArr4;
                this.ᛸᛲᛵᲁ = r16.ᲁᛱᲇᛳ;
                this.ᛲᛲᛸᲈ = i3;
                this.ᲁᲈᲁᛶ = (iArr.length / 5) - i3;
                this.ᛷᲈᛸᲀ = i4;
                this.ᲁᲈᛳᛸ = objArr4.length - i4;
                this.ᛶᛲᲁᲀ = i3;
                this.ᲇᛸᛵᛶ = map2;
                this.ᛴᛱᛲᛵ = r13;
                r16.ᛴᛱᛲᛵ = iArr2;
                r16.ᛲᛲᛸᲈ = objArr2 == true ? 1 : 0;
                r16.ᲁᲈᲁᛶ = objArr3;
                r16.ᛸᛳᛱᛷ = objArr == true ? 1 : 0;
                r16.ᲁᛱᲇᛳ = arrayList;
                r16.ᛲᛴᲁᛷ = map;
                r16.ᲇᲈᛱᛵ = r9;
                return;
            }
        }
        ᛱᛵᲇᛱ r1 = r16.ᛸᛲᛵᲁ();
        try {
            ᛶᛱᛱᛸ.ᛵᛷᛶ(r1, i, this, true, true, false);
            boolean z2 = true;
        } finally {
            r1.ᲇᛸᛵᛶ(z);
        }
    }

    public final int ᛴᛱᛲᛵ(int[] iArr, int i) {
        if (i >= ᲁᛱᲇᛳ()) {
            return this.ᲇᛲᛲᛳ.length - this.ᲁᲈᛳᛸ;
        }
        int i2 = iArr[(i * 5) + 4];
        return i2 < 0 ? (this.ᲇᛲᛲᛳ.length - this.ᲁᲈᛳᛸ) + i2 + 1 : i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᛴᛸᲁᛷ(int i, Object obj, boolean z, Object obj2) {
        int i2;
        int i3 = this.ᛸᛴᲈᛳ;
        Object[] objArr = this.ᲁᛱᲇᛳ > 0;
        this.ᛸᛳᛶᲁ.ᲇᛲᛲᛳ(this.ᛲᛴᲁᛷ);
        ᛴᛶᛲᲀ r4 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        if (objArr == true) {
            int i4 = this.ᲈᛶᛱᛳ;
            int i5 = ᛴᛱᛲᛵ(this.ᲈᛵᲇᛶ, ᛵᛷᛶ(i4));
            ᛸᛴᲈᛳ(1);
            this.ᛸᛳᛱᛷ = i5;
            this.ᲀᛵᛵᲁ = i5;
            int i6 = ᛵᛷᛶ(i4);
            int i7 = obj != r4 ? 1 : 0;
            int i8 = (z || obj2 == r4) ? 0 : 1;
            int i9 = ᲁᲈᲁᛶ(i5, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᲇᛲᛲᛳ.length);
            if (i9 >= 0 && this.ᛶᛲᲁᲀ < i4) {
                i9 = -(((this.ᲇᛲᛲᛳ.length - this.ᲁᲈᛳᛸ) - i9) + 1);
            }
            int[] iArr = this.ᲈᛵᲇᛶ;
            int i10 = this.ᛸᛴᲈᛳ;
            int i11 = i6 * 5;
            iArr[i11] = i;
            iArr[i11 + 1] = ((z ? 1 : 0) << 30) | (i7 << 29) | (i8 << 28);
            iArr[i11 + 2] = i10;
            iArr[i11 + 3] = 0;
            iArr[i11 + 4] = i9;
            int i12 = (z ? 1 : 0) + i7 + i8;
            if (i12 > 0) {
                ᲈᛴᛱᲇ(i12, i4);
                Object[] objArr2 = this.ᲇᛲᛲᛳ;
                int i13 = this.ᛸᛳᛱᛷ;
                if (z) {
                    objArr2[i13] = obj2;
                    i13++;
                }
                if (i7 != 0) {
                    objArr2[i13] = obj;
                    i13++;
                }
                if (i8 != 0) {
                    objArr2[i13] = obj2;
                    i13++;
                }
                this.ᛸᛳᛱᛷ = i13;
            }
            this.ᛲᛴᲁᛷ = 0;
            i2 = i4 + 1;
            this.ᛸᛴᲈᛳ = i4;
            this.ᲈᛶᛱᛳ = i2;
            if (i3 >= 0) {
                ᲁᛳᛵᲀ(i3);
            }
        } else {
            this.ᲇᲈᛱᛵ.ᲇᛲᛲᛳ(i3);
            this.ᛵᛷᛶ.ᲇᛲᛲᛳ((ᲁᛱᲇᛳ() - this.ᲁᲈᲁᛶ) - this.ᛵᲇᛴᲇ);
            int i14 = this.ᲈᛶᛱᛳ;
            int i15 = ᛵᛷᛶ(i14);
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj2, r4)) {
                if (z) {
                    ᛶᛷᛷᛶ(this.ᲈᛶᛱᛳ, obj2);
                } else {
                    ᛶᛱᛸᛲ(obj2);
                }
            }
            this.ᛸᛳᛱᛷ = ᲇᛱᲈᛵ(this.ᲈᛵᲇᛶ, i15);
            this.ᲀᛵᛵᲁ = ᛴᛱᛲᛵ(this.ᲈᛵᲇᛶ, ᛵᛷᛶ(this.ᲈᛶᛱᛳ + 1));
            int[] iArr2 = this.ᲈᛵᲇᛶ;
            int i16 = i15 * 5;
            this.ᛲᛴᲁᛷ = iArr2[i16 + 1] & 67108863;
            this.ᛸᛴᲈᛳ = i14;
            this.ᲈᛶᛱᛳ = i14 + 1;
            i2 = i14 + iArr2[i16 + 3];
        }
        this.ᛵᲇᛴᲇ = i2;
    }

    public final int ᛵᛱᛲᛴ() {
        int i = ᛵᛷᛶ(this.ᲈᛶᛱᛳ);
        int i2 = this.ᲈᛶᛱᛳ;
        int[] iArr = this.ᲈᛵᲇᛶ;
        int i3 = i * 5;
        int i4 = iArr[i3 + 3] + i2;
        this.ᲈᛶᛱᛳ = i4;
        this.ᛸᛳᛱᛷ = ᛴᛱᛲᛵ(iArr, ᛵᛷᛶ(i4));
        int i5 = this.ᲈᛵᲇᛶ[i3 + 1];
        if ((1073741824 & i5) != 0) {
            return 1;
        }
        return i5 & 67108863;
    }

    public final int ᛵᛷᛶ(int i) {
        return (this.ᲁᲈᲁᛶ * (i < this.ᛲᛲᛸᲈ ? 0 : 1)) + i;
    }

    public final boolean ᛵᛸᛵᛴ(int i, int i2) {
        boolean z = false;
        if (i2 > 0) {
            ArrayList arrayList = this.ᛸᛲᛵᲁ;
            ᛲᲀᛳᛶ(i);
            if (!arrayList.isEmpty()) {
                HashMap map = this.ᲇᛸᛵᛶ;
                int i3 = i + i2;
                int i4 = ᛵᲈᛲᲈ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ, i3, ᲁᛱᲇᛳ() - this.ᲁᲈᲁᛶ);
                if (i4 >= this.ᛸᛲᛵᲁ.size()) {
                    i4--;
                }
                int i5 = i4 + 1;
                int i6 = 0;
                while (i4 >= 0) {
                    ᛷᛳᲁᛵ r7 = (ᛷᛳᲁᛵ) this.ᛸᛲᛵᲁ.get(i4);
                    int i7 = ᲇᛲᛲᛳ(r7);
                    if (i7 < i) {
                        break;
                    }
                    if (i7 < i3) {
                        r7.ᛶᛴᛵᲁ = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i6 == 0) {
                            i6 = i4 + 1;
                        }
                        i5 = i4;
                    }
                    i4--;
                }
                z = i5 < i6;
                if (z) {
                    this.ᛸᛲᛵᲁ.subList(i5, i6).clear();
                }
            }
            this.ᛲᛲᛸᲈ = i;
            this.ᲁᲈᲁᛶ += i2;
            int i8 = this.ᛶᛲᲁᲀ;
            if (i8 > i) {
                this.ᛶᛲᲁᲀ = Math.max(i, i8 - i2);
            }
            int i9 = this.ᛵᲇᛴᲇ;
            if (i9 >= this.ᛲᛲᛸᲈ) {
                this.ᛵᲇᛴᲇ = i9 - i2;
            }
            int i10 = this.ᛸᛴᲈᛳ;
            if (i10 >= 0 && (this.ᲈᛵᲇᛶ[(ᛵᛷᛶ(i10) * 5) + 1] & 67108864) != 0) {
                ᛸᛲᲁᲀ(i10);
            }
        }
        return z;
    }

    public final boolean ᛵᲇᛴᲇ(int i, int i2) {
        int i3;
        int i4;
        if (i2 == this.ᛸᛴᲈᛳ) {
            i3 = this.ᛵᲇᛴᲇ;
        } else {
            ᛸᛶᲇᲁ r0 = this.ᲇᲈᛱᛵ;
            if (i2 > r0.ᛶᛴᛵᲁ(0)) {
                i4 = ᲈᛶᛱᛳ(i2);
            } else {
                int[] iArr = r0.ᛶᛴᛵᲁ;
                int iMin = Math.min(iArr.length, r0.ᲈᛵᲇᛶ);
                int i5 = 0;
                while (true) {
                    if (i5 >= iMin) {
                        i5 = -1;
                        break;
                    }
                    if (iArr[i5] == i2) {
                        break;
                    }
                    i5++;
                }
                if (i5 < 0) {
                    i4 = ᲈᛶᛱᛳ(i2);
                } else {
                    i3 = (ᲁᛱᲇᛳ() - this.ᲁᲈᲁᛶ) - this.ᛵᛷᛶ.ᛶᛴᛵᲁ[i5];
                }
            }
            i3 = i4 + i2;
        }
        return i > i2 && i < i3;
    }

    public final boolean ᛶᛱᛳᛸ(int i) {
        return (this.ᲈᛵᲇᛶ[(ᛵᛷᛶ(i) * 5) + 1] & 1073741824) != 0;
    }

    public final void ᛶᛱᛸᛲ(Object obj) {
        int i = ᛵᛷᛶ(this.ᲈᛶᛱᛳ);
        int i2 = (i * 5) + 1;
        if ((this.ᲈᛵᲇᛶ[i2] & 268435456) == 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Updating the data of a group that was not created with a data slot");
        }
        Object[] objArr = this.ᲇᛲᛲᛳ;
        int[] iArr = this.ᲈᛵᲇᛶ;
        objArr[ᛲᛲᛸᲈ(Integer.bitCount(iArr[i2] >> 29) + ᛴᛱᛲᛵ(iArr, i))] = obj;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    public final void ᛶᛲᲁᲀ(int i, ᛶᲀᲇᲁ r22) {
        int i2;
        int i3;
        int i4;
        int i5 = ᛱᛸᛷᛸ(this.ᲈᛵᲇᛶ, i);
        int i6 = ᛲᛴᲁᛷ();
        int i7 = ᲈᛶᛱᛳ(i) + i;
        int i8 = i;
        ᲇᲈᲈᲇ r8 = null;
        ᛱᛲᛲᛱ r9 = null;
        while (i8 < i7) {
            int i9 = ᛴᛱᛲᛵ(this.ᲈᛵᲇᛶ, ᛵᛷᛶ(i8));
            int i10 = i8 + 1;
            int i11 = ᛴᛱᛲᛵ(this.ᲈᛵᲇᛶ, ᛵᛷᛶ(i10));
            while (i9 < i11) {
                Object obj = this.ᲇᛲᛲᛳ[ᛲᛲᛸᲈ(i9)];
                if (obj instanceof ᛷᲇᛸᛲ) {
                    ᛷᲇᛸᛲ r15 = (ᛷᲇᛸᛲ) obj;
                    if (!(r15 instanceof ᛷᲇᛸᛲ)) {
                        r15 = null;
                    }
                    if (r15 == null) {
                        ᛱᛶᛲᛵ.ᲈᛵᲇᛶ("Inconsistent composition");
                        throw new ᲀᛸᛳᲀ();
                    }
                    int i12 = r15.ᲈᛵᲇᛶ;
                    if (i12 >= 0) {
                        int i13 = ᲈᛶᛱᛳ(i8) + i8;
                        int i14 = i10;
                        int i15 = 0;
                        while (i14 < i13 && i15 < i12) {
                            int i16 = ᛵᛷᛶ(i14);
                            int i17 = i5;
                            int[] iArr = this.ᲈᛵᲇᛶ;
                            int i18 = i16 * 5;
                            i14 = iArr[i18 + 3] + i14;
                            if (i14 < i13 && (iArr[i18 + 1] & 536870912) == 0) {
                                i15++;
                            }
                            i5 = i17;
                        }
                        i4 = i5;
                        if (r8 == null) {
                            int[] iArr2 = ᲈᲀᛶᛸ.ᛶᛴᛵᲁ;
                            r8 = new ᲇᲈᲈᲇ();
                        }
                        if (r9 == null) {
                            r9 = new ᛱᛲᛲᛱ();
                        }
                        r8.ᛶᛴᛵᲁ(i14);
                        r9.ᛶᛴᛵᲁ(i14);
                        r9.ᛶᛴᛵᲁ(i9);
                    } else {
                        i4 = i5;
                        r22.ᛴᛱᛲᛵ(Integer.valueOf(i9), obj);
                    }
                } else {
                    i4 = i5;
                    r22.ᛴᛱᛲᛵ(Integer.valueOf(i9), obj);
                }
                i9++;
                i5 = i4;
            }
            int i19 = i5;
            i5 = i10 < i6 ? ᛱᛸᛷᛸ(this.ᲈᛵᲇᛶ, i10) : -1;
            if (i5 != i8) {
                int i20 = i19;
                while (true) {
                    if (r9 == null || r8 == null || !r8.ᲇᛸᛵᛶ(i8)) {
                        i2 = i6;
                    } else {
                        int i21 = r9.ᲈᛵᲇᛶ;
                        int i22 = i21 / 2;
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < i22) {
                            int i25 = i23 << 1;
                            int i26 = i6;
                            int i27 = r9.ᲈᛵᲇᛶ(i25);
                            if (i27 == i8) {
                                int i28 = r9.ᲈᛵᲇᛶ(i25 + 1);
                                r22.ᛴᛱᛲᛵ(Integer.valueOf(i28), this.ᲇᛲᛲᛳ[ᛲᛲᛸᲈ(i28)]);
                            } else if (i25 != i24) {
                                int i29 = i24 + 1;
                                r9.ᛸᛲᛵᲁ(i24, i27);
                                i24 += 2;
                                r9.ᛸᛲᛵᲁ(i29, r9.ᲈᛵᲇᛶ(i25 + 1));
                            } else {
                                i24 += 2;
                            }
                            i23++;
                            r22 = r22;
                            i6 = i26;
                        }
                        i2 = i6;
                        if (i24 != i21) {
                            if (i24 < 0 || i24 > (i3 = r9.ᲈᛵᲇᛶ) || i21 < 0 || i21 > i3) {
                                ᲀᛵᛴᛶ.ᛶᲈᛸ("Index must be between 0 and size");
                                throw null;
                            }
                            if (i21 < i24) {
                                ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("The end index must be < start index");
                                throw null;
                            }
                            if (i21 != i24) {
                                if (i21 < i3) {
                                    int[] iArr3 = r9.ᛶᛴᛵᲁ;
                                    ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i24, i21, i3, iArr3, iArr3);
                                }
                                r9.ᲈᛵᲇᛶ -= i21 - i24;
                            }
                        }
                    }
                    if (i8 == i || i20 == i5) {
                        break;
                    }
                    i8 = i20;
                    i6 = i2;
                    i20 = ᛱᛸᛷᛸ(this.ᲈᛵᲇᛶ, i20);
                    r22 = r22;
                }
            } else {
                i2 = i6;
            }
            i8 = i10;
            i6 = i2;
        }
    }

    public final void ᛶᛲᲈᲈ() {
        int i = this.ᛵᲇᛴᲇ;
        this.ᲈᛶᛱᛳ = i;
        this.ᛸᛳᛱᛷ = ᛴᛱᛲᛵ(this.ᲈᛵᲇᛶ, ᛵᛷᛶ(i));
    }

    public final void ᛶᛴᛵᲁ(int i) {
        if (i < 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Cannot seek backwards");
        }
        if (this.ᲁᛱᲇᛳ > 0) {
            ᛲᲇᛵᲇ.ᲈᛵᲇᛶ("Cannot call seek() while inserting");
        }
        if (i == 0) {
            return;
        }
        int i2 = this.ᲈᛶᛱᛳ + i;
        if (i2 < this.ᛸᛴᲈᛳ || i2 > this.ᛵᲇᛴᲇ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Cannot seek outside the current group (" + this.ᛸᛴᲈᛳ + '-' + this.ᛵᲇᛴᲇ + ')');
        }
        this.ᲈᛶᛱᛳ = i2;
        int i3 = ᛴᛱᛲᛵ(this.ᲈᛵᲇᛶ, ᛵᛷᛶ(i2));
        this.ᛸᛳᛱᛷ = i3;
        this.ᲀᛵᛵᲁ = i3;
    }

    public final void ᛶᛵ() {
        if (this.ᲁᛱᲇᛳ != 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Key must be supplied when inserting");
        }
        ᛴᛶᛲᲀ r0 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        ᛴᛸᲁᛷ(0, r0, false, r0);
    }

    public final void ᛶᛷᛷᛶ(int i, Object obj) {
        int i2 = ᛵᛷᛶ(i);
        int[] iArr = this.ᲈᛵᲇᛶ;
        if (i2 >= iArr.length || (iArr[(i2 * 5) + 1] & 1073741824) == 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Updating the node of a group at " + i + " that was not created with as a node group");
        }
        this.ᲇᛲᛲᛳ[ᛲᛲᛸᲈ(ᛴᛱᛲᛵ(this.ᲈᛵᲇᛶ, i2))] = obj;
    }

    public final boolean ᛶᲈᛸ() {
        if (this.ᲁᛱᲇᛳ != 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Cannot remove group while inserting");
        }
        int i = this.ᲈᛶᛱᛳ;
        int i2 = this.ᛸᛳᛱᛷ;
        int i3 = ᛴᛱᛲᛵ(this.ᲈᛵᲇᛶ, ᛵᛷᛶ(i));
        int i4 = ᛵᛱᛲᛴ();
        ᲁᛳᛵᲀ(this.ᛸᛴᲈᛳ);
        ᛱᛲᛲᛱ r4 = this.ᛶᛱᛳᛸ;
        if (r4 != null) {
            while (true) {
                int i5 = r4.ᲈᛵᲇᛶ;
                if (i5 == 0) {
                    break;
                }
                if (i5 == 0) {
                    ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("IntList is empty.");
                    return false;
                }
                if (r4.ᛶᛴᛵᲁ[0] < i) {
                    break;
                }
                ᛷᛴᛱᲀ.ᲀᲈᛳᲁ(r4);
            }
        }
        boolean z = ᛵᛸᛵᛴ(i, this.ᲈᛶᛱᛳ - i);
        ᲁᛱᲀᲈ(i3, this.ᛸᛳᛱᛷ - i3, i - 1);
        this.ᲈᛶᛱᛳ = i;
        this.ᛸᛳᛱᛷ = i2;
        this.ᛲᛴᲁᛷ -= i4;
        return z;
    }

    public final Object ᛷᲀᛴᛱ(int i, int i2, Object obj) {
        int i3 = ᲇᛱᲈᛵ(this.ᲈᛵᲇᛶ, ᛵᛷᛶ(i));
        int i4 = ᛴᛱᛲᛵ(this.ᲈᛵᲇᛶ, ᛵᛷᛶ(i + 1));
        int i5 = i3 + i2;
        if (i5 < i3 || i5 >= i4) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Write to an invalid slot index " + i2 + " for group " + i);
        }
        int i6 = ᛲᛲᛸᲈ(i5);
        Object[] objArr = this.ᲇᛲᛲᛳ;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    public final void ᛷᲈᛸᲀ(int i) {
        boolean z = false;
        if (!(this.ᲁᛱᲇᛳ <= 0)) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Cannot call ensureStarted() while inserting");
        }
        int i2 = this.ᛸᛴᲈᛳ;
        if (i2 != i) {
            if (i >= i2 && i < this.ᛵᲇᛴᲇ) {
                z = true;
            }
            if (!z) {
                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Started group at " + i + " must be a subgroup of the group at " + i2);
            }
            int i3 = this.ᲈᛶᛱᛳ;
            int i4 = this.ᛸᛳᛱᛷ;
            int i5 = this.ᲀᛵᛵᲁ;
            this.ᲈᛶᛱᛳ = i;
            ᛶᛵ();
            this.ᲈᛶᛱᛳ = i3;
            this.ᛸᛳᛱᛷ = i4;
            this.ᲀᛵᛵᲁ = i5;
        }
    }

    public final void ᛸᛲᛵᲁ() {
        int i = this.ᲁᛱᲇᛳ;
        this.ᲁᛱᲇᛳ = i + 1;
        if (i == 0) {
            this.ᛵᛷᛶ.ᲇᛲᛲᛳ((ᲁᛱᲇᛳ() - this.ᲁᲈᲁᛶ) - this.ᛵᲇᛴᲇ);
        }
    }

    public final void ᛸᛲᲁᲀ(int i) {
        if (i >= 0) {
            ᛱᛲᛲᛱ r0 = this.ᛶᛱᛳᛸ;
            if (r0 == null) {
                r0 = new ᛱᛲᛲᛱ();
                this.ᛶᛱᛳᛸ = r0;
            }
            ᛷᛴᛱᲀ.ᛲᛲᛸᲈ(r0, i);
        }
    }

    public final void ᛸᛳᛱᛷ() {
        ᛸᛱᛴᛸ r3;
        boolean z = this.ᲁᛱᲇᛳ > 0;
        int i = this.ᲈᛶᛱᛳ;
        int i2 = this.ᛵᲇᛴᲇ;
        int i3 = this.ᛸᛴᲈᛳ;
        int i4 = ᛵᛷᛶ(i3);
        int i5 = this.ᛲᛴᲁᛷ;
        int i6 = i - i3;
        int i7 = i4 * 5;
        int i8 = i7 + 1;
        boolean z2 = (this.ᲈᛵᲇᛶ[i8] & 1073741824) != 0;
        ᛸᛶᲇᲁ r13 = this.ᛸᛳᛶᲁ;
        if (z) {
            ᛱᛲᛱᲀ r0 = this.ᲁᛵᲀᛵ;
            if (r0 != null && (r3 = (ᛸᛱᛴᛸ) r0.ᲈᛵᲇᛶ(i3)) != null) {
                Object[] objArr = r3.ᛶᛴᛵᲁ;
                int i9 = r3.ᲈᛵᲇᛶ;
                for (int i10 = 0; i10 < i9; i10++) {
                    ᲇᛵᲀᛷ(objArr[i10]);
                }
            }
            int[] iArr = this.ᲈᛵᲇᛶ;
            iArr[i7 + 3] = i6;
            ᛵᲈᛲᲈ.ᛴᛱᛲᛵ(i4, i5, iArr);
            int i11 = r13.ᲈᛵᲇᛶ();
            if (z2) {
                i5 = 1;
            }
            this.ᛲᛴᲁᛷ = i11 + i5;
            int i12 = ᛱᛸᛷᛸ(this.ᲈᛵᲇᛶ, i3);
            this.ᛸᛴᲈᛳ = i12;
            int i13 = i12 < 0 ? ᛲᛴᲁᛷ() : ᛵᛷᛶ(i12 + 1);
            int i14 = i13 >= 0 ? ᛴᛱᛲᛵ(this.ᲈᛵᲇᛶ, i13) : 0;
            this.ᛸᛳᛱᛷ = i14;
            this.ᲀᛵᛵᲁ = i14;
            return;
        }
        if (i != i2) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Expected to be at the end of a group");
        }
        int[] iArr2 = this.ᲈᛵᲇᛶ;
        int i15 = i7 + 3;
        int i16 = iArr2[i15];
        int i17 = iArr2[i8] & 67108863;
        iArr2[i15] = i6;
        ᛵᲈᛲᲈ.ᛴᛱᛲᛵ(i4, i5, iArr2);
        int i18 = this.ᲇᲈᛱᛵ.ᲈᛵᲇᛶ();
        this.ᛵᲇᛴᲇ = (ᲁᛱᲇᛳ() - this.ᲁᲈᲁᛶ) - this.ᛵᛷᛶ.ᲈᛵᲇᛶ();
        this.ᛸᛴᲈᛳ = i18;
        int i19 = ᛱᛸᛷᛸ(this.ᲈᛵᲇᛶ, i3);
        int i20 = r13.ᲈᛵᲇᛶ();
        this.ᛲᛴᲁᛷ = i20;
        if (i19 == i18) {
            this.ᛲᛴᲁᛷ = i20 + (z2 ? 0 : i5 - i17);
            return;
        }
        int i21 = i6 - i16;
        int i22 = z2 ? 0 : i5 - i17;
        if (i21 != 0 || i22 != 0) {
            while (i19 != 0 && i19 != i18 && (i22 != 0 || i21 != 0)) {
                int i23 = ᛵᛷᛶ(i19);
                if (i21 != 0) {
                    int[] iArr3 = this.ᲈᛵᲇᛶ;
                    int i24 = (i23 * 5) + 3;
                    iArr3[i24] = iArr3[i24] + i21;
                }
                if (i22 != 0) {
                    int[] iArr4 = this.ᲈᛵᲇᛶ;
                    ᛵᲈᛲᲈ.ᛴᛱᛲᛵ(i23, (iArr4[(i23 * 5) + 1] & 67108863) + i22, iArr4);
                }
                int[] iArr5 = this.ᲈᛵᲇᛶ;
                if ((iArr5[(i23 * 5) + 1] & 1073741824) != 0) {
                    i22 = 0;
                }
                i19 = ᛱᛸᛷᛸ(iArr5, i19);
            }
        }
        this.ᛲᛴᲁᛷ += i22;
    }

    public final int ᛸᛳᛶᲁ(int i) {
        return this.ᲈᛵᲇᛶ[ᛵᛷᛶ(i) * 5];
    }

    public final void ᛸᛴᲈᛳ(int i) {
        if (i > 0) {
            int i2 = this.ᲈᛶᛱᛳ;
            ᛲᲀᛳᛶ(i2);
            int i3 = this.ᛲᛲᛸᲈ;
            int i4 = this.ᲁᲈᲁᛶ;
            int[] iArr = this.ᲈᛵᲇᛶ;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int iMax = Math.max(Math.max(length << 1, i5 + i), 32);
                int[] iArr2 = new int[iMax * 5];
                int i6 = iMax - i5;
                ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(0, 0, i3 * 5, iArr, iArr2);
                ᲁᲇᲁᲈ.ᛵᛱᛲᛴ((i3 + i6) * 5, (i4 + i3) * 5, length * 5, iArr, iArr2);
                this.ᲈᛵᲇᛶ = iArr2;
                i4 = i6;
                iArr = iArr2;
            }
            int i7 = this.ᛵᲇᛴᲇ;
            if (i7 >= i3) {
                this.ᛵᲇᛴᲇ = i7 + i;
            }
            int i8 = i3 + i;
            this.ᛲᛲᛸᲈ = i8;
            this.ᲁᲈᲁᛶ = i4 - i;
            int i9 = ᲁᲈᲁᛶ(i5 > 0 ? ᛴᛱᛲᛵ(iArr, ᛵᛷᛶ(i2 + i)) : 0, this.ᛶᛲᲁᲀ >= i3 ? this.ᛷᲈᛸᲀ : 0, this.ᲁᲈᛳᛸ, this.ᲇᛲᛲᛳ.length);
            for (int i10 = i3; i10 < i8; i10++) {
                this.ᲈᛵᲇᛶ[(i10 * 5) + 4] = i9;
            }
            int i11 = this.ᛶᛲᲁᲀ;
            if (i11 >= i3) {
                this.ᛶᛲᲁᲀ = i11 + i;
            }
        }
    }

    public final void ᲀᛵᛵᲁ() {
        if (this.ᲁᛱᲇᛳ <= 0) {
            ᛲᲇᛵᲇ.ᲈᛵᲇᛶ("Unbalanced begin/end insert");
        }
        int i = this.ᲁᛱᲇᛳ - 1;
        this.ᲁᛱᲇᛳ = i;
        if (i == 0) {
            if (this.ᛸᛳᛶᲁ.ᲈᛵᲇᛶ != this.ᲇᲈᛱᛵ.ᲈᛵᲇᛶ) {
                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("startGroup/endGroup mismatch while inserting");
            }
            this.ᛵᲇᛴᲇ = (ᲁᛱᲇᛳ() - this.ᲁᲈᲁᛶ) - this.ᛵᛷᛶ.ᲈᛵᲇᛶ();
        }
    }

    public final void ᲀᲈᛳᲁ() {
        int i;
        ᛱᛲᛲᛱ r0 = this.ᛶᛱᛳᛸ;
        if (r0 != null) {
            while (r0.ᲈᛵᲇᛶ != 0) {
                int i2 = ᛷᛴᛱᲀ.ᲀᲈᛳᲁ(r0);
                int i3 = ᛵᛷᛶ(i2);
                int i4 = i2 + 1;
                int i5 = ᲈᛶᛱᛳ(i2) + i2;
                while (true) {
                    if (i4 >= i5) {
                        i = 0;
                        break;
                    } else {
                        if ((this.ᲈᛵᲇᛶ[(ᛵᛷᛶ(i4) * 5) + 1] & 201326592) != 0) {
                            i = 1;
                            break;
                        }
                        i4 += ᲈᛶᛱᛳ(i4);
                    }
                }
                int[] iArr = this.ᲈᛵᲇᛶ;
                int i6 = (i3 * 5) + 1;
                int i7 = iArr[i6];
                if (((67108864 & i7) != 0 ? 1 : 0) != i) {
                    iArr[i6] = (i7 & (-67108865)) | (i << 26);
                    int i8 = ᛱᛸᛷᛸ(iArr, i2);
                    if (i8 >= 0) {
                        ᛷᛴᛱᲀ.ᛲᛲᛸᲈ(r0, i8);
                    }
                }
            }
        }
    }

    public final void ᲁᛱᲀᲈ(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.ᲁᲈᛳᛸ;
            int i5 = i + i2;
            ᲁᛵᛵᛶ(i5, i3);
            this.ᛷᲈᛸᲀ = i;
            this.ᲁᲈᛳᛸ = i4 + i2;
            Arrays.fill(this.ᲇᛲᛲᛳ, i, i5, (Object) null);
            int i6 = this.ᲀᛵᛵᲁ;
            if (i6 >= i) {
                this.ᲀᛵᛵᲁ = i6 - i2;
            }
        }
    }

    public final int ᲁᛱᲇᛳ() {
        return this.ᲈᛵᲇᛶ.length / 5;
    }

    public final ᛶᛸᲁᲀ ᲁᛳᛵᲀ(int i) {
        ᛷᛳᲁᛵ r2;
        HashMap map = this.ᲇᛸᛵᛶ;
        if (map == null || (r2 = ᛳᲁᲇ(i)) == null) {
            return null;
        }
        return (ᛶᛸᲁᲀ) map.get(r2);
    }

    public final void ᲁᛵᛵᛶ(int i, int i2) {
        int i3 = this.ᲁᲈᛳᛸ;
        int i4 = this.ᛷᲈᛸᲀ;
        int i5 = this.ᛶᛲᲁᲀ;
        if (i4 != i) {
            Object[] objArr = this.ᲇᛲᛲᛳ;
            if (i < i4) {
                System.arraycopy(objArr, i, objArr, i + i3, i4 - i);
            } else {
                int i6 = i4 + i3;
                System.arraycopy(objArr, i6, objArr, i4, (i + i3) - i6);
            }
        }
        int iMin = Math.min(i2 + 1, ᛲᛴᲁᛷ());
        if (i5 != iMin) {
            int length = this.ᲇᛲᛲᛳ.length - i3;
            if (iMin < i5) {
                int i7 = ᛵᛷᛶ(iMin);
                int i8 = ᛵᛷᛶ(i5);
                int i9 = this.ᛲᛲᛸᲈ;
                while (i7 < i8) {
                    int i10 = (i7 * 5) + 4;
                    int i11 = this.ᲈᛵᲇᛶ[i10];
                    if (i11 < 0) {
                        ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Unexpected anchor value, expected a positive anchor");
                    }
                    this.ᲈᛵᲇᛶ[i10] = -((length - i11) + 1);
                    i7++;
                    if (i7 == i9) {
                        i7 += this.ᲁᲈᲁᛶ;
                    }
                }
            } else {
                int i12 = ᛵᛷᛶ(i5);
                int i13 = ᛵᛷᛶ(iMin);
                while (i12 < i13) {
                    int i14 = (i12 * 5) + 4;
                    int i15 = this.ᲈᛵᲇᛶ[i14];
                    if (i15 >= 0) {
                        ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Unexpected anchor value, expected a negative anchor");
                    }
                    this.ᲈᛵᲇᛶ[i14] = i15 + length + 1;
                    i12++;
                    if (i12 == this.ᛲᛲᛸᲈ) {
                        i12 += this.ᲁᲈᲁᛶ;
                    }
                }
            }
            this.ᛶᛲᲁᲀ = iMin;
        }
        this.ᛷᲈᛸᲀ = i;
    }

    public final Object ᲁᛵᲀᛵ(int i) {
        int i2 = ᛵᛷᛶ(i);
        int[] iArr = this.ᲈᛵᲇᛶ;
        int i3 = i2 * 5;
        int i4 = iArr[i3 + 1];
        if ((536870912 & i4) == 0) {
            return null;
        }
        return this.ᲇᛲᛲᛳ[Integer.bitCount(i4 >> 30) + iArr[i3 + 4]];
    }

    public final void ᲁᲈᛳᛸ(int i, int i2, int i3) {
        if (i >= this.ᛲᛲᛸᲈ) {
            i = -((ᛲᛴᲁᛷ() - i) + 2);
        }
        while (i3 < i2) {
            this.ᲈᛵᲇᛶ[(ᛵᛷᛶ(i3) * 5) + 2] = i;
            int i4 = this.ᲈᛵᲇᛶ[(ᛵᛷᛶ(i3) * 5) + 3] + i3;
            ᲁᲈᛳᛸ(i3, i4, i3 + 1);
            i3 = i4;
        }
    }

    public final int ᲇᛱᲈᛵ(int[] iArr, int i) {
        if (i >= ᲁᛱᲇᛳ()) {
            return this.ᲇᛲᛲᛳ.length - this.ᲁᲈᛳᛸ;
        }
        int i2 = ᛵᲈᛲᲈ.ᛸᛲᛵᲁ(iArr, i);
        return i2 < 0 ? (this.ᲇᛲᛲᛳ.length - this.ᲁᲈᛳᛸ) + i2 + 1 : i2;
    }

    public final int ᲇᛲᛲᛳ(ᛷᛳᲁᛵ r1) {
        int i = r1.ᛶᛴᛵᲁ;
        return i < 0 ? ᛲᛴᲁᛷ() + i : i;
    }

    public final Object ᲇᛵᲀᛷ(Object obj) {
        if (this.ᲁᛱᲇᛳ > 0) {
            ᲈᛴᛱᲇ(1, this.ᛸᛴᲈᛳ);
        }
        Object[] objArr = this.ᲇᛲᛲᛳ;
        int i = this.ᛸᛳᛱᛷ;
        this.ᛸᛳᛱᛷ = i + 1;
        Object obj2 = objArr[ᛲᛲᛸᲈ(i)];
        if (this.ᛸᛳᛱᛷ > this.ᲀᛵᛵᲁ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Writing to an invalid slot");
        }
        this.ᲇᛲᛲᛳ[ᛲᛲᛸᲈ(this.ᛸᛳᛱᛷ - 1)] = obj;
        return obj2;
    }

    public final void ᲇᛸᛵᛶ(boolean z) {
        this.ᲈᛴᛱᲇ = true;
        if (z && this.ᲇᲈᛱᛵ.ᲈᛵᲇᛶ == 0) {
            ᛲᲀᛳᛶ(ᛲᛴᲁᛷ());
            ᲁᛵᛵᛶ(this.ᲇᛲᛲᛳ.length - this.ᲁᲈᛳᛸ, this.ᛲᛲᛸᲈ);
            int i = this.ᛷᲈᛸᲀ;
            Arrays.fill(this.ᲇᛲᛲᛳ, i, this.ᲁᲈᛳᛸ + i, (Object) null);
            ᲀᲈᛳᲁ();
        }
        int[] iArr = this.ᲈᛵᲇᛶ;
        int i2 = this.ᛲᛲᛸᲈ;
        Object[] objArr = this.ᲇᛲᛲᛳ;
        int i3 = this.ᛷᲈᛸᲀ;
        ArrayList arrayList = this.ᛸᛲᛵᲁ;
        HashMap map = this.ᲇᛸᛵᛶ;
        ᛱᛲᛱᲀ r5 = this.ᛴᛱᛲᛵ;
        ᛲᛶᲀ r7 = this.ᛶᛴᛵᲁ;
        if (!r7.ᲁᲈᛳᛸ) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("Unexpected writer close()");
        }
        r7.ᲁᲈᛳᛸ = false;
        r7.ᛴᛱᛲᛵ = iArr;
        r7.ᛲᛲᛸᲈ = i2;
        r7.ᲁᲈᲁᛶ = objArr;
        r7.ᛸᛳᛱᛷ = i3;
        r7.ᲁᛱᲇᛳ = arrayList;
        r7.ᛲᛴᲁᛷ = map;
        r7.ᲇᲈᛱᛵ = r5;
    }

    public final Object ᲇᲀᛴᛸ(int i) {
        int i2 = ᛵᛷᛶ(i);
        int[] iArr = this.ᲈᛵᲇᛶ;
        if ((iArr[(i2 * 5) + 1] & 1073741824) != 0) {
            return this.ᲇᛲᛲᛳ[ᛲᛲᛸᲈ(ᛴᛱᛲᛵ(iArr, i2))];
        }
        return null;
    }

    public final Object ᲇᲈᛱᛵ(int i) {
        int i2 = ᛵᛷᛶ(i);
        int[] iArr = this.ᲈᛵᲇᛶ;
        int i3 = (i2 * 5) + 1;
        if ((iArr[i3] & 268435456) == 0) {
            return ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        }
        return this.ᲇᛲᛲᛳ[Integer.bitCount(iArr[i3] >> 29) + ᛴᛱᛲᛵ(iArr, i2)];
    }

    public final void ᲈᛴᛱᲇ(int i, int i2) {
        if (i > 0) {
            ᲁᛵᛵᛶ(this.ᛸᛳᛱᛷ, i2);
            int i3 = this.ᛷᲈᛸᲀ;
            int i4 = this.ᲁᲈᛳᛸ;
            if (i4 < i) {
                Object[] objArr = this.ᲇᛲᛲᛳ;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length << 1, i5 + i), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                int i8 = i4 + i3;
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(objArr, i8, objArr2, i3 + i7, length - i8);
                this.ᲇᛲᛲᛳ = objArr2;
                i4 = i7;
            }
            int i9 = this.ᲀᛵᛵᲁ;
            if (i9 >= i3) {
                this.ᲀᛵᛵᲁ = i9 + i;
            }
            this.ᛷᲈᛸᲀ = i3 + i;
            this.ᲁᲈᛳᛸ = i4 - i;
        }
    }

    public final ᛷᛳᲁᛵ ᲈᛵᲇᛶ(int i) {
        ArrayList arrayList = this.ᛸᛲᛵᲁ;
        int i2 = ᛵᲈᛲᲈ.ᲇᛲᛲᛳ(arrayList, i, ᛲᛴᲁᛷ());
        if (i2 >= 0) {
            return (ᛷᛳᲁᛵ) arrayList.get(i2);
        }
        if (i > this.ᛲᛲᛸᲈ) {
            i = -(ᛲᛴᲁᛷ() - i);
        }
        ᛷᛳᲁᛵ r2 = new ᛷᛳᲁᛵ(i);
        arrayList.add(-(i2 + 1), r2);
        return r2;
    }

    public final int ᲈᛶᛱᛳ(int i) {
        return this.ᲈᛵᲇᛶ[(ᛵᛷᛶ(i) * 5) + 3];
    }
}
