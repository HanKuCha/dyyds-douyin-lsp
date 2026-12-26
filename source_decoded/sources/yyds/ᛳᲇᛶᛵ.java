package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲇᛶᛵ implements ᛸᲇᛲᲀ {
    public final String toString() {
        return "Arrangement#Top";
    }

    @Override // yyds.ᛸᲇᛲᲀ
    public final void ᛴᛱᛲᛵ(int i, ᛱ r5, int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < length) {
            int i5 = iArr[i2];
            iArr2[i3] = i4;
            i4 += i5;
            i2++;
            i3++;
        }
    }
}
