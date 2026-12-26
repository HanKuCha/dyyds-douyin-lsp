package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛳᲁᛵ {
    public int ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ;
    public int ᛶᛲᲁᲀ;
    public final ᛲᛶᲀ ᛶᛴᛵᲁ;
    public int ᛷᲈᛸᲀ;
    public Object[] ᛸᛲᛵᲁ;
    public int ᛸᛳᛱᛷ;
    public final ᛸᛶᲇᲁ ᲀᛵᛵᲁ;
    public boolean ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final int[] ᲈᛵᲇᛶ;

    public ᲁᛳᲁᛵ(ᛲᛶᲀ r3) {
        this.ᛶᛴᛵᲁ = r3;
        this.ᲈᛵᲇᛶ = r3.ᛴᛱᛲᛵ;
        int i = r3.ᛲᛲᛸᲈ;
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = r3.ᲁᲈᲁᛶ;
        this.ᲇᛸᛵᛶ = r3.ᛸᛳᛱᛷ;
        this.ᲁᲈᲁᛶ = i;
        this.ᛸᛳᛱᛷ = -1;
        this.ᲀᛵᛵᲁ = new ᛸᛶᲇᲁ();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.ᛲᛲᛸᲈ);
        sb.append(", key=");
        sb.append(ᛲᛲᛸᲈ());
        sb.append(", parent=");
        sb.append(this.ᛸᛳᛱᛷ);
        sb.append(", end=");
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᲁᲈᲁᛶ, ')');
    }

    public final int ᛲᛲᛸᲈ() {
        int i = this.ᛲᛲᛸᲈ;
        if (i >= this.ᲁᲈᲁᛶ) {
            return 0;
        }
        return this.ᲈᛵᲇᛶ[i * 5];
    }

    public final int ᛲᛴᲁᛷ(int i) {
        return this.ᲈᛵᲇᛶ[(i * 5) + 1] & 67108863;
    }

    public final Object ᛴᛱᛲᛵ() {
        int i = this.ᛲᛲᛸᲈ;
        if (i < this.ᲁᲈᲁᛶ) {
            return ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, i);
        }
        return 0;
    }

    public final int ᛵᛷᛶ(int i) {
        return this.ᲈᛵᲇᛶ[(i * 5) + 2];
    }

    public final void ᛵᲇᛴᲇ() {
        if (this.ᛷᲈᛸᲀ <= 0) {
            int i = this.ᛸᛳᛱᛷ;
            int i2 = this.ᛲᛲᛸᲈ;
            int i3 = i2 * 5;
            int[] iArr = this.ᲈᛵᲇᛶ;
            if (iArr[i3 + 2] != i) {
                ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("Invalid slot table detected");
            }
            int i4 = this.ᲁᲈᛳᛸ;
            int i5 = this.ᛶᛲᲁᲀ;
            ᛸᛶᲇᲁ r5 = this.ᲀᛵᛵᲁ;
            if (i4 == 0 && i5 == 0) {
                r5.ᲇᛲᛲᛳ(-1);
            } else {
                r5.ᲇᛲᛲᛳ(i4);
            }
            this.ᛸᛳᛱᛷ = i2;
            this.ᲁᲈᲁᛶ = iArr[i3 + 3] + i2;
            int i6 = i2 + 1;
            this.ᛲᛲᛸᲈ = i6;
            this.ᲁᲈᛳᛸ = ᛵᲈᛲᲈ.ᛸᛲᛵᲁ(iArr, i2);
            this.ᛶᛲᲁᲀ = i2 >= this.ᲇᛲᛲᛳ + (-1) ? this.ᲇᛸᛵᛶ : iArr[(i6 * 5) + 4];
        }
    }

    public final Object ᛶᛲᲁᲀ() {
        int i;
        if (this.ᛷᲈᛸᲀ > 0 || (i = this.ᲁᲈᛳᛸ) >= this.ᛶᛲᲁᲀ) {
            this.ᲁᛱᲇᛳ = false;
            return ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        }
        this.ᲁᛱᲇᛳ = true;
        Object[] objArr = this.ᛸᛲᛵᲁ;
        this.ᲁᲈᛳᛸ = i + 1;
        return objArr[i];
    }

    public final ᛷᛳᲁᛵ ᛶᛴᛵᲁ(int i) {
        ArrayList arrayList = this.ᛶᛴᛵᲁ.ᲁᛱᲇᛳ;
        int i2 = ᛵᲈᛲᲈ.ᲇᛲᛲᛳ(arrayList, i, this.ᲇᛲᛲᛳ);
        if (i2 >= 0) {
            return (ᛷᛳᲁᛵ) arrayList.get(i2);
        }
        ᛷᛳᲁᛵ r1 = new ᛷᛳᲁᛵ(i);
        arrayList.add(-(i2 + 1), r1);
        return r1;
    }

    public final boolean ᛷᲈᛸᲀ(int i) {
        return (this.ᲈᛵᲇᛶ[(i * 5) + 1] & 536870912) != 0;
    }

    public final boolean ᛸᛲᛵᲁ(int i) {
        return (this.ᲈᛵᲇᛶ[(i * 5) + 1] & 67108864) != 0;
    }

    public final int ᛸᛳᛱᛷ(int i) {
        return this.ᲈᛵᲇᛶ[i * 5];
    }

    public final void ᛸᛳᛶᲁ(int i) {
        if (this.ᛷᲈᛸᲀ != 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Cannot reposition while in an empty region");
        }
        this.ᛲᛲᛸᲈ = i;
        int[] iArr = this.ᲈᛵᲇᛶ;
        int i2 = this.ᲇᛲᛲᛳ;
        int i3 = i < i2 ? iArr[(i * 5) + 2] : -1;
        if (i3 != this.ᛸᛳᛱᛷ) {
            this.ᛸᛳᛱᛷ = i3;
            if (i3 < 0) {
                this.ᲁᲈᲁᛶ = i2;
            } else {
                this.ᲁᲈᲁᛶ = iArr[(i3 * 5) + 3] + i3;
            }
            this.ᲁᲈᛳᛸ = 0;
            this.ᛶᛲᲁᲀ = 0;
        }
    }

    public final boolean ᲀᛵᛵᲁ(int i) {
        return (this.ᲈᛵᲇᛶ[(i * 5) + 1] & 134217728) != 0;
    }

    public final Object ᲁᛱᲇᛳ(int i) {
        int i2 = i * 5;
        int[] iArr = this.ᲈᛵᲇᛶ;
        int i3 = iArr[i2 + 1] & 1073741824;
        if (i3 != 0) {
            return i3 != 0 ? this.ᛸᛲᛵᲁ[iArr[i2 + 4]] : ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        }
        return null;
    }

    public final int ᲁᛵᲀᛵ() {
        if (this.ᛷᲈᛸᲀ != 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Cannot skip while in an empty region");
        }
        int i = this.ᛲᛲᛸᲈ;
        int i2 = i * 5;
        int[] iArr = this.ᲈᛵᲇᛶ;
        int i3 = iArr[i2 + 1];
        int i4 = (1073741824 & i3) != 0 ? 1 : i3 & 67108863;
        this.ᛲᛲᛸᲈ = iArr[i2 + 3] + i;
        return i4;
    }

    public final boolean ᲁᲈᛳᛸ(int i) {
        return (this.ᲈᛵᲇᛶ[(i * 5) + 1] & 1073741824) != 0;
    }

    public final Object ᲁᲈᲁᛶ(int i, int i2) {
        int[] iArr = this.ᲈᛵᲇᛶ;
        int i3 = ᛵᲈᛲᲈ.ᛸᛲᛵᲁ(iArr, i);
        int i4 = i + 1;
        int i5 = i3 + i2;
        return i5 < (i4 < this.ᲇᛲᛲᛳ ? iArr[(i4 * 5) + 4] : this.ᲇᛸᛵᛶ) ? this.ᛸᛲᛵᲁ[i5] : ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
    }

    public final void ᲇᛲᛲᛳ() {
        this.ᛴᛱᛲᛵ = true;
        ᛲᛶᲀ r0 = this.ᛶᛴᛵᲁ;
        if (r0.ᲀᛵᛵᲁ <= 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Unexpected reader close()");
        }
        r0.ᲀᛵᛵᲁ--;
        this.ᛸᛲᛵᲁ = new Object[0];
    }

    public final void ᲇᛸᛵᛶ() {
        if (this.ᛷᲈᛸᲀ == 0) {
            if (this.ᛲᛲᛸᲈ != this.ᲁᲈᲁᛶ) {
                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("endGroup() not called at the end of a group");
            }
            int i = (this.ᛸᛳᛱᛷ * 5) + 2;
            int[] iArr = this.ᲈᛵᲇᛶ;
            int i2 = iArr[i];
            this.ᛸᛳᛱᛷ = i2;
            int i3 = this.ᲇᛲᛲᛳ;
            this.ᲁᲈᲁᛶ = i2 < 0 ? i3 : iArr[(i2 * 5) + 3] + i2;
            int i4 = this.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ();
            if (i4 < 0) {
                this.ᲁᲈᛳᛸ = 0;
                this.ᛶᛲᲁᲀ = 0;
            } else {
                this.ᲁᲈᛳᛸ = i4;
                this.ᛶᛲᲁᲀ = i2 >= i3 + (-1) ? this.ᲇᛸᛵᛶ : iArr[((i2 + 1) * 5) + 4];
            }
        }
    }

    public final Object ᲇᲈᛱᛵ(int[] iArr, int i) {
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) == 0) {
            return null;
        }
        return this.ᛸᛲᛵᲁ[Integer.bitCount(i3 >> 30) + iArr[i2 + 4]];
    }

    public final Object ᲈᛵᲇᛶ(int[] iArr, int i) {
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        if ((268435456 & i3) != 0) {
            return this.ᛸᛲᛵᲁ[i2 >= iArr.length ? iArr.length : iArr[i2 + 4] + Integer.bitCount(i3 >> 29)];
        }
        return ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
    }

    public final void ᲈᛶᛱᛳ() {
        if (!(this.ᛷᲈᛸᲀ == 0)) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Cannot skip the enclosing group while in an empty region");
        }
        this.ᛲᛲᛸᲈ = this.ᲁᲈᲁᛶ;
        this.ᲁᲈᛳᛸ = 0;
        this.ᛶᛲᲁᲀ = 0;
    }
}
