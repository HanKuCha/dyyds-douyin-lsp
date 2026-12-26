package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛶᲇᲁ {
    public int[] ᛶᛴᛵᲁ;
    public int ᲈᛵᲇᛶ;

    public ᛸᛶᲇᲁ() {
        this.ᛶᛴᛵᲁ = new int[10];
    }

    public final void ᛲᛲᛸᲈ(int i, int i2) {
        int[] iArr = this.ᛶᛴᛵᲁ;
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
        int i4 = i + 1;
        int i5 = i2 + 1;
        int i6 = iArr[i4];
        iArr[i4] = iArr[i5];
        iArr[i5] = i6;
        int i7 = i + 2;
        int i8 = i2 + 2;
        int i9 = iArr[i7];
        iArr[i7] = iArr[i8];
        iArr[i8] = i9;
    }

    public final void ᛴᛱᛲᛵ(int i, int i2) {
        if (i < i2) {
            int i3 = i - 3;
            for (int i4 = i; i4 < i2; i4 += 3) {
                int[] iArr = this.ᛶᛴᛵᲁ;
                int i5 = iArr[i4];
                int i6 = iArr[i2];
                if (i5 < i6 || (i5 == i6 && iArr[i4 + 1] <= iArr[i2 + 1])) {
                    i3 += 3;
                    ᛲᛲᛸᲈ(i3, i4);
                }
            }
            ᛲᛲᛸᲈ(i3 + 3, i2);
            ᛴᛱᛲᛵ(i, i3);
            ᛴᛱᛲᛵ(i3 + 6, i2);
        }
    }

    public final int ᛶᛴᛵᲁ(int i) {
        int i2 = this.ᲈᛵᲇᛶ - 1;
        return i2 >= 0 ? this.ᛶᛴᛵᲁ[i2] : i;
    }

    public final void ᛸᛲᛵᲁ(int i, int i2, int i3) {
        int i4 = this.ᲈᛵᲇᛶ;
        int[] iArrCopyOf = this.ᛶᛴᛵᲁ;
        int i5 = i4 + 3;
        if (i5 >= iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
            this.ᛶᛴᛵᲁ = iArrCopyOf;
        }
        iArrCopyOf[i4] = i + i3;
        iArrCopyOf[i4 + 1] = i2 + i3;
        iArrCopyOf[i4 + 2] = i3;
        this.ᲈᛵᲇᛶ = i5;
    }

    public final void ᲇᛲᛲᛳ(int i) {
        int[] iArrCopyOf = this.ᛶᛴᛵᲁ;
        if (this.ᲈᛵᲇᛶ >= iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
            this.ᛶᛴᛵᲁ = iArrCopyOf;
        }
        int i2 = this.ᲈᛵᲇᛶ;
        this.ᲈᛵᲇᛶ = i2 + 1;
        iArrCopyOf[i2] = i;
    }

    public final void ᲇᛸᛵᛶ(int i, int i2, int i3, int i4) {
        int i5 = this.ᲈᛵᲇᛶ;
        int[] iArrCopyOf = this.ᛶᛴᛵᲁ;
        int i6 = i5 + 4;
        if (i6 >= iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
            this.ᛶᛴᛵᲁ = iArrCopyOf;
        }
        iArrCopyOf[i5] = i;
        iArrCopyOf[i5 + 1] = i2;
        iArrCopyOf[i5 + 2] = i3;
        iArrCopyOf[i5 + 3] = i4;
        this.ᲈᛵᲇᛶ = i6;
    }

    public final int ᲈᛵᲇᛶ() {
        int[] iArr = this.ᛶᛴᛵᲁ;
        int i = this.ᲈᛵᲇᛶ - 1;
        this.ᲈᛵᲇᛶ = i;
        return iArr[i];
    }

    public ᛸᛶᲇᲁ(int i) {
        this.ᛶᛴᛵᲁ = new int[i];
    }
}
