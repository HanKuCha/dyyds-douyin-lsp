package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛴᛴᛸ {
    public int ᛶᛴᛵᲁ;
    public Object ᛸᛲᛵᲁ;
    public Object ᲇᛲᛲᛳ;
    public Object ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public final int ᛶᛴᛵᲁ(long j) {
        int i = this.ᛶᛴᛵᲁ + 1;
        long[] jArr = (long[]) this.ᲇᛲᛲᛳ;
        int length = jArr.length;
        if (i > length) {
            int i2 = length << 1;
            long[] jArr2 = new long[i2];
            int[] iArr = new int[i2];
            System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
            ᲁᲇᲁᲈ.ᛶᛵ(0, 0, 14, (int[]) this.ᛸᛲᛵᲁ, iArr);
            this.ᲇᛲᛲᛳ = jArr2;
            this.ᛸᛲᛵᲁ = iArr;
        }
        int i3 = this.ᛶᛴᛵᲁ;
        this.ᛶᛴᛵᲁ = i3 + 1;
        int[] iArr2 = (int[]) this.ᲇᛸᛵᛶ;
        int length2 = iArr2.length;
        if (this.ᲈᛵᲇᛶ >= length2) {
            int i4 = length2 << 1;
            iArr2 = new int[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                iArr2[i5] = i6;
                i5 = i6;
            }
            ᲁᲇᲁᲈ.ᛶᛵ(0, 0, 14, (int[]) this.ᲇᛸᛵᛶ, iArr2);
            this.ᲇᛸᛵᛶ = iArr2;
        }
        int[] iArr3 = iArr2;
        int i7 = this.ᲈᛵᲇᛶ;
        this.ᲈᛵᲇᛶ = iArr2[i7];
        long[] jArr3 = (long[]) this.ᲇᛲᛲᛳ;
        jArr3[i3] = j;
        ((int[]) this.ᛸᛲᛵᲁ)[i3] = i7;
        iArr3[i7] = i3;
        while (i3 > 0) {
            int i8 = ((i3 + 1) >> 1) - 1;
            if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(jArr3[i8], j) <= 0) {
                break;
            }
            ᲇᛲᛲᛳ(i8, i3);
            i3 = i8;
        }
        return i7;
    }

    public final void ᲇᛲᛲᛳ(int i, int i2) {
        long[] jArr = (long[]) this.ᲇᛲᛲᛳ;
        int[] iArr = (int[]) this.ᛸᛲᛵᲁ;
        int[] iArr2 = (int[]) this.ᲇᛸᛵᛶ;
        long j = jArr[i];
        jArr[i] = jArr[i2];
        jArr[i2] = j;
        int i3 = iArr[i];
        int i4 = iArr[i2];
        iArr[i] = i4;
        iArr[i2] = i3;
        iArr2[i4] = i;
        iArr2[i3] = i2;
    }

    public final void ᲈᛵᲇᛶ(int i) {
        int i2 = this.ᲈᛵᲇᛶ;
        boolean z = false;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("lineIndex(" + i + ") is out of bounds [0, " + i2 + ')');
    }
}
